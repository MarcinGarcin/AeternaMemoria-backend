#### Garbage collector
Jest to mechanizm automatycznego zarządzania pamięcią który odpowiedzialny jest za usuwanie nieużywanych obiektów z pamięci, zapobiega on wyciekom pamięci

Procesy działania GC:
- Oznaczanie - zaczyna od oznaczenia obiektów, które są wciąż osiągalne w programie. Oznaczone obiekty to te, do których istnieją referencje w ramach bieżącego działania programu.
- Zamiatanie - Po oznaczeniu obiektów, które są wciąż w użyciu, GC usuwa te, do których nie ma żadnych referencji. Zwalnia to pamięć.
- Kompaktowanie - GC może przenosić pozostałe obiekty w pamięci w taki sposób, aby nie pozostawały dziury pamięciowe



Podział pamięci w JVM
#### Metaspace
Znajduje się w pamięci natywnej, czyli poza pamięcia JVM jest zarządzana przez system operacyjny

Służy do przechowywania takich danych jak:
- Informacje o załadowanych klasach.
- Stałe string poola
- Metadane refleksji czyli wszystkie pola,metody i informacje zawarte w klasie
- Metody statyczne klas

Metaspace to nazwa od javy 8 wczesniej był PermGen


#### Sterta
Znajduje się w pamięci JVM

Służy do przechowywania takich danych jak:
- Obiekty tworzone za pomocą new.
- tablic
- Referencji do obiektów

Sterta jest podzielona na generacje w celu okreslania ich cyklu życia i optymalizowania działania Garbage collectora;

Young Generation:
	Eden space  - nowo utworzone obiekty
	Survivor Spaces - obiekty które przeżyły pierwsze czyszczenie GC

Old Generation:
	 Obiekty które istnieją dłużej np Singletony


#### Stos
Znajduje się w pamięci JVM i każdy wątek ma swój własny

Służy do przechowywania takich danych jak:
- Zmienne lokalne
- Referencje do obiektów na stercie
- Ramki wywołan metod (return, argumenty metody, zmienne lokalne)


#### PC register
Przechowuje adres aktualnie wykonywanej instrukcji cos jak PC z assemblera
