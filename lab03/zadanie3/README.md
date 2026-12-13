# Zadanie 3 z listy (prosta animacja bez użycia wątków)

## Treść zadania
Stwórz interfejs z obszarem rysowania (np. JPanel) i narysuj kilka prostych figur. Po kliknięciu na figurę, zarejestruj czas od kliknięcia, a po kolejnym kliknięciu przesuń figurę w nowe położenie z uwzględnieniem czasu, jaki upłynął od poprzedniego kliknięcia.

## Uruchomienie
Główna klasa programu to `lab03.zadanie3.Main`.

Za pomocą Gradle (z katalogu głównego):
```bash
./gradlew run-lab03-zadanie3
```

Bezpośrednio przez Java:
```bash
javac -encoding UTF-8 -d out lab03/zadanie3/*.java
java -cp out lab03.zadanie3.Main
```
