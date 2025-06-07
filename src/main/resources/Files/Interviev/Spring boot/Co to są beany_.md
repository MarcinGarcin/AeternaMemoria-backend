Beany  to obiekty zarządzane przez kontener Springa. Innymi słowy, są to komponenty aplikacji, które Spring tworzy, konfiguruje i zarządza ich cyklem życia.
Domyślnie są one singletonami

#### Cykl życia beana

Spring zarządza cyklem życia beanów, który obejmuje:

1. Tworzenie instancji.
2. Iniekcję zależności (jeśli są wymagane).
3. Inicjalizację (@PostConstruct lub InitializingBean).
4. Użycie beana.
5. Zniszczenie (@PreDestroy lub DisposableBean).