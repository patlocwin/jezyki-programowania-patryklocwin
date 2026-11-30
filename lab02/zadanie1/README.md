# Zadanie 1 z listy (zmiana koloru tła)

## Treść zadania
Stwórz interfejs GUI z JFrame, który zawiera komponenty: JTextField, JButton i JPanel. Użytkownik powinien móc wprowadzić nazwę koloru w JTextField, a po kliknięciu przycisku, kolor tła JPanel powinien zmieniać się na podstawie wprowadzonej nazwy koloru (np. "czerwony", "zielony", "niebieski"). Upewnij się, że interfejs reaguje na nieprawidłowe nazwy kolorów i informuje użytkownika o błędzie.

## Uruchomienie
Główna klasa programu to `lab02.zadanie1.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab02-zadanie1
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab02/zadanie1/*.java
java -cp out lab02.zadanie1.Main
```
