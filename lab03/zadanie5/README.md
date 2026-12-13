# Zadanie 5 z listy (obsługa rzadkich zdarzeń myszy)

## Treść zadania
Stwórz interfejs z obszarem rysowania (np. JPanel). Dodaj obsługę zdarzeń myszy tak, aby:
* Po najechaniu kursorem na obszar rysowania, wyświetlano informację w konsoli.
* Po opuszczeniu obszaru rysowania kursorem, wyświetlano inną informację w konsoli.
* Po naciśnięciu i zwolnieniu przycisku myszy, wyświetlano komunikat w konsoli.
* Po użyciu kółka myszy, zmieniano rozmiar wybranej figury na obszarze rysowania.

## Uruchomienie
Główna klasa programu to `lab03.zadanie5.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab03-zadanie5
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab03/zadanie5/*.java
java -cp out lab03.zadanie5.Main
```
