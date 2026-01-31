package network;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LinkExtractor {

    public void extractAndPrintLinks(String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Brak tekstu do analizy.");
            return;
        }

        List<String> links = extractLinks(text);

        if (links.isEmpty()) {
            System.out.println("Nie znaleziono żadnych linków.");
            return;
        }

        System.out.println("Znalezione linki (" + links.size() + "):");
        for (int i = 0; i < links.size(); i++) {
            System.out.println((i + 1) + ". " + links.get(i));
        }
    }

    public List<String> extractLinks(String text) {
        List<String> result = new ArrayList<>();
        Pattern pattern = Pattern.compile(
                "https?://[\\w.-]+(?:/[^\\s\"'<>]*)?",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String link = matcher.group().replaceAll("[)\\]\"']+$", "");
            if (!result.contains(link)) {
                result.add(link);
            }
        }

        return result;
    }

    public List<String> extractLinksWithStringMethods(String text) {
        List<String> result = new ArrayList<>();
        if (text == null) return result;

        String lower = text.toLowerCase();
        int fromIndex = 0;

        while (true) {
            int startHttp = lower.indexOf("http://", fromIndex);
            int startHttps = lower.indexOf("https://", fromIndex);

            int start = -1;
            if (startHttp >= 0 && (startHttps < 0 || startHttp <= startHttps)) {
                start = startHttp;
            } else if (startHttps >= 0) {
                start = startHttps;
            }

            if (start < 0) break;

            int end = text.length();
            for (int i = start; i < text.length(); i++) {
                char c = text.charAt(i);
                if (Character.isWhitespace(c) || c == '"' || c == '\'' || c == '<' || c == '>' || c == ')') {
                    end = i;
                    break;
                }
            }

            String link = text.substring(start, end).trim();
            if (!link.isEmpty() && !result.contains(link)) {
                result.add(link);
            }

            fromIndex = end;
        }

        return result;
    }

    public static void main(String[] args) {
        String przykladowyTekst =
                "Sprawdź oferty: https://www.otodom.pl/pl/oferty/sprzedaz/mieszkanie " +
                "oraz https://www.otodom.pl/pl/oferty/wynajem. " +
                "Więcej: http://example.com/page?ref=otodom \"https://example.org/item/123\" " +
                "(https://test.pl)";

        LinkExtractor extractor = new LinkExtractor();
        System.out.println("=== Metoda Regex ===");
        extractor.extractAndPrintLinks(przykladowyTekst);

        System.out.println("\n=== Metoda indexOf/substring ===");
        List<String> byString = extractor.extractLinksWithStringMethods(przykladowyTekst);
        for (String link : byString) {
            System.out.println(link);
        }
    }
}
