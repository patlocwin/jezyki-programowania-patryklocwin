# Zadanie 1 z listy (obsługa zdarzeń myszy i klawiatury)

## Treść zadania
Stwórz interfejs Swing z obszarem rysowania (np. JPanel) i polem tekstowym. Po kliknięciu myszą w obszar rysowania, wyświetl współrzędne kliknięcia w polu tekstowym. Dodaj obsługę zdarzeń klawiatury, tak aby po wciśnięciu klawisza "Enter" tekst w polu tekstowym został wyczyszczony.

## Uruchomienie
Główna klasa programu to `lab03.zadanie1.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab03-zadanie1
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab03/zadanie1/*.java
java -cp out lab03.zadanie1.Main
```
