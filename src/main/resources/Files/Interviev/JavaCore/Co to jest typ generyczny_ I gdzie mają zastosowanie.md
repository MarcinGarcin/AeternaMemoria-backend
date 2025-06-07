Typ generyczny to mechanizm w Javie, który pozwala pisać uniwersalne klasy, interfejsy i metody, które działają z różnymi typami danych, zapewniając bezpieczeństwo typów w czasie kompilacji.Dawniej np listy mogły przechowywać tylko typy Object co w momencie pobierania danych wymagało rzutowanie natomiast teraz możemy użyc

```
List<String> lista = new ArrayList<>();
lista.add("Hello");
String s = lista.get(0);
```
zamiast

```
List lista = new ArrayList();
lista.add("Hello");
String s = (String) lista.get(0);
```
Zapewnia nam to bezpieczeństwo typów.

Przykładowo, zamiast pisać klasę Box, która może przechowywać tylko String lub Integer, używamy parametru typu (T):
```
class Box<T> { // T oznacza dowolny typ
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

```
