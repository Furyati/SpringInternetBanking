# Roadmapa dla projektu SpringInternetBanking
Poniżej znajduje się szczegółowy plan rozwoju projektu SpringInternetBanking, obejmujący kluczowe funkcje, kamienie milowe oraz harmonogram wdrożenia.
## Funkcjonalności
### Logowanie
1. Założenie konta użytkownika.
- Dane potrzebne do załozenia konta: nazwa użytkownika, hasło,potwierdzenie hasła, email, potwierdzenie emaila
- przycisk "załóż konto"
- walidacja na formatce rejestracji
  - sprawdzenie czy hasła są takie same
  - sprawdzenie czy email jest w poprawnym formacie
  - sprawdzenie czy nazwa użytkownika nie jest zajęta
  - sprawdzenie czy email nie jest zajęty
  - sprawdzenie czy email i potwierdzenie emaila są takie same
2. Implementacja logowania za pomocą nazwy użytkownika i hasła.
- po otwarciu strony w przeglądarce pojawia się okienko z miejcem na nazwe uzytkownika, hasło
  oraz przycisk "zaloguj" i przycisk "załóż konto"
## Zagadnienia techniczne
1. Udroznienie komunikacji miedzy backendem a baza danych
2. Postawienie bazy danych na serwerze
## Inne


