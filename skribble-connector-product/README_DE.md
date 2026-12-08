# Skribble-Connector

[Skribble](https://www.skribble.com/de-de/) ist eine moderne Plattform für digitale Signaturen, die rechtsverbindliche elektronische Signaturen gemäß europäischen Gesetzen bietet. Mit dem Skribble-Connector hast du Zugriff auf Skribble-Funktionen wie:

- Erstellen von Signaturen auf sichere und rechtskonforme Weise
- Überwachen von Signaturprozessen

Lade den Connector einfach in deinen Axon Ivy Designer herunter und starte den Demo-Prozess!

## Demo

In der Demo können neue Signaturanfragen erstellt und überwacht werden. Wird eine Signaturanfrage erstellt, wird die Signaturprüfung über die Skribble-Plattform abgewickelt. Jeder Teilnehmer hat vollen Zugriff auf seine eigenen Dokumente und kann diese unterschreiben oder ablehnen.

Die Demo enthält zwei Prozesse: Der erste ist ein einfacher Dialog zum Erstellen einer neuen Signaturanfrage, der zweite zeigt alle Signaturanfragen mit ihrem jeweiligen Status an.

Erstelle eine neue Signaturanfrage, lade das zu signierende Dokument hoch und füge den Unterzeichner hinzu.
![image](images/request1.png)

Lädt alle deine Dokumente von der Skribble-Plattform. Wurde eine Anfrage erfolgreich erstellt, wird sie hier angezeigt.
![image](images/overview1.png)

Dokumentansicht auf der Skribble-Plattform aus Sicht des Unterzeichners
![image](images/skribble_doc_view1.png)

Aktualisiere die Übersichtsseite, dann siehst du, dass sich der Status des Unterzeichners und der Gesamtstatus geändert haben.
![image](images/overview2.png)

Es gibt zwei einfache Möglichkeiten, eine Unterschrift vom Unterzeichner zu erhalten:

- Setze den Parameter `notify` des Unterzeichners auf `true`. Er erhält dann kurz nach der Anfrage direkt eine E-Mail von der Skribble-Plattform.
- Oder setze `notify` auf `false` und sende ihm die URL selbst über eine eigene, individuell gestaltete E-Mail.

Für die Signaturprüfung gibt es drei Optionen: SES, AES und QES.

## Einrichtung

Damit Signaturvorgänge zwischen der **Axon Ivy Engine** und der **Skribble-Plattform** ausgeführt werden können, müssen beide Dienste miteinander verbunden werden. Gehe dazu wie folgt vor:

1. Erstelle ein **Konto** unter: **[hier](https://my.skribble.com/business/signup/?lang=de)**

2. Erstelle einen **Demo-API-Schlüssel**. Weitere Informationen findest du in der Administrationsdokumentation: **[hier](https://docs.skribble.com/business-admin/api/apicreate#create-api-keys)**

3. Öffne `Configuration/variables.yaml` in deinem Designer und trage den Benutzernamen und den API-Schlüssel ein, die du auf der Skribble-Plattform erhalten hast:

   ```
	# == Variables ==
	Variables:
	  #set all parameters for Skribble-connector
	  skribbleConnector:
	    #username
	    username: 'api_demo_xxxxx'   #<-- hier Benutzernamen eintragen
	    #apikey
	    #[password]
	    authKey: ${decrypt:\u00AF\u00A8...}   #<-- hier API-Schlüssel eintragen und verschlüsseln

   ```

4. Speichere die Änderungen und starte einen Demo-Prozess.
