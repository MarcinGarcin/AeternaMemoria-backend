
### Start()
- start() jest metodą wątku i jest wywoływana, aby uruchomić nowy wątek.
- Kiedy wywołujesz metodę start() na obiekcie wątku, tworzy się nowy wątek systemowy (nowa jednostka wykonawcza) i zaczyna działać równolegle z głównym wątkiem oraz innymi wątkami.
- Metoda start() nie uruchamia bezpośrednio kodu w obrębie metody run(), ale uruchamia cały proces związany z tworzeniem nowego wątku i wykonywaniem metody run() w tym wątku.

### run()
- To metoda, która zawiera kod do wykonania w wątku. Możesz zdefiniować tę metodę w klasie, która implementuje Runnable lub dziedziczy po Thread.
- Wywołanie run() nie tworzy nowego wątku, tylko po prostu wykonuje kod w tym samym wątku, który wywołał metodę run().
- Zwykle nie powinno się wywoływać run() bezpośrednio, ponieważ wtedy kod w metodzie run() będzie wykonywany w tym samym wątku, a nie w nowym wątku