# Zadanie 7 z listy (szyfrowanie tekstu)

## Treść zadania
Opracuj aplikację szyfrującą, która pozwala użytkownikowi wprowadzać tekst i wybierać rodzaj szyfrowania, na przykład Cezara lub ROT13. Użyj JTextField do wprowadzania tekstu, JComboBox do wyboru rodzaju szyfrowania, i JButton do uruchamiania procesu szyfrowania. Wyświetl zaszyfrowany tekst na interfejsie.

## Uruchomienie
Główna klasa programu to `lab02.zadanie5.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab02-zadanie5
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab02/zadanie5/*.java
java -cp out lab02.zadanie5.Main
```
