@Service to adnotacja używana do oznaczania klasy, która pełni rolę serwisu w aplikacji. Klasa oznaczona tą adnotacją jest automatycznie wykrywana przez Springa, a Spring dba o jej cykl życia i wstrzykiwanie do innych komponentów.

W warstwie serwisów przechowujemy logikę biznesową i operacje, które są wykonywane na danych. Serwis działa jako pośrednik pomiędzy warstwą kontrolera (gdzie obsługujemy żądania HTTP) a warstwą repozytoriów (gdzie przechowujemy dane w bazie danych).

#### Rola @Service

- Dostarczanie logiki biznesowej: W serwisach implementujemy funkcjonalności aplikacji, takie jak obliczenia, walidacje, czy operacje na danych.
- Wstrzykiwanie zależności: Serwisy mogą wstrzykiwać inne serwisy, repozytoria, czy komponenty, aby korzystać z ich funkcji.
- Modularność i testowalność: Serwis pomaga w utrzymaniu czystości kodu, umożliwiając testowanie logiki biznesowej w sposób niezależny od warstwy kontrolera i repozytoriów.