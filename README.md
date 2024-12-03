Programowanie urządzeń mobilnych laboratorium L_X_ 

# Dokumentacja projetu: ** Temat projektu**

## Zespoł projetowy:
Kacper Fluda
Piotr Fuhrman

## Opis projektu
Aplikacja "CashBite" to nowoczesna platforma umożliwiająca zamawianie jedzenia z lokalnych restauracji z dostawą pod wskazany adres. Użytkownicy mogą przeglądać menu, porównywać ceny oraz wybierać ulubione dania spośród różnych kuchni świata. Kluczowym elementem aplikacji jest obsługa płatności wyłącznie gotówką, co czyni ją wyjątkową na tle innych rozwiązań. Intuicyjny interfejs zapewnia łatwość korzystania, zarówno dla klientów, jak i dla restauratorów, którzy mogą w prosty sposób zarządzać swoimi ofertami. Wbudowany system ocen i opinii pozwala użytkownikom na dokonywanie świadomych wyborów. Aplikacja wspiera lokalne biznesy, łącząc je z szerszym gronem odbiorców. "CashBite" to odpowiedź na potrzeby tych, którzy cenią prostotę, tradycyjne metody płatności i szybki dostęp do ulubionych potraw.

## Zakres projektu opis funkcjonalności:
Projekt zakłada stworzenie kompleksowej aplikacji mobilnej dla użytkowników indywidualnych oraz panelu administracyjnego dla restauracji i dostawców. Aplikacja ma obejmować pełen proces zamawiania jedzenia, od wyboru restauracji i przeglądania menu, przez złożenie zamówienia, po realizację dostawy z możliwością oceny usług. Kluczowym założeniem jest płatność wyłącznie gotówką, co wymaga odpowiedniego dostosowania procesów logistycznych i informacyjnych. Aplikacja ma być dostępna na systemy iOS oraz Android, a jej funkcjonalności będą rozwijane etapowo.
Opis funkcjonalności
Dla użytkowników indywidualnych

Rejestracja i logowanie: możliwość założenia konta lub korzystania jako gość.
Przegląd restauracji i menu: filtrowanie według typu kuchni, lokalizacji, cen, ocen innych użytkowników.
Składanie zamówień: wybór dań, personalizacja zamówienia (np. dodatki, komentarze do dań).
Płatność gotówką: wskazanie, że płatność odbywa się podczas odbioru zamówienia od dostawcy.
Śledzenie zamówienia: aktualny status (np. przyjęte, przygotowywane, w dostawie).
Oceny i recenzje: wystawianie ocen restauracjom i dostawcom.

Dla restauracji

Panel administracyjny: zarządzanie menu, cenami, godzinami otwarcia i dostępnością dań.
Przyjmowanie zamówień: powiadomienia w czasie rzeczywistym o nowych zamówieniach.
Statystyki sprzedaży: podgląd raportów finansowych i popularności dań.
Dla dostawców

Aplikacja dostawcy: zarządzanie trasą i odbiorami zamówień.
Lokalizacja GPS: wskazówki dojazdu do restauracji i klienta.
Dodatkowe funkcje

Powiadomienia push: informacje o statusie zamówienia i promocjach.


## Panele / zakładki aplikacji 
- Panel logowania

![image](https://github.com/user-attachments/assets/a271c59d-e3f5-4c74-99b5-7300d4db32a4)

...

## Baza danych
###### Diagram ERD
![image](https://github.com/user-attachments/assets/1c4021cc-0fc8-46b2-9094-48c6c62e00f8)


###### Opis bazy danych
Opis tabel i ich relacji:
users: Przechowuje informacje o użytkownikach aplikacji (klientach).
restaurants: Zawiera dane o restauracjach (nazwa, adres, typ kuchni, godziny otwarcia itp.).
menu_items: Przechowuje informacje o pozycjach w menu każdej restauracji.
orders: Rejestruje zamówienia składane przez użytkowników, w tym restaurację, kwotę, status i adres dostawy.
order_items: Przechowuje szczegóły zamówionych pozycji, łączy zamówienie z poszczególnymi daniami.
delivery_persons: Przechowuje informacje o dostawcach (dane kontaktowe, status).
reviews: Zawiera oceny i recenzje wystawiane przez użytkowników dla restauracji i dostawców.
Relacje:
Jeden użytkownik (user) może złożyć wiele zamówień (orders).
Zamówienie (order) jest związane z jedną restauracją (restaurant).
Jedno zamówienie może zawierać wiele pozycji (order_items), z których każda jest powiązana z jedną pozycją menu (menu_item).
Każda pozycja menu należy do jednej restauracji (restaurant).
Użytkownicy mogą wystawiać recenzje (reviews) dla restauracji i dostawców.
Dostawcy (delivery_persons) mają przypisane recenzje, które wystawiają użytkownicy.
## Wykorzystane uprawnienia aplikacji do:
- Lokalizacji,

## Dane potrzebne do konfiguracji podczas pierwszego uruchomienia (jeśli wymagane)
