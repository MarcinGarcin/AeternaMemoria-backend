Indeksy w bazie danych to struktury, które przyspieszają wyszukiwanie danych w tabelach. Działają podobnie do indeksu w książce – zamiast przeszukiwać całą tabelę, baza danych używa indeksu, aby szybko znaleźć odpowiednie rekordy.


### Wyróżniamy kilka głownych rodzajów indeksów
- Indeks podstawowy - Tworzony automatycznie dla klucza głównego (PRIMARY KEY). Każdy rekord musi mieć unikalną wartość.
```
	CREATE TABLE users (
    id INT PRIMARY KEY,
    username VARCHAR(50)
);
```
- Unique Index - Zapewnia unikalność wartości w danej kolumnie (ale nie jest kluczem głównym).
```
	CREATE UNIQUE INDEX idx_unique_username ON users(username);
```
- Indeks standardowy (B-Tree Index) - Najczęściej używany indeks, optymalizuje zapytania WHERE, ORDER BY, GROUP BY.
- Indeks złożony (Composite Index) - Obejmuje kilka kolumn jednocześnie, przydatny w złożonych zapytaniach.
- Indeks pełnotekstowy (Full-Text Index) - Służy do wyszukiwania tekstu w dużych dokumentach.
- Indeks funkcjonalny (Function-Based Index) - Tworzony na wynikach funkcji.
```
	CREATE INDEX idx_lower_username ON users(LOWER(username));
```

#### Zalety indeksów
- Przyspieszają wyszukiwanie SELECT z WHERE
- Optymalizują działanie ORDER BY i GROUP BY
- W przypadku użycia UNIQUE INDEX zapewniaja unikalność indeksów

#### Wady indeksów
- Spowalnia operacje INSERT UPDATE i DELETE
- Zajmuje dodatkową pamięć