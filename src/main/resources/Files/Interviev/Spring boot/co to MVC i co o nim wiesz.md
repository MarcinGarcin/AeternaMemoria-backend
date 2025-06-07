(Model-View-Controller) to popularny wzorzec architektoniczny stosowany w tworzeniu aplikacji, szczególnie w aplikacjach webowych. Celem MVC jest rozdzielenie różnych aspektów aplikacji, aby umożliwić łatwiejsze zarządzanie kodem, testowanie i rozwój. MVC dzieli aplikację na trzy główne komponenty:

- **Model**  
    Model odpowiada za zarządzanie danymi aplikacji oraz logiką biznesową. Przechowuje dane aplikacji, manipuluje nimi i reaguje na zmiany danych, przekazując je dalej do widoku lub kontrolera. W aplikacjach webowych model może reprezentować obiekty powiązane z bazą danych (np. encje JPA).
    
- **View**  
    Widok jest odpowiedzialny za prezentację danych użytkownikowi. Zawiera elementy interfejsu użytkownika, takie jak formularze, tabele, wykresy itp. Widok pobiera dane z modelu i wyświetla je w odpowiedni sposób, ale nie zmienia danych. Może to być np. HTML generowany w aplikacji webowej.
    
- **Controller**  
    Kontroler zarządza logiką aplikacji, odbiera akcje od użytkownika (np. kliknięcia, formularze) i na ich podstawie decyduje, co zrobić z danymi (np. modyfikować model, wybrać odpowiedni widok). Kontroler łączy model z widokiem, przetwarzając dane i decydując, jak będą one wyświetlane.