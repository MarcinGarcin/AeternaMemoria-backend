Wyciek pamięci w Javie to sytuacja, w której obiekty pozostają w pamięci, mimo że nie są już potrzebne. Powoduje to stopniowy wzrost zużycia pamięci RAM, co może prowadzić do OutOfMemoryError i spowolnienia działania aplikacji. Jednak nie spowoduje to awarii wskaźników tak jak w C++, po którym całkowicie tracimy dostęp do obiektu.

#### Jak to działa w Javie?
Java automatycznie zarządza pamięcia dzięki Garbage Collector, jednak są pewne sytuacje w których wycieki są możliwe i GC nie będzie mógł ich usunąć.
- Obiekty są nadal referencjonowane , mimo że nie są już używane.
- Statyczne kolekcje lub singletony przechowują referencje do obiektów przez cały czas działania aplikacji.
- Źle zarządzane wątki zatrzymują nieużywane obiekty w pamięci.
- Niepoprawne użycie ThreadLocal, które przechowuje wartości dla wątku, ale nie są one usuwane po zakończeniu pracy.

#### Przykład
```
import java.util.ArrayList;
import java.util.List;

public class MemoryLeakJava {
    private static final List<byte[]> leakyList = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            leakyList.add(new byte[1024 * 1024]);
        }
    }
}
```
##### **GC nie zwolni pamięci**, bo obiekty wciąż są referencjonowane.
