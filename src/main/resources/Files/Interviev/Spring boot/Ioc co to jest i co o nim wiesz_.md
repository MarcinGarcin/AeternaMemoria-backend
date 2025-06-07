(Inversion of Control) to wzorzec projektowy, który polega na odwróceniu tradycyjnej kontroli nad przepływem programu. Zamiast, aby aplikacja sama zarządzała tworzeniem obiektów i ich zależnościami, to kontener IoC przejmuje tę odpowiedzialność. 

Zamiast tworzyć obiekty w naszym kodzie w sposób tradycyjny, np. za pomocą new, kontrolę nad tym, jakie obiekty i kiedy będą tworzone, przejmuje kontener IoC. Aplikacja tylko „prosi” kontener o dostarczenie obiektów.


#### Korzyści z IoC:

Loose Coupling: Dzięki IoC, klasy nie są bezpośrednio zależne od siebie, co sprawia, że kod jest bardziej elastyczny. Można łatwo wymienić implementacje.

Łatwiejsze testowanie: Dzięki IoC, zależności są wstrzykiwane do klas. W testach jednostkowych można łatwo podmieniać zależności, co pozwala na tworzenie testów bez zależności od zewnętrznych zasobów 

Zarządzanie cyklem życia obiektów: Kontener IoC zarządza cyklem życia obiektów, co oznacza, że tworzy je, zarządza ich stanem i automatycznie je niszczy, gdy nie są już potrzebne.

Łatwiejsza konfiguracja: IoC ułatwia konfigurację aplikacji. W Springu możesz skonfigurować zależności w jednym miejscu, zamiast rozprzestrzeniać konfigurację po różnych częściach aplikacji.