# 🧮 ATaschenrechner – Java GUI Taschenrechner

Ein grafischer Taschenrechner mit Java Swing, erstellt als erstes Java-GUI-Projekt.

---

## 📋 Beschreibung

Dieser Taschenrechner wurde mit `javax.swing` gebaut und demonstriert die Grundlagen der ereignisgesteuerten Programmierung in Java.

---

## ⚙️ Funktionen

| Funktion | Beschreibung |
|---|---|
| `+` `-` `*` `/` | Grundrechenarten |
| `=` | Ergebnis anzeigen & Reset |
| `ZURÜCK` | Letztes Zeichen löschen |
| `DEL` | Alles zurücksetzen |
| `Enter` | Zahl übernehmen |
| Division durch 0 | Warnung per Pop-up |
| Ungültige Eingabe | Warnung per Pop-up |

---

## 🧠 Java-Konzepte

| Konzept | Verwendung |
|---|---|
| `javax.swing` | GUI-Erstellung (JFrame, JButton, JTextField) |
| `ActionListener` | Ereignisbehandlung bei Button-Klicks |
| `BorderLayout` / `GridLayout` | Layout-Management |
| `JOptionPane` | Pop-up Warnfenster |
| `Double.parseDouble()` | String zu Zahl konvertieren |
| `NumberFormatException` | Fehlerbehandlung bei falscher Eingabe |
| Lambda `e -> {}` | Kurzschreibweise für ActionListener (Java 8+) |

---

## ▶️ Ausführen

```bash
javac ATaschenrechner.java
java ATaschenrechner
```

---

## 👩‍💻 Über die Entwicklerin

Beata Cegledi – Umschulung zur Fachinformatikerin Anwendungsentwicklung  
Dieses Projekt entstand im Rahmen des Java-GUI-Lernfelds.
