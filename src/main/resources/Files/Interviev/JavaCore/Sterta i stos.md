W javie występują dwa głowne obszary przechowywania pamięci:
#### Stos
 - Szybka pamięć używana do przechowywania zmiennych lokalnych i wywołań metod.  
 - Działa na zasadzie LIFO (Last In, First Out) – ostatni element dodany na stos jest pobierany jako pierwszy.  
 - Każde wywołanie metody tworzy nową ramkę stosu, a po zakończeniu metoda ta jest usuwana.  
 - Automatyczne zarządzanie pamięcią – po zakończeniu metody jej dane są usuwane

#### Sterta
-  Przechowuje wszystkie obiekty w Javie. 
-  Obiekty pozostają w pamięci tak długo, jak istnieją do nich referencje.  
- Zarządzana przez Garbage Collector (GC) – usuwa obiekty, do których nie ma referencji.  
- Wolniejsza od stosu, ale bardziej elastyczna.



 ![[Pasted image 20250311150726.png]]
 

 