Nadrzędnym obiektem każdego obiektu w Javie jest obiekt klasy Object. Jest to najbardziej podstawowa klasa w Javie, z której dziedziczy każda inna klasa . W praktyce oznacza to, że wszystkie obiekty w Javie są instancjami klasy Object, nawet jeśli nie dziedziczą jej bezpośrednio.

#### Najważniejsze metody klasy Object:
- toString() - Zwraca reprezentację tekstową obiektu. Można ją nadpisać, aby dostosować sposób wyświetlania obiektu.
- equals(Object obj) - Porównuje bieżący obiekt z innym obiektem, aby sprawdzić, czy są one równe.
- hashCode() - Zwraca wartość haszującą obiektu, która powinna być zgodna z metodą equals(). 
- getClass() -  Zwraca obiekt klasy Class, który zawiera metadane o klasie obiektu.
- clone() - Tworzy i zwraca kopię obiektu jednak domyślnie robi płytką kopię. Aby klonowanie działało, klasa musi implementować interfejs Cloneable.