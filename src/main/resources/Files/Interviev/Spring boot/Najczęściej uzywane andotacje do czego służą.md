- **`@Component`**  
    Oznacza klasę jako **bean Springa**, który będzie zarządzany przez kontener Springa. Jest to ogólna adnotacja wykorzystywana do rejestrowania klas jako komponentów aplikacji.
    
- **`@Autowired`**  
    Używana do **automatycznego wstrzykiwania zależności**. Spring analizuje kontener i wstrzykuje odpowiednie beany do klasy, eliminując konieczność ręcznego tworzenia instancji obiektów.
    
- **`@Service`**  
    Jest specjalizacją **`@Component`** i oznacza klasę jako usługę, zwykle odpowiedzialną za logikę biznesową. Działa tak samo jak **`@Component`**, ale nadaje klasie bardziej semantyczne znaczenie.
    
- **`@Repository`**  
    Jest to specjalizacja **`@Component`** stosowana w klasach odpowiedzialnych za dostęp do danych (np. repozytoria). Ułatwia wykrywanie błędów związanych z bazą danych oraz zapewnia wsparcie dla operacji na danych.
    
- **`@Controller`**  
    Używana do oznaczania klasy jako kontrolera w aplikacjach webowych, odpowiadającego za obsługę żądań HTTP i generowanie odpowiedzi.
    
- **`@RestController`**  
    Jest specjalizacją **`@Controller`** i zwraca dane w formacie JSON lub XML. Jest używana w aplikacjach RESTful, gdzie odpowiedzi są przesyłane w postaci obiektów danych, a nie widoków HTML.
    
- **`@RequestMapping`**  
    Używana do mapowania żądań HTTP do metod kontrolera. Może obsługiwać różne metody HTTP i przyjmować różne parametry, takie jak ścieżka URL czy metoda (GET, POST, itd.).
    
- **`@GetMapping`**, **`@PostMapping`**, **`@PutMapping`**, **`@DeleteMapping`**  
    Specjalizacje **`@RequestMapping`** dla poszczególnych metod HTTP, co pozwala na łatwe mapowanie żądań GET, POST, PUT, DELETE na odpowiednie metody w kontrolerach.
    
- **`@PathVariable`**  
    Używana do mapowania zmiennych z URL (np. `/users/{id}`) do parametrów metody kontrolera. Przydatna w aplikacjach, które muszą dynamicznie przetwarzać część ścieżki URL.
    
- **`@RequestParam`**  
    Używana do pobierania parametrów zapytania z URL w żądaniach HTTP. Jest często stosowana w metodach kontrolera do przetwarzania parametrów przesyłanych w URL (np. `?name=John`).
    
- **`@RequestBody`**  
    Używana do mapowania treści ciała żądania (zwykle w formacie JSON lub XML) na obiekt Java. Wykorzystywana głównie w metodach POST i PUT.
    
- **`@ResponseBody`**  
    Wskazuje, że wynik metody kontrolera powinien być bezpośrednio zapisany w ciele odpowiedzi HTTP, zamiast renderowania widoku. Zwykle używane w metodach zwracających dane w formacie JSON lub XML.
    
- **`@EnableAutoConfiguration`**  
    Umożliwia Spring Boot automatyczne konfigurowanie aplikacji w oparciu o dostępne w classpath zależności i ustawienia.
    
- **`@SpringBootApplication`**  
    Adnotacja, która łączy w sobie **`@Configuration`**, **`@EnableAutoConfiguration`** oraz **`@ComponentScan`**, umożliwiając szybkie uruchomienie aplikacji Spring Boot.
    
- **`@Value`**  
    Używana do wstrzykiwania wartości z plików konfiguracyjnych, takich jak `application.properties` lub `application.yml`, do pól w klasach.
    
- **`@Transactional`**  
    Zapewnia, że metody lub klasy będą wykonywane w ramach jednej transakcji. Jeśli coś pójdzie nie tak, transakcja zostanie wycofana.
- **`@Configuration`**  
    Oznacza klasę jako źródło konfiguracji Springa. Zawiera metody oznaczone adnotacją **`@Bean`**, które tworzą beany zarządzane przez Springa.
    
- **`@Bean`**  
    Używana w klasach oznaczonych **`@Configuration`**, do definiowania beanów, które będą zarządzane przez Springa. Metody oznaczone tą adnotacją zwracają obiekty, które Spring rejestruje w kontekście aplikacji.
    
- **`@PostConstruct`**  
    Adnotacja oznaczająca metodę, która ma zostać wywołana zaraz po utworzeniu beana, tuż po wstrzyknięciu zależności. Jest używana do inicjalizacji obiektów.
    
- **`@PreDestroy`**  
    Oznacza metodę, która ma zostać wywołana tuż przed zniszczeniem beana przez Springa. Używana do zwalniania zasobów lub przeprowadzania działań porządkowych przed zakończeniem życia beana.
    
- **`@Qualifier`**  
    Używana w połączeniu z **`@Autowired`** w celu rozróżnienia kilku dostępnych beanów tego samego typu. Pomaga Springowi zidentyfikować, który bean wstrzyknąć, gdy jest więcej niż jeden dostępny.
    
- **`@Value`**  
    Służy do wstrzykiwania wartości z plików konfiguracyjnych (np. `application.properties` lub `application.yml`) do pól klasy. Może być używana do wstrzykiwania prostych wartości (np. tekstów, liczb) lub bardziej złożonych wyrażeń.
    
- **`@EnableAspectJAutoProxy`**  
    Włącza automatyczne proxy dla aspektów w aplikacjach Spring, umożliwiając wykorzystanie **AOP** (Programowanie Aspektowe), czyli logiki związanej z przed i po wykonaniu metod.
    
- **`@Aspect`**  
    Oznacza klasę jako aspekt w kontekście AOP. Jest używana do definiowania metod, które mogą być wykonywane przed, po lub wokół metod z innych klas.
    
- **`@Scope`**  
    Określa zakres żywotności beana w kontekście Springa. Najczęściej używana z wartością **`singleton`**, **`prototype`**, ale może również obejmować inne zakresy, takie jak **`request`** i **`session`** w aplikacjach webowych.
    
- **`@RequestHeader`**  
    Używana w metodach kontrolera do pobierania nagłówków HTTP z żądania. Może być stosowana do uzyskiwania informacji, takich jak autoryzacja, język, typ zawartości itd.
    
- **`@CookieValue`**  
    Umożliwia pobieranie wartości z ciasteczek w żądaniu HTTP. Jest użyteczna w aplikacjach, które wymagają przechowywania informacji w ciasteczkach.
    
- **`@Entity`**  
    Oznacza klasę jako encję w JPA (Java Persistence API), co oznacza, że jest mapowana na tabelę w bazie danych.
    
- **`@Id`**  
    Używana w klasach encji JPA do oznaczenia pola, które jest kluczem głównym tabeli w bazie danych.
    
- **`@GeneratedValue`**  
    Określa sposób generowania wartości dla pola oznaczonego jako **`@Id`** w encjach JPA (np. automatyczne generowanie wartości przez bazę danych).
    
- **`@OneToMany`**, **`@ManyToOne`**, **`@ManyToMany`**, **`@OneToOne`**  
    Adnotacje JPA, które służą do definiowania relacji między encjami. Określają, w jaki sposób dane encje są powiązane ze sobą (np. jeden do wielu, wiele do jednego).
    
- **`@Transactional`**  
    Umożliwia zarządzanie transakcjami w Springu. Gwarantuje, że operacje na bazie danych będą wykonane w ramach jednej transakcji i że w przypadku błędu cała transakcja zostanie wycofana.
    
- **`@SpringBootTest`**  
    Używana w testach integracyjnych aplikacji Spring Boot. Pozwala na uruchomienie pełnej aplikacji Spring w kontekście testów, umożliwiając testowanie całych aplikacji, a nie tylko pojedynczych komponentów.
    
- **`@DataJpaTest`**  
    Używana do testowania warstwy dostępu do danych (JPA). Pozwala testować interakcje z bazą danych przy minimalnym kontekście Springa.