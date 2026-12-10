### Mockito.mock()

Mockito ist ein Java-Framework, mit dem Abhängigkeiten in Unit-Tests simuliert werden können.

Mit `Mockito.mock(Klasse.class)` wird ein künstliches Objekt einer Klasse erstellt. Dieses Objekt führt standardmässig keine echten Methodenimplementierungen aus.

Mit `Mockito.when(mock.methode()).thenReturn(wert)` kann festgelegt werden, welchen Wert eine Methode zurückgeben soll.

Dadurch können einzelne Methoden unabhängig von anderen Klassen, Datenbanken oder externen Systemen getestet werden. Die Tests werden dadurch kontrollierbarer und einfacher wiederholbar.

In unserem Beispiel wird der PreisService simuliert, damit wir die Berechnung des Gesamtpreises mit selbst definierten Produktpreisen testen können.