immutable (niemutowalny) oznacza, że obiekt, po jego utworzeniu, nie może być zmieniany. Takie obiekty są zaprojektowane w taki sposób, że ich stan nie może być modyfikowany po ich zainicjowaniu.

Kluczowe cechy to:
- Brak metod modyfikujacych stan oraz seterów
- Wszystkie pola muszą byc final
- Są one bezpieczne wątkowo


Aby stworzyć klase niemutowalną trzeba:
- Zadeklarować ją jako final
- Wszystkie pola muszą byc final
- Pola muszą byc inicjalizowane tylko w konstruktorze
- Brak metod modyfikujących stan obiektu


Zalety niemutowalnosci to:
- Bezpieczenstwo wątkowe
- Łatwiejsze debugowanie i testy
- Wieksza wydajnosc
- Wieksza przewidywalnosc zachowania