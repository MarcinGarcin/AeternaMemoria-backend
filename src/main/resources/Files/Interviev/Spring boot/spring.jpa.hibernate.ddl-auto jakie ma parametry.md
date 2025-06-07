W Spring Boot, właściwość spring.jpa.hibernate.ddl-auto służy do kontrolowania sposobu, w jaki Hibernate zarządza schematem bazy danych. Określa, czy Hibernate ma automatycznie tworzyć, aktualizować lub usunąć tabele w bazie danych w zależności od definicji encji.

- none: Brak jakiejkolwiek zmiany w schemacie bazy danych.
- create: Tworzenie schematu przy każdym uruchomieniu aplikacji.
- create-drop: Tworzenie schematu przy uruchomieniu i usuwanie go po zakończeniu aplikacji.
- update: Automatyczna aktualizacja schematu bazy danych.
- validate: Weryfikacja zgodności schematu bazy danych z encjami, bez wprowadzania zmian.