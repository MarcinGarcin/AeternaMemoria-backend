Maven to narzędzie do zarządzania budowaniem projektów w Javie, które automatyzuje kompilację, testowanie, pakowanie i wdrażanie aplikacji.

#### Główne funkcje Mavena:

- Zarządzanie zależnościami (bibliotekami)
- Automatyzacja budowania kodu
- Generowanie dokumentacji
- Uruchamianie testów
- Tworzenie gotowych paczek (`JAR`, `WAR`)


#### Cykle życia Mavena
1. Cykl "clean" (usuwanie starych buildów), składa się on z:
	1. pre-clean Operacje przed oczyszczeniem
	2. clean usuwa stare pliki konfiguracji
	3. post clean Operacje po oczyszczeniu
2. Cykl "default" (główne budowanie)
	1. validate sprawdza poprawnosc kodu
	2. compile kompiluje kod źródłowy
	3. test uruchamia testy jednostkowe
	4. package - tworzy paczke JAR lub WAR
	5. verify - sprawdza poprawnosc paczki
	6. install - instaluje paczke w lokalnym repo Mavena
	7. deploy - wysyła paczke do zdalnego repo
3. Cykl "site" (generowanie dokumentacji)
	1. pre-site - przygotowuje dokumentacje
	2. site generuje strone HTML
	3. post-site - operacje po generacji strony
	4. site-deploy wysyla dokumentacje na serwer