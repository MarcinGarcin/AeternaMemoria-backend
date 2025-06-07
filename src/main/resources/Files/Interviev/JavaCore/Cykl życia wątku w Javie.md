Wątek w Javie przechodzi przez kilka stanów, które określają jego aktualne działanie. Java definiuje te stany w klasie Thread.State.


#### New
- Wątek został utworzony new Thread(), ale jeszcze nie wystartował.

#### Runnable

- Wątek został uruchomiony start(), ale może czekać na dostęp do CPU.
- JVM zarządza kolejnością wykonywania wątków.

#### BLOCKED
- Wątek czeka na dostęp do sekcji synchronizowanej (synchronized).

#### WAITING

- Wątek czeka na sygnał notify() i nie ma limitu czasu.


#### TIMED_WAITING
- Wątek czeka określony czas sleep(), join(timeout), wait(timeout).


#### TERMINATED
- Wątek zakończył działanie (normalnie lub z wyjątkiem).