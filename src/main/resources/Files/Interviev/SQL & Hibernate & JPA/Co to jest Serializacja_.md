Serializacja to proces, w którym obiekt w pamięci (np. obiekt klasy w Javie) jest przekształcany na format, który można przechować w pliku, przesłać przez sieć lub zapisać w bazie danych. Celem serializacji jest zapisanie stanu obiektu w sposób, który umożliwi jego późniejsze odtworzenie (deserializacja).


#### Ważne aspekty serializacji
- UID (serialVersionUID) – jest to unikalny identyfikator wersji klasy, który zapewnia kompatybilność w przypadku zmian w strukturze klasy (np. dodania nowych pól). Jeśli klasa się zmienia (np. zmieniają się pola), to serializacja może się nie udać, chyba że serialVersionUID zostanie odpowiednio zaktualizowane.
- Transient – jeśli chcemy, aby jakieś pole w obiekcie nie było serializowane, możemy oznaczyć je słowem kluczowym transient. Takie pole nie zostanie zapisane podczas serializacji.
