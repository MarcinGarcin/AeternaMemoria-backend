Transakcja to zbiór operacji na bazie danych, który jest wykonywany jako jedna całość. Oznacza to, że jeśli jedna operacja się nie powiedzie, cała transakcja jest 
wycofywana -- rollback, aby baza danych pozostała w spójnym stanie.


### Cechy transakcji (ACID)
- Atomicity - oznacza niepodzielność transakcji, albo wykona się całosć albo wcale
- Consistency - po zakończeniu operacji dane w bazie danych muszą pozostać spójne
- Isolation - transakcje wykonywane jednoczesnie nie mogą sobie przeszkadzać
- Durability - po zatwierdzeniu, commitcie zmiany są trwałe


### Transakcje w sql
W SQL transakcje są realizowane za pomocą BEGIN TRANSACTION, COMMIT i ROLLBACK
```
BEGIN TRANSACTION;

UPDATE accounts SET balance = balance - 100 WHERE id = 1;
UPDATE accounts SET balance = balance + 100 WHERE id = 2;

COMMIT; 

```
W przypadku niepowodzenia którejś z operacji używamy `ROLLBACK;`

### Transakcje w Spring Boot
Jeśli używasz Spring Boot + JPA, transakcjami można zarządzać automatycznie za pomocą @Transactional.
```
@Service
public class BankService {

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public void transferMoney(Long fromAccountId, Long toAccountId, double amount) {
        Account fromAccount = accountRepository.findById(fromAccountId).orElseThrow();
        Account toAccount = accountRepository.findById(toAccountId).orElseThrow();

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }
}
```

### Jak działa @Transactional?
- @Transactional oznacza, że Spring otworzy transakcję na początku metody i zamknie ją po zakończeniu.
- Jeśli metoda rzuci wyjątek nieobsłużony (RuntimeException lub Error), Spring wycofa transakcję (rollback).
- Jeśli metoda zakończy się poprawnie, Spring zatwierdzi transakcję (commit).


### Jak działa propagacja transakcji?
W springu mamy kilka opcji propagacji transakcji ustawiamy je poprzez:
```
@Transactional(propagation = Propagation.NazwaOpcji)
```

#### Rodzaje propagacji:
- REQUIRED (domyślne) - Dołącza do instniejącej transakcji albo tworzy nową
- REQUIRES_NEW - Zawsze tworzy nową transakcje, zawieszajac poprzednią
- NESTED - tworzy transakcje wewnątrz istniejącej transakcji
- SUPPORTS - Używa transakcji jeśli istnieje ale nie wymaga jej
- NOT_SUPPORTED - wykonuje metoda poza transakcją
- MANDATORY - wymaga istniejącej transakcji inaczej rzuca wyjatek
- NEVER - rzuca wyjatek jesli istnieje transakcja