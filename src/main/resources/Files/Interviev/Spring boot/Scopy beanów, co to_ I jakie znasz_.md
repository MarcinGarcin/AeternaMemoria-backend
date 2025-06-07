Scope beanów odnosi się do zakresu, w jakim Spring zarządza cyklem życia i dostępem do obiektów (beanów). Spring pozwala na definiowanie różnych zakresów, aby dostosować zachowanie beana do specyficznych wymagań aplikacji.


##### Typy scope beanów
- Singleton
  Opis: Jeden obiekt beana jest tworzony i używany przez całą aplikację. Niezależnie od tego, ile razy bean jest wstrzykiwany do różnych komponentów, zawsze będzie to ten sam obiekt.
  Idealne do zarządzania stanem aplikacji, konfiguracjami i usługami, które nie muszą być tworzone wielokrotnie.

- Prototype
  Nowa instancja beana jest tworzona za każdym razem, kiedy jest wstrzykiwana do innego komponentu. Oznacza to, że każdorazowo, gdy Spring potrzebuje danego beana, tworzy jego nową instancję.
  Przydatne, gdy obiekt ma mieć unikalny stan dla każdej operacji, np. w przypadku przetwarzania danych specyficznych dla danej sesji.

- Request
  Bean jest tworzony na czas pojedynczego żądania HTTP (w kontekście aplikacji webowej). Jest dostępny tylko w ramach jednej sesji żądania HTTP i jest niszczony po zakończeniu żądania.
  Użyteczne, gdy bean ma przechowywać dane specyficzne dla danego żądania HTTP, np. dane sesji użytkownika w aplikacji webowej

- Session
  Bean jest tworzony na czas trwania jednej sesji użytkownika. Istnieje tylko przez cały okres trwania sesji użytkownika w aplikacji webowej.
  Użyteczne, gdy potrzebujemy przechowywać dane specyficzne dla użytkownika w ramach jednej sesji (np. dane logowania, preferencje).

- Application
  Bean jest tworzony raz na całą aplikację (podobnie jak singleton), ale jest dostępny tylko w ramach aplikacji w kontekście całego środowiska aplikacji webowej. Jest to podobne do singletona, ale w kontekście aplikacji webowej.
  Przydatne w aplikacjach webowych do przechowywania danych specyficznych dla aplikacji.

- Websocket
  Bean jest tworzony na czas trwania sesji WebSocket. Jest to specyficzny zakres dostępny w aplikacjach korzystających z WebSocketów.
  Używane do przechowywania danych specyficznych dla połączenia WebSocket.



różnica między singletonem a application polega na tym, że application jest specjalnie zaprojektowany dla aplikacji webowych, w których cały kontekst aplikacji jest ważny, a singleton jest po prostu beaniem dostępnym przez całą aplikację, bez względu na to, czy to aplikacja webowa, czy inna.