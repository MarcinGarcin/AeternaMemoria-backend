- final                                                                                                                  Jeżeli klasa jest oznaczona jako final oznacza to że nie można jej  rozszerzać( nie może być klasą rodzica oraz mieć klas potomnych)                 
  Jeżeli metoda jest oznaczona 

  Jeżeli metoda jest oznaczona jako final oznacza to że nie można jej nadpisywać tj @Override

  Jeżeli pole oznaczone jest jako final oznacza to że jej wartość można przypisać tylko raz i potem nie może być edytowana.

  Jeżeli pole zawierające obiekt jest oznaczone jako final oznacza to że nie można zmienić tego obiektu, jednak można go modyfikować.

- static
  pola i metody oznaczone static są dzielone przez instancje klasy i mogą być wywoływane bez potrzeby tworzenia obiektu klasy.
  
- abstract
  Klasa lub metoda nie mogą posiadać własnej instancji, muszą być one dziedziczone lub zaimplementowane.

- synchronized
  Zapewnia, że metoda jest bezpieczna w środowisku wielowątkowym.
  
- volatile
  jest używany do oznaczania pól których wartości mogą byc modyfikowane przez wątki, zapewnia on synchronizacje dostępu różnych wątków do zmiennych.

- transient
  Oznacza że pole nie będzie serializowane.

- interface
  to zbiór metod, które muszą zostać zaimplementowane przez klasy. Interfejsy mogą zawierać tylko deklaracje metod, a nie implementacje jednak jeśli chcemy zawrzeć jakąś implementacje w interfejsie musimy użyc default

- @Override
  To adnotacja, która jest używana w celu zapewnienia, że metoda w klasie nadpisuje metodę z klasy bazowej.

- this
  Używane w celu odniesienia się do bieżącej instancji klasy.

- super
  Używane w celu odniesienia się do klasy rodzica/bazowej


- public 
  Oznacza że dana klasa, metoda lub pole jest dostępne z dowolnego miejsca w programie tzn. innych klas, pakietów oraz modułów

- protected
  Oznacza że dane pole lub metoda są dostępne z tej samej klasy, klas w tym samym pakiecie oraz podklas w innch pakietach, nie pozwala jednak na dostęp dla innych klas spoza pakietu

- default 
  oznacza że dana klasa metoda lub pole są dostępne tylko i wyłącznie w tym samym pakiecie

- private
  oznacza że dane pola i metody są dostępne tylko w obrębie klasy tzn. żadna klasa z zewnątrz nie ma dostępu to rzeczy oznaczonych private oznacza to również że klasy dziedziczące nie mają dostępu do tych pól
  
  