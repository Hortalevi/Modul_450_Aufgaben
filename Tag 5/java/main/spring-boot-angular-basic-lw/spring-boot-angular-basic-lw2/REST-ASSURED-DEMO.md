# REST Assured – M450 Kurzdemonstration

## Tool
REST Assured ist eine Java-Bibliothek für automatisierte HTTP-API-Tests.
Sie prüft Statuscodes, JSON-Inhalte und weitere Antwortmerkmale. JUnit führt die Tests aus.
Dokumentation: https://github.com/rest-assured/rest-assured/wiki/Usage

## Start (Java 17 und Maven erforderlich)
1. Projektordner mit pom.xml in IntelliJ öffnen und Maven-Abhängigkeiten laden.
2. `src/test/java/ch/tbz/m450/testing/tools/StudentApiTest.java` öffnen.
3. Auf den grünen Run-Pfeil neben der Klasse klicken oder im Terminal ausführen:
   `mvn -Dtest=StudentApiTest test`
4. Erwartet: zwei erfolgreiche Tests, keine Fehler. Alle Backend-Tests: `mvn test`.

Der mitgelieferte Maven Wrapper ist unvollständig (.mvn fehlt); deshalb installiertes Maven oder IntelliJ-Maven verwenden. Spring startet automatisch auf einem freien Port. Angular muss nicht laufen. Die Tests verwenden eine separate H2-In-Memory-Datenbank, die vor jedem Test geleert wird.

## Zwei Endpunkte
- GET /students: Anna über das Repository vorbereiten; HTTP 200, JSON, Anzahl, ID, Name und E-Mail prüfen.
- POST /students: Luca als JSON senden; HTTP 200 und Speicherung inklusive generierter ID prüfen. Der bestehende Controller liefert 200, nicht 201.

## Kurzvortrag (ca. 2–3 Minuten)
- REST Assured passt zu Java und Spring Boot; Maven bindet es als Test-Abhängigkeit ein. Die Version wird vom Spring-Boot-Parent verwaltet.
- given(): Anfrage vorbereiten; when(): HTTP-Anfrage senden; then(): Antwort prüfen.
- Beide Tests starten und die Ergebnisse in IntelliJ zeigen.
- Optional: im GET-Test den erwarteten Namen von Anna auf Falsch ändern und erneut starten. Der Test sollte rot werden. Danach die Änderung rückgängig machen und erneut ausführen.
- Fazit: Die Tests prüfen das echte Backend inklusive Datenbank, ohne die Angular-Oberfläche zu benötigen.

Hinweis: Die Tests wurden in der Erstellungsumgebung nicht ausgeführt, da Maven und die lokalen Abhängigkeiten fehlen. Die angegebenen Ergebnisse sind Erwartungen, keine gemessenen Resultate.
