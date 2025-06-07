
#### Działanie Springa

1. Tworzy kontekst aplikacji (Spring Context) – czyli kontener zarządzający beanami.
2. Rejestruje beany – wykrywa komponenty (@Component, @Service, @Repository, @Controller) lub tworzy je na podstawie definicji w konfiguracji (@Bean).
3. Wstrzykuje zależności – jeśli bean wymaga innych obiektów, Spring je dostarcza (@Autowired).
4. Zarządza cyklem życia beanów – od ich tworzenia po niszczenie (@PostConstruct, @PreDestroy).


#### Cykl życia beana

Spring zarządza cyklem życia beanów, który obejmuje:

1. Tworzenie instancji.
2. Iniekcję zależności (jeśli są wymagane).
3. Inicjalizację (@PostConstruct lub InitializingBean).
4. Użycie beana.
5. Zniszczenie (@PreDestroy lub DisposableBean).