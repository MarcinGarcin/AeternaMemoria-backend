### GetMapping
Adnotacja `@GetMapping` służy do obsługi żądań GET. Używana jest do pobierania danych z serwera. Może zwracać zarówno pojedynczy obiekt, listę obiektów, jak i zwykły tekst lub HTML. Możemy przekazywać parametry zapytania za pomocą `@RequestParam` lub dynamiczne ścieżki za pomocą `@PathVariable`.

### PostMapping
Adnotacja `@PostMapping` obsługuje żądania POST, które służą do wysyłania danych na serwer w celu utworzenia nowego zasobu. Dane zazwyczaj są przesyłane w ciele żądania jako JSON i deserializowane na obiekt Java.

### PutMapping
`@PutMapping` obsługuje żądania PUT, które są używane do pełnej aktualizacji istniejącego zasobu. Jeśli obiekt już istnieje, zostanie nadpisany nowymi danymi.

### DeleteMapping
Adnotacja `@DeleteMapping` obsługuje żądania DELETE i służy do usuwania zasobu na podstawie podanego identyfikatora.

### PatchMapping
Adnotacja `@PatchMapping` obsługuje żądania PATCH i pozwala na częściową aktualizację zasobu, np. zmianę jednego pola zamiast przesyłania całego obiektu.
