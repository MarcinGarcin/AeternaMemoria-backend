
Kolekcje mogą przechowywać typy referencyjne czyli obiekty.

Collections to klasa pomocnicza która dodaje metody manipulacji kolekcji tzn sortowanie, znalezienie maksymalnego elementu itp....

### List
Listy są uporządkowane, co oznacza, że zachowują kolejność wstawiania elementów. Może zawierać duplikaty oraz pozwala na usuwanie i dodawanie elementów, wyróżniamy 3 implementacje:
- ArrayList - oparta na tablicy dynamicznej jest szybka w dostępie do elementów jednak wolna przy ich dodawaniu lub usuwaniu
- LinkedList - oparta na elementach połączoncyh jest szybka przy dodawaniu i odejmowaniu elementów, jednak wolniejsza przy dostępie do nich
- Vector - tak samo jak ArrayList jednak jest synchronizowana czyli bezpieczna dla wątków

### Set
przechowuj elementy bez duplikatów i nie zachowuj kolejności wstawiania wyrózniamy 3 implementacje:
- HashSet - Implementacja seta oparta na hashowaniu bardzo szybka w dostępie do danych ale nie gwarantuje kolejnosci elementów
- LinkedHashSet - implementacja seta która zachowuje kolejność wstawiania elementów działa na podstawie LinkedList z hashSet
- TreeSet - Implementacja seta, która przechowuje elementy w posortowanej kolejności (w porządku naturalnym lub na podstawie komparatora).

### Map
przechowuje pary klucz-wartość. Każdy klucz jest unikalny, ale wartości mogą się powtarzać mamy 4 główne implementacje nie implementuje interfejsu Collection

- HashMap - implemetacja mapy oparta na hashowaniu, bardzo szybka w operacjach wstawiania, usuwania i pobierania jednak nie gwarantuje zadnej kolejnosci.
- LinkedHashMap - implementacja mapy podobna do hashMap jednak zachowuje kolejność wstawiania elementów dzięki LinkedList
- TreeMap - Implementacja mapy, która przechowuje klucze w posortowanej kolejności (na podstawie porównania naturalnego lub komparatora)
- HashTable - Starsza wersja `HashMap`, która jest synchronizowana, ale rzadko używana ze względu na wydajność.

### Queue
struktura danych, która przechowuje elementy w określonej kolejności, zazwyczaj w kolejności, w jakiej zostały dodane - FIFO mamy 3 implementacje:
- LinkedList - Może również działać jako kolejka, implementując interfejs Queue
- PriorityQueue - Kolejka która przechowuje elementy w porządku priorytetowym najwyzszy priorytet pierwszy
- ArrayDeque - Szybsza implementacja kolejki w porównaniu do LinkedList, działająca na tablicach dynamicznych.

### Deque
to interfesj/struktura danych, która pozwala na dodawanie i usuwanie elementów z obu końców (przodu i tyłu). Mamy 2 implementacje:

- ArrayDeque - wydajna implementacja Deque oparta na tablicach
- LinkedList - może działać jako deque

### Stack
Implementacja klasycznej struktury danych, działająca w sposób LIFO (Last In, First Out). Może być używana w przypadku, gdy elementy są przetwarzane w odwrotnej kolejności.
