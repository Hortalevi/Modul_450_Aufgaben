Auftrag 3 – Lasttest mit JMeter
===============================

Ausgangslage und Durchführung
-----------------------------

Für diesen Auftrag habe ich Apache JMeter verwendet. Ich wollte testen, wie viel Last das Spring-Boot-Backend aushält. Dafür habe ich den GET-Endpunkt `/students` getestet. Zuerst habe ich 10 Benutzer, danach 100 Benutzer und am Schluss 500 Benutzer simuliert. Jeder Benutzer hat 10 Anfragen gesendet.

Ergebnisse
----------

| Benutzer | Anfragen (gesamt) | Durchschnittliche Antwortzeit | Fehlerrate |
| --- | --- | --- | --- |
| 10 | 100 | 26 ms | 100 % |
| 100 | 1100 | 5 ms | 100 % |
| 500 | 6100 | 8 ms | 100 % |

Auswertung
----------

Bei allen drei Tests lag die Fehlerrate bei 100 %. Das bedeutet, dass keine Anfrage den Test bestanden hat. Die maximale Antwortzeit lag am Schluss bei 351 ms. Da bereits beim ersten Test alle Anfragen fehlgeschlagen sind, könnte ein Fehler in der Konfiguration oder beim Backend vorliegen. Deshalb kann ich noch nicht sagen, wie viel Last das Backend tatsächlich aushält.