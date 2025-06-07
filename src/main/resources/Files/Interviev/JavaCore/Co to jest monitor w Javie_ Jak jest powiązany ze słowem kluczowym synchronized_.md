Monitor w Javie to mechanizm synchronizacji, który zapewnia wyłączny dostęp do zasobów współdzielonych w środowisku wielowątkowym. Jest to sposób na zapewnienie, że tylko jeden wątek może wykonywać daną sekcję kodu w danym momencie, co pozwala uniknąć problemów takich jak race condition czy deadlock.

Każdy obiekt w Javie ma swój własny monitor, który jest używany do synchronizacji dostępu do sekcji krytycznych. Kiedy wątek chce wykonać kod w sekcji krytycznej, musi uzyskać dostęp do monitora związanego z danym obiektem.



Słowo kluczowe synchronized w Javie jest używane do synchronizacji dostępu do metod lub bloków kodu, co w praktyce oznacza, że używa monitora obiektu, na którym została wywołana synchronizacja.