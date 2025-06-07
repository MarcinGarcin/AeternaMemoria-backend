W SQL jak i Hibernate mamy dwie metody pobierania (fetchowania) danych:


### Lazy Loading
Lazy loading  oznacza, że dane związane z encją są ładowane dopiero wtedy, gdy są naprawdę potrzebne. Początkowo powiązane obiekty nie są załadowane, a ich pobieranie odbywa się dopiero w momencie, gdy uzyskujemy do nich dostęp. 
Polepsza to wydajność, ponieważ rzeczy są ładowane gdy rzeczywiscie są potrzebne a nie " na wszelki wypadek" , Może to jednak powodować błędy w przypadku gdy chcemy uzyskać dostęp do danych poza sesją HIbernate

```
@Entity
public class User {
    @OneToMany(fetch = FetchType.LAZY)
    private List<Order> orders;
}
```

### Eager Loading
Eager loading oznacza, że wszystkie powiązane dane są ładowane od razu, gdy ładowana jest encja. Wszystkie powiązane obiekty są pobierane razem z główną encją, niezależnie od tego, czy są używane, czy nie. Jest prostsze i nie powoduje problemów z LazyInitializationException, jednak przy uruchomieniu programu powoduje duży spadek wydajności w związku z dużą ilościa zapytań

```
@Entity
public class User {
    @OneToMany(fetch = FetchType.EAGER)
    private List<Order> orders;
}
```