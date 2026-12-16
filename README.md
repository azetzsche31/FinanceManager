# Finance Manager

**Aktuelle Release-Version: 1.1.1**  
**Projektstatus: In aktiver Entwicklung**  
**Plattform: Windows**

[![Release](https://img.shields.io/github/v/release/azetzsche31/FinanceManager)](https://github.com/azetzsche31/FinanceManager/releases/latest)
![Java](https://img.shields.io/badge/Java-25-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-25-blue)
![Database](https://img.shields.io/badge/Database-SQLite-blue)
![Tests](https://img.shields.io/badge/Tests-65%20passed-brightgreen)

## Projektbeschreibung

Finance Manager ist eine Java-Anwendung zur Verwaltung persönlicher Finanzen mit einer grafischen Benutzeroberfläche auf Basis von JavaFX und einer lokalen SQLite-Datenbank.

Die Anwendung ermöglicht die Verwaltung von Konten, die Erfassung von Einnahmen und Ausgaben sowie die Berechnung von Kontoständen.

Das Projekt dient dazu, moderne Java-Entwicklung, objektorientiertes Design, Test-Driven Development (TDD), Datenbank-Persistenz, Versionsverwaltung und die Bereitstellung einer Windows-Desktopanwendung praktisch zu erlernen.

## Technologien

- Java 25 LTS
- JavaFX 25
- Apache Maven
- JUnit
- SQLite und SQLite JDBC
- jpackage
- WiX Toolset 6
- PowerShell
- Git und GitHub
- IntelliJ IDEA Community

## Aktueller Funktionsumfang

### Finanzverwaltung

- Grafische Benutzeroberfläche mit JavaFX
- Verwaltung von Konten
- Erfassung von Einnahmen und Ausgaben
- Anzeige von Konten und Transaktionen
- Berechnung von Kontoständen
- Persistente Speicherung in SQLite

### Weitere implementierte Funktionen

- CSV-Import und CSV-Export
- Monats- und Jahresauswertungen
- Kategorieauswertungen
- Unit- und Integrationstests

Einige Funktionen der bisherigen Konsolenanwendung sind noch nicht vollständig in die JavaFX-Oberfläche integriert.

### Installation und Bereitstellung

- Installierbare Windows-Anwendung
- Integrierte Java-Laufzeitumgebung
- Desktop-Verknüpfung
- Windows-Startmenü-Eintrag
- Portable Windows-Anwendung
- Automatische Update-Erkennung beim Programmstart
- Dynamische Ermittlung der Programmversion
- Automatisierte Installer-Erstellung
- Veröffentlichung über GitHub Releases
- Aktualisierung bestehender Installationen

## Installation unter Windows

### Voraussetzungen

Für die Installation und Nutzung der bereitgestellten Windows-Version sind weder eine separate Java-Installation noch Maven oder IntelliJ erforderlich.

Der Installer enthält die benötigte Java-Laufzeitumgebung.

### Download

Die aktuelle Version steht unter GitHub Releases zur Verfügung:

[Finance Manager herunterladen](https://github.com/azetzsche31/FinanceManager/releases/latest)

### Installation

1. Den aktuellen Windows-Installer herunterladen.
2. Installationsprogramm ausführen.
3. Installationsanweisungen folgen.
4. Finance Manager über das Startmenü oder die Desktop-Verknüpfung starten.

### Anwendung aktualisieren

Finance Manager prüft beim Programmstart automatisch, ob eine neuere Version auf GitHub verfügbar ist.

Eine bestehende Installation kann durch Ausführen des neueren Installers aktualisiert werden. Eine vorherige Deinstallation ist bei einem regulären Upgrade nicht erforderlich.

Die Finanzdaten werden ausserhalb des Installationsverzeichnisses gespeichert.

Vor jedem Update wird empfohlen, eine Sicherung der Datenbank zu erstellen.

### Portable Version

Alternativ kann eine mit `jpackage` erzeugte portable Anwendung ohne Installer verwendet werden.

Dazu muss der gesamte erzeugte Anwendungsordner kopiert werden.

Anschliessend kann `FinanceManager.exe` direkt gestartet werden.

## Datenspeicherung

Finance Manager verwendet SQLite zur lokalen Speicherung der Finanzdaten.

Die Datenbank befindet sich unter Windows an folgendem Speicherort:

```text
%LOCALAPPDATA%\FinanceManager\finance-manager.db
```

Dieses Verzeichnis liegt ausserhalb des Installationsordners.

Dadurch bleiben die Finanzdaten bei einem regulären Anwendungsupdate grundsätzlich erhalten, sofern die Datenbank nicht gelöscht oder durch eine inkompatible Schemaänderung verändert wird.

### Datensicherung

Für eine manuelle Datensicherung muss Finance Manager zunächst vollständig geschlossen werden.

Anschliessend kann das gesamte Datenverzeichnis an einen sicheren Speicherort kopiert werden.

Beispiel mit PowerShell:

```powershell
$backupDir = Join-Path $env:USERPROFILE "Documents\FinanceManager-Backup-$(Get-Date -Format 'yyyyMMdd-HHmmss')"

New-Item -ItemType Directory -Path $backupDir -Force

Copy-Item "$env:LOCALAPPDATA\FinanceManager\*" `
    -Destination $backupDir `
    -Recurse `
    -Force `
    -ErrorAction Stop
```

### Datenbanktabellen

**Accounts**

- ID
- Name
- Kontotyp
- Eröffnungssaldo
- Währung

**Transactions**

- ID
- Konto
- Datum
- Betrag
- Beschreibung
- Transaktionstyp
- Kategorie

## Anwendung entwickeln

### Voraussetzungen

- JDK 25
- Apache Maven
- Git
- IntelliJ IDEA oder eine andere Java-IDE
- WiX Toolset für die Windows-Installer-Erstellung
- PowerShell für den automatisierten Installer-Build

### Repository klonen

```powershell
git clone https://github.com/azetzsche31/FinanceManager.git
cd FinanceManager
```

### Projekt bauen

```powershell
mvn clean package
```

### Tests ausführen

```powershell
mvn test
```

### JavaFX-Anwendung starten

```powershell
mvn javafx:run
```

### Anwendung direkt über Java starten

Nach einem erfolgreichen Maven-Build:

```powershell
java -cp "target/finance-manager-1.1.1.jar;target/libs/*" ch.andre.financemanager.FinanceManagerLauncher
```

Der Dateiname der JAR-Datei entspricht der aktuellen Projektversion aus der `pom.xml`.

## Automatisierte Installer-Erstellung

Seit Version 1.1.1 steht ein PowerShell-Skript für die automatisierte Erstellung des Windows-Installers zur Verfügung.

Das Skript befindet sich unter:

```text
scripts/build-installer.ps1
```

### Installer erstellen

Das Skript kann aus dem Projektverzeichnis gestartet werden:

```powershell
.\scripts\build-installer.ps1
```

Der Build-Prozess umfasst:

1. Automatisches Auslesen der Projektversion aus der `pom.xml`.
2. Erstellen der Anwendung mit Maven.
3. Ausführen der automatisierten Tests.
4. Vorbereiten der JAR-Datei und ihrer Abhängigkeiten.
5. Erstellen des Windows-Installers mit `jpackage`.
6. Überprüfen des erzeugten Installationspakets.
7. Ausgabe der Installer-Informationen.

Während des Build-Prozesses wird eine Fortschrittsanzeige dargestellt.

### Ausgabeverzeichnis

Die erzeugten Installer werden versionsbezogen abgelegt:

```text
releases/
└── 1.1.1/
    └── FinanceManager-1.1.1.exe
```

Der Ordner `releases` wird über die `.gitignore` von der Git-Versionsverwaltung ausgeschlossen.

Bereits vorhandene Installer werden nicht automatisch überschrieben.

### Upgrade-Kompatibilität

Für die Windows-Installer wird eine feste Upgrade-UUID verwendet.

Dadurch können neuere Versionen eine bestehende Installation aktualisieren, anstatt eine zusätzliche Installation anzulegen.

Die Upgrade-UUID darf bei zukünftigen Releases nicht ohne entsprechenden Migrationsplan geändert werden.

## Versionsverwaltung und Update-Erkennung

Die Projektversion wird zentral in der `pom.xml` definiert.

Während des Maven-Builds wird die Versionsnummer in die Datei `version.properties` übernommen.

Die Klasse `AppVersion` liest die aktuelle Programmversion zur Laufzeit aus.

Der `UpdateService` prüft beim Programmstart die aktuell veröffentlichte Version auf GitHub und vergleicht diese mit der lokal installierten Programmversion.

Eine Update-Benachrichtigung wird nur angezeigt, wenn eine neuere Version verfügbar ist.

Die Update-Erkennung wird durch versionsunabhängige Unit-Tests und einen Integrationstest überprüft.

## Architektur

Das Projekt ist in mehrere Verantwortungsbereiche unterteilt.

### Domain Model

Enthält die Finanzmodelle und zugehörigen Datentypen.

Beispiele:

- `Account`
- `Transaction`
- `AccountType`
- `TransactionType`
- `Category`
- `MonthlyReport`
- `YearlyReport`

### Service Layer

Enthält die Geschäftslogik.

Beispiele:

- `FinanceService`
- `CsvImportService`
- `CsvExportService`

### Persistence Layer

Verwaltet die SQLite-Datenbank.

Beispiele:

- `DatabaseManager`
- `AccountRepository`
- `TransactionRepository`
- `AccountLoader`
- `AppPaths`

### Application Layer

Enthält die Einstiegspunkte und die grafische Benutzeroberfläche.

- `Main` – bisherige Konsolenanwendung
- `FinanceManagerApp` – JavaFX-Anwendung
- `FinanceManagerLauncher` – Startklasse für die paketierte Anwendung
- `AppVersion` – Ermittlung der aktuellen Programmversion

### Update-Komponente

Verwaltet die Prüfung auf neue Programmversionen.

- `UpdateService` – Abfrage und Vergleich der veröffentlichten Version
- `ReleaseProvider` – Bereitstellung der Release-Informationen für die Update-Prüfung

## CSV-Format

Der CSV-Import und -Export verwendet Semikolon als Trennzeichen.

Beispiel:

```csv
date;amount;description;type;category
2026-07-01;5000.00;Lohn;INCOME;SALARY
2026-07-05;2500;Miete;EXPENSE;HOUSING
```

Semikolons und Anführungszeichen innerhalb von CSV-Werten werden entsprechend den CSV-Regeln behandelt.

## Qualität und Tests

Die Entwicklung erfolgt schrittweise nach dem Test-Driven-Development-Prinzip.

Der bisherige Testumfang umfasst unter anderem:

- Finanzberechnungen
- Monats- und Jahresberichte
- Kategorieauswertungen
- CSV-Import und CSV-Export
- CSV-Sonderzeichen und Roundtrip-Tests
- SQLite-Persistenz
- Repository-Tests
- Integrationstests
- Versionsvergleich
- Update-Erkennung

Beim erfolgreichen Release-Build von Version 1.1.1 wurden **65 automatisierte Tests erfolgreich ausgeführt**.

### TDD-Ablauf

1. Test schreiben.
2. Test schlägt fehl.
3. Funktion implementieren.
4. Test erfolgreich ausführen.
5. Code refaktorieren.
6. Nächste Funktion entwickeln.

## Versionshistorie

### Frühe Entwicklungsphasen

#### Version 0.1

- Maven-Projekt eingerichtet
- Git-Repository erstellt
- Projektstruktur aufgebaut

#### Version 0.2

- Domänenmodell erstellt
- `Account` und `Transaction` implementiert
- Enums eingeführt

#### Version 0.3

- `FinanceService` implementiert
- Kontostand, Einnahmen und Ausgaben berechnen
- Erste JUnit-Tests

#### Version 0.4

- CSV-Import mit Validierung
- Fehlerprotokoll
- Refactoring

#### Version 0.5

- CSV-Export
- Roundtrip-Test
- Unterstützung für CSV-Sonderzeichen

#### Konsolenanwendung

- Konsolenmenü
- Transaktionen erfassen
- Kontostand anzeigen
- Monats- und Jahresberichte
- CSV-Import und CSV-Export

#### Weiterentwicklung zur Desktop-Anwendung

- SQLite-Datenbank integriert
- Datenbankschema für Konten und Transaktionen
- Repository-Klassen implementiert
- Persistenter Default-Account
- Persistenter CSV-Import
- Erweiterte Auswertungen
- Persistenz- und Integrationstests
- JavaFX-Oberfläche eingeführt
- Konten und Transaktionen in der Oberfläche verwalten
- Datenbank in das lokale Windows-Benutzerverzeichnis verlegt
- Separate Startklasse für die paketierte Anwendung
- Portable Windows-Anwendung erstellt
- Windows-Installer mit jpackage und WiX erstellt

### Veröffentlichte Versionen

#### Version 1.0.0

- Erste installierbare Windows-Version
- Integrierte Java-Laufzeitumgebung
- Startmenü-Eintrag und Desktop-Verknüpfung
- SQLite-Daten ausserhalb des Installationsverzeichnisses
- Veröffentlichung über GitHub Releases

#### Version 1.1.0

- Automatische Update-Prüfung beim Programmstart
- Abfrage der aktuellen Release-Version über GitHub
- Versionsvergleich
- Update-Benachrichtigung
- Erweiterte Tests für die Update-Erkennung

#### Version 1.1.1 – 16.12.2026

- Fehlerhafte Update-Benachrichtigung bei aktueller Programmversion behoben
- Dynamische Ermittlung der Programmversion korrigiert
- Versionsunabhängige Tests der Update-Erkennung
- Automatisierter Installer-Build mit PowerShell
- Fortschrittsanzeige während der Installer-Erstellung
- Automatische Erstellung einer Desktop-Verknüpfung
- Integration in das Windows-Startmenü
- Erfolgreich getestetes Upgrade von Version 1.1.0 auf 1.1.1
- 65 erfolgreich ausgeführte automatisierte Tests

## Roadmap

### Version 1.2.0 – Wiederkehrende Transaktionen

Geplante Funktionen:

- [ ] Wiederkehrende Einnahmen und Ausgaben
- [ ] Wöchentliche, monatliche, vierteljährliche, halbjährliche und jährliche Wiederholungen
- [ ] Konfigurierbarer Ausführungstag
- [ ] Automatische Verschiebung bei Wochenenden
- [ ] Auswahl zwischen vorherigem und nächstem Werktag
- [ ] Start- und Enddatum für Wiederholungen
- [ ] Verwaltung wiederkehrender Transaktionen
- [ ] Wiederholungen bearbeiten, pausieren und beenden
- [ ] Automatisches Nachholen fälliger Buchungen
- [ ] Vermeidung doppelter Buchungen
- [ ] Datenbankmigration für bestehende Installationen
- [ ] Manuelle Update-Prüfung über die Benutzeroberfläche
- [ ] Informationsdialog «Über Finance Manager»
- [ ] Erweiterung der Unit- und Integrationstests
- [ ] Aktualisierung der Projektdokumentation

### Langfristig geplante Funktionen

- Dashboard
- Diagramme und Finanzvisualisierungen
- Such- und Filterfunktionen
- Budgetplanung
- Sparziele
- Liquiditätsplanung
- Prognose zukünftiger Kontostände
- Übersicht regelmässiger Einnahmen und Fixkosten
- Erweiterte Auswertungen in der JavaFX-Oberfläche
- Weitere Verbesserungen der Kontenverwaltung
- Berücksichtigung von Feiertagen bei wiederkehrenden Transaktionen

## Release-Prozess

Für zukünftige Releases ist folgender Ablauf vorgesehen:

1. Entwicklung der neuen Funktionen abschliessen.
2. Unit- und Integrationstests ausführen.
3. Projektversion in der `pom.xml` aktualisieren.
4. README und Versionshistorie aktualisieren.
5. Windows-Installer automatisiert erstellen.
6. Bestehende Datenbank sichern.
7. Installation und Upgrade testen.
8. Funktionstest durchführen.
9. Änderungen committen und auf GitHub übertragen.
10. GitHub-Release mit Versions-Tag und Release Notes erstellen.
11. Finalen Windows-Installer hochladen.
12. Release veröffentlichen.
13. Update-Erkennung abschliessend überprüfen.

## Autor

Andreas