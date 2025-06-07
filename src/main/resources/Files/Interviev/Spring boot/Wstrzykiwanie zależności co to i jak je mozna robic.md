Wstrzykiwanie zależności to sposób przekazywania obiektów (beany) do innych obiektów zamiast tworzenia ich ręcznie w kodzie. Umożliwia to luźne powiązania między komponentami, co poprawia testowalność i rozszerzalność aplikacji.


#### Sposoby wstrzykiwania zależności


1. Wstrzykiwanie przez konstruktor (chyba najlepsze imo)
```
@Component
class Engine {
    public void start() {
        System.out.println("Silnik uruchomiony!");
    }
}

@Component
class Car {
    private final Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Samochód jedzie!");
    }
}
```


2. Wstrzykiwanie przez pole @Autowired bez settera (nie cool, nie rob tak)
```
@Component
class Car {
    @Autowired
    private Engine engine; 

    public void drive() {
        engine.start();
        System.out.println("Samochód jedzie!");
    }
}

```


3. Wstrzykiwanie przez setter (ogólnie ok ale nie zawsze) - uzywac gdy obiekt jest zmieniany w czasie programu

```
@Component
class Car {
    private Engine engine;

    @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Samochód jedzie!");
    }
}
```