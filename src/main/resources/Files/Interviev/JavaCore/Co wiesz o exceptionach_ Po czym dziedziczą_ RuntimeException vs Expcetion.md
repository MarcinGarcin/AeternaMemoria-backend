Wszystkie wyjątki i błędy dziedziczą po Throwable
java.lang.Object
  └── java.lang.Throwable
       ├── java.lang.Error
       └── java.lang.Exception
            ├── java.lang.RuntimeException

- Throwable - Jest podstawową klasą bazową dla wyjątków i błędów, zawiera w sobie metody do obsługi śledzenia stosu.
- Exception (checked exception) - reprezentuje wyjątki które muszą byc obsłużone blokiem try catch lub metoda/klasa musi być oznaczona exceptions
- RuntimeExceptions (unchecked exeption) dziedziczy po exceptions, można ją obsłużyć ale nie trzeba
- Errors - reprezentuje poważne błędy systemowe, nie powinno się ich przechwytywać ponieważ są poza kontrolą aplikacji, zazwyczaj oznaczają ze program jest źle zaprojektowany