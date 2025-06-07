#### Deadlock

Zakleszczenie (ang. deadlock) to sytuacja w programowaniu współbieżnym, w której dwa lub więcej wątków są wzajemnie zablokowane, czekając na zasoby, które są w posiadaniu innych wątków. W wyniku tego wątki nigdy nie mogą zakończyć swojego działania, ponieważ żaden z nich nie jest w stanie zwolnić zasobów, których potrzebują, aby kontynuować swoją pracę.

Załóżmy, że mamy dwa wątki: wątek A i wątek B, oraz dwa zasoby: zasób X i zasób Y.
1. Wątek A zajmuje zasób X i czeka na zasób Y, który jest w posiadaniu wątku B.
2. Wątek B zajmuje zasób Y i czeka na zasób X, który jest w posiadaniu wątku A.


#### Race condition
to sytuacja, która występuje w programowaniu wielowątkowym, kiedy wynik działania programu zależy od kolejności, w jakiej wykonają się różne wątki, a kolejność ta może być nieprzewidywalna. W rezultacie, gdy wątki wykonują operacje na wspólnych zasobach w niezsynchronizowany sposób, może dojść do błędów lub niewłaściwych wyników.


Dzieje się tak np w przypadku gdy dwa wątki maja inkrementować wartość 

1. Wątek a odczytuje wartość licznika
2. Wątek b dczytuje wartość licznika
3. Wątek a inkrementuje licznik i go zapisuje
4. Wątek b inkrementuje licznik i go zapisuje

Ostatecznie inkrementacja została przeprowadzaona 2 razy jednak licznik zwiekszył się tylko o jeden. Aby to rozwiązać można dopisać do opisu pola słowo synchronized



#### Starvation
Starvation (Głodzenie) to problem w programowaniu wielowątkowym, który występuje, gdy jeden lub więcej wątków nie mogą uzyskać dostępu do zasobów lub procesora przez dłuższy czas, ponieważ inne wątki stale monopolizują te zasoby. Z powodu tej sytuacji wątki głodujące nie mogą wykonać swojej pracy, co prowadzi do ich "zablokowania" w oczekiwaniu na dostęp do zasobów.


Załóżmy, że mamy w systemie wątki o różnych priorytetach: wątek A, B i C. Wątek A ma wysoki priorytet, a wątki B i C mają niski priorytet. Jeśli system planuje wątki w sposób, który preferuje te o wyższym priorytecie (np. poprzez planowanie na podstawie priorytetu), to wątki B i C mogą nigdy nie dostać szansy na wykonanie, ponieważ wątek A ciągle dostaje dostęp do procesora. W rezultacie wątki B i C są "głodzone", ponieważ nigdy nie mogą przejść do stanu wykonywania.


