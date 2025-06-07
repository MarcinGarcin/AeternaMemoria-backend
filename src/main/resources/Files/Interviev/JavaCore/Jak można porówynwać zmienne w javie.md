### ==
Sprawdza on referencje, czyli czy dane są przechowywane pod tym samym adresem używamy do:
- Typów prymitywnych
- Stringów jeżeli są one literałami, czyli są przechowywane w StringPool ale lepiej equals
- Dla wrapperów w zakresie -128 do 127

### equals
Sprawdza on wartość obiektów i jego pól, korzysta z hashcode używamy do:
- Typów referencyyjnych
- Strinów
- Kolekcji

### CompareTo
Jest używane do porównywania obiektów i implementuje interfejs Comparable<T> jest niezalezny od equals i hashcode
