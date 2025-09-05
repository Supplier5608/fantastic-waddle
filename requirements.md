# 📝 Anforderungsbeschreibung: Poll-Applikation

---
## ➡️ Funktionale Anforderungen

---
### **Feature-Set: Polls**
* **Poll erstellen:**
    * Als Benutzer soll ich eine neue Umfrage (Poll) erstellen können.
    * Eine Umfrage muss einen Titel und mindestens zwei Antwortoptionen haben.
    * Ich soll entscheiden können, ob die Umfrage anonym ist.
    * Ich soll ein Enddatum oder eine Zeit für die Umfrage festlegen können.
* **An Poll teilnehmen:**
    * Als Benutzer soll ich an einer offenen Umfrage teilnehmen können.
    * Ich darf nur einmal pro Umfrage abstimmen.
    * Ich soll meine Stimmabgabe nicht mehr ändern können.
* **Poll löschen:**
    * Als Ersteller einer Umfrage soll ich meine eigene Umfrage löschen können, solange sie noch nicht geschlossen ist.
* **Poll schließen:**
    * Als Ersteller einer Umfrage soll ich meine eigene Umfrage manuell schließen können.
    * Eine Umfrage soll automatisch geschlossen werden, sobald das festgelegte Enddatum erreicht ist.
* **Poll Ergebnis anzeigen:**
    * Als Benutzer soll ich die Ergebnisse einer Umfrage sehen können, sobald diese geschlossen ist.
    * Die Ergebnisse sollen als prozentuale Verteilung der Stimmen pro Antwortoption dargestellt werden.
    * Bei anonymen Umfragen sollen keine Teilnehmernamen sichtbar sein.

---
### **Feature-Set: Benutzerverwaltung**
* **Benutzerregistrieren:**
    * Als neuer Benutzer soll ich mich mit einem Benutzernamen, einer E-Mail-Adresse und einem Passwort registrieren können.
    * Die E-Mail-Adresse muss gültig und einzigartig sein.
* **Benutzeranmelden:**
    * Als registrierter Benutzer soll ich mich mit meiner E-Mail-Adresse und meinem Passwort anmelden können.
    * Das System soll eine Fehlermeldung anzeigen, wenn die Anmeldedaten falsch sind.

---
### **Feature-Set: Administration**
* **Poll löschen:**
    * Als Administrator soll ich jede Umfrage löschen können, unabhängig von ihrem Status oder Ersteller.
* **Poll schließen:**
    * Als Administrator soll ich jede offene Umfrage schließen können.
* **Benutzer sperren:**
    * Als Administrator soll ich einen Benutzerzugang sperren können, um ihn an der weiteren Nutzung der Applikation zu hindern.

---
## ➡️ Nicht-funktionale Anforderungen

* **Datenbank:** Die Anwendung soll alle relevanten Daten (Benutzer, Umfragen, Abstimmungen) in einer **Datenbank** speichern.
* **Technologie:** Die Applikation soll als **Webanwendung** entwickelt werden.
* **Responsives Design:** Die Benutzeroberfläche muss sich an verschiedene Bildschirmgrößen anpassen. Sie soll sowohl auf **Desktop- als auch auf Mobilgeräten** in modernen Browsern korrekt dargestellt und bedienbar sein.
* **Sicherheit:** Passwörter sollen gehasht in der Datenbank gespeichert werden, um die Sicherheit der Benutzerdaten zu gewährleisten.
* **Sicherheit:** Alle Verbindungen sollen verschlüsselt sein (HTTPS)