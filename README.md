# Electronic Music for People Who Don't Like Electronic Music

Projekt systemu ekspertowego w języku Drools realizujący kontekstowy dobór albumów muzyki elektronicznej na podstawie preferencji i reakcji użytkownika.

## Środowisko i wymagania
- **Eclipse IDE:** 2021-09R
- **Java:** JDK 11
- **Drools Runtime:** 7.46
- **Zależności zewnętrzne:**
  - `lib/json-20240303.jar` (`org.json`) – biblioteka do parsowania zewnętrznego pliku zasobowego JSON, dołączona bezpośrednio w projekcie i dodana do *Build Path* (źródło: https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar).
  - Pozostałe elementy interfejsu wykorzystują standardową bibliotekę JDK 11 (Swing).

## Architektura projektu
- `src/main/java/com/sample/Main.java` – uruchomienie sesji KIE (`ksession-rules`), wczytanie zasobów i przekazanie obiektu interfejsu jako global.
- `src/main/java/com/sample/Gui.java` – generyczna warstwa GUI (Swing: `JOptionPane`, `JRadioButton`) bez danych przedmiotowych.
- `src/main/java/com/sample/ResourceCatalog.java` – obsługa odczytu zewnętrznego pliku JSON z tekstami wyświetlanymi w interfejsie.
- `src/main/resources/META-INF/kmodule.xml` – konfiguracja bazy wiedzy (`com.sample.rules`) i sesji Drools.
- `src/main/resources/com/sample/rules/01_model.drl` – deklaracje typów wyliczeniowych (`declare enum`) oraz struktur faktów przedmiotowych (`declare`).
- `src/main/resources/com/sample/rules/02_start_and_finish.drl` – reguły obsługujące pytanie początkowe, wybór punktu startowego oraz zakończenie wnioskowania i wyświetlenie polecanego albumu.
- `src/main/resources/com/sample/rules/03_exploration_rules.drl` – baza reguł produkcji obsługująca kontekstowy dialog i przejścia między albumami.
- `src/main/resources/data/resources.json` – zewnętrzny plik zasobowy (UTF-8) z treściami pytań, nazwami albumów i opcjami odpowiedzi.
- `lib/json-20240303.jar` – dołączona biblioteka `org.json`.

## Import i uruchomienie w Eclipse
1. Sklonuj repozytorium lub rozpakuj archiwum z projektem.
2. W Eclipse wybierz **File → Import → General → Existing Projects into Workspace** i wskaż folder projektu.
3. Upewnij się, że w projekcie przypisane są **JDK 11**, **Drools Runtime 7.46.0.Final** oraz biblioteka `lib/json-20240303.jar` w **Build Path → Referenced Libraries**.
4. Uruchom klasę `com.sample.Main` (**Run As → Java Application**).

## Autorzy:
-  Karol Napierała 164163
-  Jacek Szambelańczyk 164124