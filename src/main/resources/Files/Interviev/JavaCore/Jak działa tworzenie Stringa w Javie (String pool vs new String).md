### Literały (String Pool)

Znajduje sie w metaspace poza sterta

Java tworzy specjalne miejsce w pamięci na stringi tzw String pool i przechowuje tam unikalne Stringi, zaś jeżeli powstaną dwa takie same to jest przechowywana jedna instancja
```
String text = "HelloWorld";
```
#### Zalety
- Mniejsze zużycie pamięci. dzieki String Pool
- Szybszy dostęp, ponieważ java je cachuje 
- Szybsze porównania zamiast metody equals używamy ==
#### Wady 
- Może prowadzić do współdzielenia referencji.
- Poufne dane moga byc dlugo nieusuwane z pamieci.

### new String
Znajduje sie w stercie

Aby tak utworzonego Stringa przeniesć do StringPoola można uzyć .intern()
```
String text = new String("HelloWorld");
```
#### Zalety
- Tworzy nową instancję Stringa
- Omijamy string poola czyli wrazliwe dane nie są tak długo w pamieci
- Mozna konwertowac z byte[] i char[] 

#### Wady
- Wieksze zużycie pamięci, kazdy new String tworzy nową instancje
- Wolniejsze działanie, ponieważ każdy obiekt musi byc zaalokowany
- nie działa == tylko trzeba uzywac equals