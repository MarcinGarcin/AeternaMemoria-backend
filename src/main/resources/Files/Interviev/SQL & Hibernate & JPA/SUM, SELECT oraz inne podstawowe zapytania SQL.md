- SELECT – służy do odczytywania danych z tabeli. Można pobierać wszystkie lub wybrane kolumny, a także filtrować, sortować i grupować wyniki.
```
	SELECT name, age FROM users;
```
- WHERE – pozwala filtrować rekordy według określonych warunków, np. porównując wartości w kolumnach.
```
	SELECT * FROM users WHERE age > 18;
```
- ORDER BY – umożliwia sortowanie wyników rosnąco lub malejąco według wybranej kolumny.
```
	SELECT * FROM users ORDER BY age DESC; -- Sortowanie po wieku malejąco
```
- SUM – oblicza sumę wartości w wybranej kolumnie.
```
	SELECT SUM(salary) FROM employees;
```
- AVG – zwraca średnią wartość kolumny.
```
	SELECT AVG(salary) FROM employees;
```
- COUNT – zwraca liczbę rekordów spełniających określone warunki.
```
	SELECT COUNT(*) FROM users WHERE age > 18;
```
- MAX / MIN – zwraca największą lub najmniejszą wartość w kolumnie.
```
	SELECT MIN(salary) FROM employees;
```
- GROUP BY – grupuje wyniki według wartości w określonej kolumnie, często używane z funkcjami agregującymi.
```
	SELECT department, SUM(salary) FROM employees GROUP BY department;
```
- HAVING – filtruje wyniki po grupowaniu, np. zwracając tylko grupy spełniające określone warunki.
```
	SELECT department, AVG(salary) FROM employees GROUP BY department HAVING AVG(salary) > 5000;
```
- INSERT INTO – dodaje nowe rekordy do tabeli.
```
	INSERT INTO users (name, age) VALUES ('Jan', 25);
```
- UPDATE – modyfikuje istniejące dane w tabeli.
```
	UPDATE users SET age = 15 WHERE ID = 10;
```
- DELETE – usuwa rekordy spełniające określone warunki.
```
	DELETE FROM users WHERE age = 15;
```
- JOIN – łączy dane z dwóch lub więcej tabel na podstawie wspólnych wartości w kolumnach.
```
SELECT users.name, orders.amount FROM users JOIN orders ON users.id = orders.user_id;
```
- INNER JOIN – zwraca tylko pasujące rekordy z obu tabel.
```
SELECT users.name, orders.amount FROM users INNER JOIN orders ON users.id = orders.user_id;
```
- LEFT JOIN – zwraca wszystkie rekordy z pierwszej tabeli i dopasowane rekordy z drugiej.
```
SELECT users.name, orders.amount FROM users LEFT JOIN orders ON users.id = orders.user_id;
```
- RIGHT JOIN – zwraca wszystkie rekordy z drugiej tabeli i dopasowane rekordy z pierwszej.
```
SELECT users.name, orders.amount FROM users LEFT JOIN orders ON users.id = orders.user_id;
```
- LIMIT – ogranicza liczbę zwracanych rekordów.
```
	SELECT * FROM employees LIMIT 5;
```
- OFFSET – pomija określoną liczbę rekordów przed zwróceniem wyników.
```
	SELECT * FROM employees LIMIT 5 OFFSET 5;
```
- SUBQUERY – zapytanie wewnątrz innego zapytania, pozwalające np. na filtrowanie wyników na podstawie innych danych w bazie
```
SELECT * FROM employees 
WHERE salary > (SELECT AVG(salary) FROM employees);
```
     
