Wątek to najmniejsza jednostka wykonawcza w programie. W Javie każdy program uruchamiany ma co najmniej jeden wątek – "main thread" (wątek główny). Można tworzyć wiele wątków, które działają jednocześnie (współbieżność).

Java obsługuje wielowątkowość za pomocą klasy Thread oraz interfejsu Runnable.
### Różnice między wątkiem a procesem

##### Wątek
- Mała jednostka wykonawcza w procesie
- Współdzieli pamięć z innymi wątkami w tym samym procesie
- Kazdy wątek ma własny stos, ale sterte wsółdzieli z innymi w tym samym procesie
- łatwa komunikacja między wątkami, ponieważ współdzielą pamięć
- Małe zużycie zasobów w porównaniu do procesu


##### Proces

- Samodzielna jednostka wykonawcza
- Każdy proces ma własną pamięć
- Procesy wymagają IPC (Inter-Process Communication)
- większe zużycie RAM i CPU
### Tworzenie wątków 

#### Dziedziczenie po Thread 

```
class MyThread extends Thread {
    public void run() {
        System.out.println("Wątek działa: " + Thread.currentThread().getName());
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start(); // Uruchomienie nowego wątku
    }
}

```

Nie zaleca się ponieważ blokuje możliwość dziedziczenia po klasach.


#### Implementacja Runnable

```
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Wątek działa: " + Thread.currentThread().getName());
    }
}

public class RunnableExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
    }
}

```
Lepsze odejscie od Thread ponieważ nie blokuje mozliwosci dziedziczenia


#### Uzycie ExecutorService (Aktualnie najlepsze)

```
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2); // 2 wątki
        executor.submit(() -> System.out.println("Wątek działa!"));
        executor.shutdown(); // Kończymy pracę executorów
    }
}

```