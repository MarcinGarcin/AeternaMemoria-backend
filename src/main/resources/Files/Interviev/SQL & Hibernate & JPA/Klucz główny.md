Zarówno w SQL jak i Hibernate, klucz głowny to unikalny identyfikator rekordu w tabeli bazy danych. Używa się go do jednoznacznego określenia krotki(wiersz) w bazie danych


#### Cechy klucza głownego:
- Jest Unikalny
- Nie może zawierać wartości NULL
- Zwykle jest indeksowany
- Może składać sie z jednej komórki lub kilku komórek

#### Tworzenie tabeli w sql z ustawieniem klucza głownego
```
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);
```

#### Tworzenie encji w SQL hibernate z prostym kluczem głownym
```
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String username;
    private String email;
}
```

#### Tworzenie encji w SQL hibernate ze złożonym kluczem głownym

```
@Embeddable     // Oznacza że klasa OrderKey będzie reprezentował klucz głowny
public class OrderKey implements Serializable {
    private Long orderId;
    private Long userId;


}

@Entity
public class Order {
    @EmbeddedId  // Oznacza że OrdedKey jest kluczem głownym złożonym
    private OrderKey id;

    private String status;

}

```