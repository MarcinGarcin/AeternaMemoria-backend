#### Repository
Repozytorium to katalog, w którym Git przechowuje pliki projektu oraz pełną historię ich zmian. Może być lokalne lub zdalne. W repozytorium śledzone są wszystkie zmiany, co umożliwia łatwe cofanie się do wcześniejszych wersji i współpracę z innymi osobami.

#### Commit
Commit to zapisanie zestawu zmian w repozytorium wraz z opisem, który mówi, co zostało zmodyfikowane. Każdy commit jest identyfikowany unikalnym hashem  i tworzy punkt kontrolny w historii projektu. Commit nie jest automatycznie wysyłany do zdalnego repozytorium – aby inni mogli go zobaczyć, trzeba wykonać git push. Aby utworzyć commit trzeba:
```
git add .
git commit -m "Opis zmian"
```

#### Branch
branch to osobna ścieżka rozwoju w repozytorium, która pozwala pracować nad nowymi funkcjami bez wpływu na główną linię kodu. Domyślną gałęzią w większości repozytoriów jest main (lub dawniej master), ale można tworzyć dowolne inne gałęzie do pracy nad nowymi funkcjonalnościami. Po zakończeniu pracy gałąź może zostać scalona z główną gałęzią za pomocą git merge lub git rebase. aby stworzyć i przełączyc sie na nowa gałąź:
```
git branch nowa_galaz
git checkout nowa_galaz  
```

#### Merge
Merge łączy zmiany z jednej gałęzi do drugiej, np. po zakończeniu pracy nad nową funkcją. Może być fast-forward (jeśli gałąź nie miała dodatkowych commitów) lub merge commit (jeśli zmiany były niezależne). Czasami merge powoduje konflikty, które trzeba ręcznie rozwiązać przed zakończeniem operacji. Aby zmergować branch z main trzbea:
```
git checkout main /// przełączenie sie na maina
git merge feature-branch /// dolaczenie brancha do maina
```

#### Pull i Push
git push – jeżeli juz zrobiłes commita na lokalny serwer wysyła je do zdalnego repozytorium, dzięki czemu inni użytkownicy mogą je zobaczyć.
git pull – Pobiera najnowsze zmiany z zewnętrznego repozytorium i łączy je z lokalną wersją kodu.
Pull działa jak git fetch (pobranie zmian) + git merge (połączenie zmian), co może powodować konflikty, jeśli zmiany lokalne różnią się od pobranych.
```
/// zdalne repo najczesciej nazywa sie origin
git push origin main //// pushujemy tytaj na brancha main
git pull origin main ///// pullujemy z brancha main

```

#### Remote (zdalne repozytorium)
Zdalne repozytorium to wersja repozytorium przechowywana na serwerzenp Github Można je dodać lokalnie za pomocą git remote add, a następnie używać git push i git pull, aby synchronizować zmiany między lokalnym i zdalnym repozytorium. Współpraca zespołowa zwykle odbywa się poprzez pracę na gałęziach i wysyłanie zmian do zdalnego repozytorium.
Aby dodać zdalne repo trzeba:
```
git remote add origin https://github.com/MarcinGarcin/jakiesrepo.git
```

#### Clone
git clone to pobranie pełnej kopii istniejącego repozytorium na lokalny komputer. Nie jest to tylko pobranie plików – Git kopiuje całą historię zmian, dzięki czemu można pracować w pełni niezależnie. Po sklonowaniu repozytorium można wykonywać operacje pull, push i commit bez konieczności ponownego pobierania kodu.
```
git clone https://github.com/user/repo.git
```


#### Checkout / Switch
git checkout lub jego nowocześniejszy odpowiednik git switch pozwala zmieniać aktualnie używaną gałąź w repozytorium. Można go także użyć do przywracania wcześniejszych wersji plików lub przełączania się na konkretny commit. Komenda checkout była używana do wielu rzeczy, dlatego Git wprowadził switch i restore, aby zwiększyć czytelność poleceń.
```
git checkout main  # lub nowocześniej:
git switch main
```

#### Rebase
git rebase to alternatywa dla merge, która zmienia historię commitów, aby wyglądały jakby były stworzone na nowej podstawie. Jest szczególnie użyteczny, gdy chcemy utrzymać czystą liniową historię, unikając merge commitów. Przykładowo, jeśli gałąź feature jest nieaktualna względem main, możemy wykonać git rebase main, aby przepisać historię tak, jakby feature zaczynał się od aktualnego main.
```
git rebase main
```

#### Stash
git stash pozwala tymczasowo zapisać zmiany bez commitowania ich do repozytorium, np. gdy musisz nagle przełączyć się na inną gałąź. Stash przechowuje zmiany w pamięci podręcznej, które można później przywrócić git stash pop. Przydatne, gdy nie chcesz robić "brudnych" commitów, ale musisz na chwilę odłożyć pracę.
```
git stash
git stash pop  # Przywraca zmiany
```

#### Tag
git tag pozwala oznaczać konkretne commity, np. aby wskazać wersję wydania (v1.0, v2.3). Istnieją dwa typy tagów: lekkie (zwykłe wskazanie na commit) i annotowane (z dodatkowymi metadanymi, jak autor i data). Tagowanie jest często używane w projektach do oznaczania stabilnych wersji przed publikacją.
```
git tag v1.0
git push origin v1.0
```

#### Cherry-pick
git cherry-pick pozwala na selektywne przenoszenie konkretnego commita na inną gałąź, bez potrzeby mergowania całej historii. Jest przydatny, gdy chcemy dodać poprawkę do innej gałęzi bez wprowadzania zbędnych zmian. 
```
git cherry-pick <commit_hash>
```

#### Reset
git reset służy do cofania zmian, usuwania commitów i modyfikowania historii repozytorium.
- `git reset --soft HEAD~1` – cofa ostatni commit, ale zachowuje zmiany w staging area.
- `git reset --mixed HEAD~1` – cofa commit i usuwa go ze staging area, ale pliki zostają w katalogu. 
- `git reset -hard HEAD~1 – całkowicie usuwa commit i jego zmiany. Nie można tego cofnąć!


#### Revert
git revert to bezpieczna alternatywa dla reset, ponieważ zamiast usuwać commit, tworzy nowy commit, który odwraca zmiany. Dzięki temu historia pozostaje nienaruszona i można go używać w zespołowych projektach. 
```
git revert <commit_hash>
```