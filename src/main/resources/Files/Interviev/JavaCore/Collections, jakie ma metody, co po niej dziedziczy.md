Collection jest interfejsem z implementacjami domyslnych metod (default), ze wzgledu że jest to interfejst nic nie może po nim dziedziczyć, jednak implementują go takie obiekty jak:
- List  oraz wszystkie jej implementacje.
- Set oraz wszystkie jego implementacje
- Queue oraz wszystkie jej implementacje
- Deque oraz wszystkie jej implementacje


#### MAPA NIE IMPLEMENTUJE KOLEKCJI
   

Oto najważniejsze metody interfejsu Collection
#### **Sortowanie**

- `sort(List<T> list)` – sortuje listę rosnąco (wg `Comparable`).
- `sort(List<T> list, Comparator<? super T> c)` – sortowanie z własnym komparatorem.

#### **Wyszukiwanie**

- `binarySearch(List<T> list, T key)` – wyszukuje element w **posortowanej** liście (O(log n)).
- `binarySearch(List<T> list, T key, Comparator<? super T> c)` – wyszukiwanie z własnym komparatorem.

####  **Mieszanie i obracanie**

- `shuffle(List<?> list)` – losowo przestawia elementy w liście.
- `rotate(List<?> list, int distance)` – obraca listę o podaną liczbę miejsc.

#### **Minimalne i maksymalne wartości**

- `min(Collection<? extends T> coll)` – zwraca najmniejszy element.
- `max(Collection<? extends T> coll)` – zwraca największy element.

####  **Wypełnianie i zamiana elementów**

- `fill(List<? super T> list, T obj)` – wypełnia listę podanym elementem.
- `replaceAll(List<T> list, T oldVal, T newVal)` – zamienia wszystkie wystąpienia wartości `oldVal` na `newVal`.

####  **Niezmienne kolekcje (Immutable Collections)**

- `unmodifiableList(List<? extends T> list)` – zwraca niemodyfikowalną listę.
- `unmodifiableSet(Set<? extends T> set)` – zwraca niemodyfikowalny zbiór.
- `unmodifiableMap(Map<? extends K, ? extends V> map)` – zwraca niemodyfikowalną mapę.

####  **Synchronized Collections (do programowania współbieżnego)**

- `synchronizedList(List<T> list)` – zwraca zsynchronizowaną wersję listy.
- `synchronizedSet(Set<T> set)` – zwraca zsynchronizowany zbiór.
- `synchronizedMap(Map<K, V> map)` – zwraca zsynchronizowaną mapę.

####  **Singleton Collections (kolekcje jednoelementowe)**

- `singleton(T obj)` – zwraca listę z jednym elementem.
- `singletonList(T obj)` – zwraca niemodyfikowalną listę jednoelementową.
- `singletonMap(K key, V value)` – zwraca niemodyfikowalną mapę jednoelementową.

####  **Częstotliwość i unikalność elementów**

- `frequency(Collection<?> c, Object o)` – zwraca liczbę wystąpień `o` w kolekcji `c`.
- `disjoint(Collection<?> c1, Collection<?> c2)` – sprawdza, czy kolekcje `c1` i `c2` nie mają wspólnych elementów.