metoda wbudowana w klasę Thread, która wstrzymuje działanie bieżącego wątku na określoną liczbę milisekund. Po tym czasie wątek wraca do stanu RUNNABLE, ale nie ma gwarancji, że od razu dostanie czas procesora – zależy to od planisty wątków (scheduler).


### ograniczenia Thread.sleep()

- Nie zwalnia blokad – Jeśli wątek ma zablokowany zasób (synchronized), to nadal go blokuje podczas sleep().
- Nie gwarantuje dokładnego czasu snu – Czas pauzy zależy od systemu operacyjnego i planisty wątków.
- Nie gwarantuje dokładnego czasu snu – Czas pauzy zależy od systemu operacyjnego i planisty wątków.
- Może zostać przerwany (nterruptedException – Inny wątek może go obudzić przez interrupt().
- Nie wpływa na inne wątki – Thread.sleep() pauzuje tylko bieżący wątek, inne działają normalnie.