Trigger to specjalna procedura w bazie danych, która automatycznie uruchamia się w odpowiedzi na określone zdarzenie (np. INSERT, UPDATE, DELETE) w tabeli.

Dzięki triggerom można walidować dane, logować zmiany lub automatycznie aktualizować inne tabele.

Jeżeli operacje da się wykonać w kodzie aplikacji nie powinnimsy używac triggerów, ponieważ utrudniają one testowanie i debugowanie
#### Przykłady triggerów
- Automatyczne logowanie zmian w tabeli
```
	CREATE TRIGGER after_order_update
AFTER UPDATE ON orders
FOR EACH ROW
BEGIN
    INSERT INTO orders_log (order_id, old_status, new_status)
    VALUES (OLD.id, OLD.status, NEW.status);
END;
```


- Przykład triggera BEFORE – zapobieganie błędnym danym
```
	CREATE TRIGGER before_user_insert
BEFORE INSERT ON users
FOR EACH ROW
BEGIN
    SET NEW.username = LEFT(NEW.username, 20);
END;
```

- Trigger AFTER DELETE – odzyskiwanie skasowanych rekordów
```
	CREATE TRIGGER after_user_delete
AFTER DELETE ON users
FOR EACH ROW
BEGIN
    INSERT INTO users_backup (id, username, email)
    VALUES (OLD.id, OLD.username, OLD.email);
END;
```
