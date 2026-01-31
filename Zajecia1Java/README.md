# Projekt Java – programowanie sieciowe

Projekt zawiera 5 klas realizujących zadania z zakresu programowania sieciowego w Javie. Wszystkie klasy znajdują się w pakiecie `network`.

## Wymagania

- Java 8 lub nowsza (JDK)

## Struktura projektu

```
Zajecia1Java/
├── src/
│   └── network/
│       ├── LinkExtractor.java
│       ├── SocketInfo.java
│       ├── LocalHostInfo.java
│       ├── NetworkInterfaceInfo.java
│       └── PortScanner.java
└── README.md
```

## Kompilacja

W katalogu głównym projektu (`Zajecia1Java`):

```bash
javac -d out src/network/*.java
```

Katalog `out` zostanie utworzony z skompilowanymi plikami `.class`.

## Uruchomienie

Uruchamiaj z katalogu głównym projektu, z classpath wskazującym na `out`:

```bash
java -cp out network.LinkExtractor
java -cp out network.SocketInfo
java -cp out network.LocalHostInfo
java -cp out network.NetworkInterfaceInfo [nazwa_interfejsu]
java -cp out network.PortScanner [adres_serwera] [max_port]
```

### Opis klas i użycie

| Klasa | Opis | Przykład |
|-------|------|----------|
| **LinkExtractor** | Wyciąga linki z podanego tekstu (Regex + indexOf/substring). Symulacja danych z Otodom. | `java -cp out network.LinkExtractor` |
| **SocketInfo** | Łączy się z www.wp.pl, www.ug.gda.pl, www.onet.pl, www.interia.pl na porcie 80 i wyświetla zdalny IP, zdalny port, lokalny port. | `java -cp out network.SocketInfo` |
| **LocalHostInfo** | Wypisuje nazwę komputera lokalnego i adres IP (InetAddress). | `java -cp out network.LocalHostInfo` |
| **NetworkInterfaceInfo** | Wymaga `args[0]` = nazwa interfejsu (np. `eth0`, `wlan0`, `lo`). Wyświetla adresy IP interfejsu. | `java -cp out network.NetworkInterfaceInfo lo` |
| **PortScanner** | Skaner portów. Argument 1: adres serwera. Argument 2 (opcjonalnie): max port (domyślnie 65535). | `java -cp out network.PortScanner localhost 1024` |

**Uwaga:** Pełny skan portów 0–65535 trwa bardzo długo (timeout × liczba portów). Do testów użyj np. `java -cp out network.PortScanner localhost 1024`.

## Uwagi

- **SocketInfo** i **PortScanner** wymagają dostępu do sieci.
- **NetworkInterfaceInfo** – na Windows nazwy interfejsów różnią się (np. „Local Area Connection”). Przy błędnej nazwie program wypisze listę dostępnych interfejsów.
- Wszystkie klasy używają `try-with-resources` lub poprawnego zamykania zasobów oraz obsługi wyjątków.
