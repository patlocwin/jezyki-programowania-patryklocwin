# Zadanie 6 z listy (interaktywne rysowanie z użyciem rzadkich zdarzeń klawiatury)

## Treść zadania
Opracuj interfejs z obszarem rysowania (np. JPanel). Dodaj obsługę zdarzeń klawiatury tak, aby:
* Po naciśnięciu klawisza, zmieniał się kształt lub kolor figury na obszarze rysowania.
* Po zwolnieniu klawisza, powracał do poprzedniego kształtu lub koloru.
* Po wykorzystaniu klawiszy specjalnych, np. Shift lub Ctrl, zmieniały się inne właściwości wybranej figury (np. przejście z kształtu prostokąta na owal).

## Uruchomienie
Główna klasa programu to `lab03.zadanie6.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab03-zadanie6
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab03/zadanie6/*.java
java -cp out lab03.zadanie6.Main
```
