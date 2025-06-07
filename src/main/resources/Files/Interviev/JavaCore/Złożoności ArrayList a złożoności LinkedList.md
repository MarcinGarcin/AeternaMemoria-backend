
### ArrayList:
- Dostęp do elementu O(1) - gdy mamy indeks obiektu dostęp jest natychmiastowy ponieważ jest to implementacja oparta na tablicy
- Dodanie elementu na końcu O(1) - dodanie elementu na końcu jest natychmiastowe ponieważ nie musimy przesuwać innych elementów
- Dodanie elementu w środku O(n) - dodanie elementu w środku wymaga przesunięcia wszystkich elementów za tą pozycją o jedno miejsce
- Usunięcie elementu O(n) podobnie jak przy dodawaniu w środku, usuwanie wymaga przesuwania reszty elementów
- Pobranie rozmiaru O(1) pobranie rozmiaru listy jest natychmiastowe ponieważ jest on przechowywany
- Zamiana elementu O(1) gdy posiadamy indeks elementu który chcemy zamienić operacja nie wymaga przesuwania zadnych elementów czyli jest natychmiastowe.


### LinkedList:
- Dostęp do elementu O(n) - musimy przejść przez poprzedzające dane nasz elementy aby pobrać dane z LinkedList, bierze się to z architektury LinkedList która opiera się na nodach w których kazdy ma adres poprzedniego i następnego noda w pamieci a nie jest jednym blokiem jak ArrayList
- Dodanie elementu na końcu O(1) - jeżeli mamy wskaźnik na ostatni element, nie musimy nic przesuwać tylko zmieniamy adres nastęonego noda w ostatnim nodzie na wstawiany element
- Usunięcie elementu w środku O(1)/O(n) - jeżeli mamy referencje do usuwanego elementu operacja jest O(1), jeżeli nie to musimy przeszukać cała liste w poszukiwaniu go i wtedy jest O(n)
- Pobranie rozmiaru O(1) pobranie rozmiaru listy jest natychmiastowe ponieważ jest on przechowywany
- Zamiana elementu O(n) ponieważ dostęp do elementu wymaga przejscia całej listy


## Podsumowanie

- ArrayList jest szybszy w przypadku częstego dostępu do elementów i rzadkiego dodawania/usuwania w środku listy.


- LinkedList jest szybszy w przypadku częstego dodawania lub usuwania elementów na początku i w środku listy, ale dostęp do elementów i ich zmiana są wolniejsze.
