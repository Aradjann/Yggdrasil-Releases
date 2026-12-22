<p align="center">
  <img src="banner.jpg" alt="Yggdrasil Player – Your Music. Your Radio. Your World." width="100%">
</p>

# Yggdrasil-Releases

**Yggdrasil Player** – Ein eigener Musik- und Radio-Player für Android mit YouTube-Suche, automatischen Musik-Mixes und Offline-Bibliothek.

Yggdrasil Player ist ein Android-Musikplayer, der direkt auf dem Gerät arbeitet. Er benötigt keinen eigenen Server und keine zusätzliche Discord-Verbindung.

Die Musik wird über YouTube gefunden. Für die Wiedergabe wird NewPipe Extractor verwendet, während yt-dlp die Suche, Radio-Mixes und das Speichern von Titeln übernimmt.

## Download

Die aktuelle APK findest du hier:
[Yggdrasil Player herunterladen](https://github.com/Aradjann/Yggdrasil-Releases/releases/tag/player-latest)

Die App kann den Download-Link auch selbst teilen: *Reiter Info → App teilen*.

## Funktionen

### Player

- Wiedergabe von YouTube-Musiktiteln
- Anzeige von Titel, Interpret und Cover
- Wiedergabesteuerung mit Pause, Weiter und Zurück
- Fortschrittsanzeige und Titel-Wiederholung
- Automatisches Überspringen fehlerhafter Titel
- Einstellbare Audioqualität
- Der zuletzt gespielte Titel wird beim Start der App angezeigt, getrennt für Radio-Mix und Offline-Modus. Beim Umschalten des Offline-Modus wechselt die Anzeige zwischen dem letzten Mix- und dem letzten Offline-Titel.

### Warteschlange

- Eigener Tab **Warteschlange** neben Player, Bibliothek und Optionen
- Alle Titel der aktuellen Wiedergabeliste auf einen Blick
- Der laufende Titel ist hervorgehoben, bereits gespielte Titel sind abgedunkelt
- Tippen auf einen Titel spielt ihn sofort ab

### Radio und automatische Musik-Mixes

- Automatische YouTube-Mixes passend zu einem Suchbegriff
- Ähnliche Titel werden automatisch hinzugefügt
- Vermeidung doppelter Titel
- Automatisches Vorladen kommender Titel
- Einstellbare maximale Titellänge
- Offline-Radio mit gespeicherten Titeln

### Suche

- Suche nach Titeln und Künstlern
- Direkte Eingabe von YouTube-Links
- Wiedergabe direkt aus den Suchergebnissen
- Einzelne Titel oder ganze Ergebnislisten können direkt gespeichert werden
- YouTube-Links können über die Android-Teilen-Funktion an Yggdrasil Player übergeben werden

### Offline-Bibliothek

- Musik direkt auf dem Gerät speichern
- Unterstützung verschiedener Audioformate, abhängig vom verfügbaren Quellstream
- Speicherung von Coverbildern und Titelinformationen
- Eigener Speicher- und Bibliotheksordner auswählbar (inklusive Unterordner)
- Vier Ansichten, angelehnt an gängige Offline-Player: **Ordner**, **Alben**, **Interpreten** und **Titel**
- Zufällige Wiedergabe aus der gesamten Bibliothek
- Der Bibliotheks-Index wird gespeichert und nicht bei jedem Öffnen neu gelesen. Neu einlesen kannst du in den Optionen unter *Speichern & Bibliothek → Bibliothek neu einlesen*.
- Lange Listen werden in Blöcken geladen und bleiben auch bei vielen Titeln flüssig

### Downloads

- Download-Warteschlange mit Fortschrittsanzeige
- In der Benachrichtigung wird nur der Titel angezeigt, der gerade geladen wird, mit den Knöpfen **Abbrechen** (aktueller Download) und **Alle abbrechen**
- Im Dialog *Download-Warteschlange* können wartende Downloads abgebrochen, fehlgeschlagene erneut gestartet und fertige oder fehlgeschlagene Einträge aus der Liste entfernt werden

### Visualizer

- Animierte Audio-Visualisierung
- Verschiedene Darstellungsstile
- Einstellbare Empfindlichkeit und Farben
- Coverdarstellung mit visuellen Effekten

Die Audioaufnahme-Berechtigung wird ausschließlich für den Visualizer benötigt. Es werden keine Mikrofonaufnahmen erstellt.

### Android Auto und Android TV

- Integration als Medien-App für Android Auto
- Zugriff auf Radio und gespeicherte Musik
- Bedienung über die Fahrzeug-Mediensteuerung
- Unterstützung von Android TV mit eigenem Banner
- Bedienung über Fernbedienung und Fokusnavigation

### Weitere Funktionen

- Automatische Aktualisierung von yt-dlp
- Optionaler Import von YouTube-Cookies
- Diagnoseprotokoll zur Fehlersuche
- Prüfung auf App-Updates (auf Wunsch einmal täglich beim Start) und Installation direkt aus der App
- Rundgang durch die wichtigsten Funktionen
- Einstellungen für Wiedergabe, Qualität, Speicherorte und Visualizer
- Info-Bereich mit Version und Entwickler sowie „App teilen“ (Download-Link) und Update-Suche

## Technischer Aufbau

Yggdrasil Player basiert auf Kotlin und Android.

| Komponente | Aufgabe |
|---|---|
| Kotlin | Programmiersprache |
| AndroidX Media3 | Audiowiedergabe und Mediensitzung |
| NewPipe Extractor | Auflösung direkter YouTube-Audiostreams |
| yt-dlp | Suche, Radio-Mixes und Downloads |
| FFmpeg | Verarbeitung und Konvertierung von Audiodateien |
| Kotlin Coroutines | Hintergrundaufgaben |

### Wiedergabe

Für die normale Wiedergabe werden Audio-Streams mit NewPipe Extractor aufgelöst. Die Wiedergabe erfolgt anschließend über AndroidX Media3.

Falls die Stream-Auflösung fehlschlägt, steht yt-dlp als Rückfalllösung zur Verfügung.

Die aufgelösten Stream-Adressen werden zeitlich begrenzt zwischengespeichert, damit sie bei Bedarf erneut verwendet werden können.

## Voraussetzungen

- Android 8.0 (API 26) oder neuer
- Internetverbindung für Suche und Online-Wiedergabe
- Ausreichend Speicherplatz für Offline-Musik

Die App unterstützt ARM64- und ARMv7-Geräte.

## Installation

1. Die aktuelle APK aus dem [GitHub-Releases-Bereich](https://github.com/Aradjann/Yggdrasil-Releases/releases/tag/player-latest) herunterladen.
2. Die APK auf dem Android-Gerät öffnen.
3. Falls erforderlich, die Installation aus unbekannten Quellen erlauben.
4. Yggdrasil Player starten.

Spätere Updates erkennt die App selbst und bietet sie unter *Einstellungen → System & Diagnose → Nach App-Update suchen* an.

## Entwicklung und Build

Das Projekt verwendet:

- JDK 17
- Gradle 8.9
- Android SDK mit Compile SDK 35

Entwickler: [Aradjann](https://github.com/Aradjann)

## Datenschutz

- Die App benötigt keinen eigenen Yggdrasil-Server.
- Die Wiedergabe und Verarbeitung erfolgen direkt auf dem Android-Gerät.
- Cookies können optional lokal importiert werden.
- Die App benötigt eine Internetverbindung für Online-Funktionen.
- Der Visualizer erstellt keine Mikrofonaufnahmen.

Bei der Nutzung von YouTube werden entsprechende Anfragen an YouTube über die verwendeten Extraktionsbibliotheken gestellt.

## Hinweise

Yggdrasil Player ist ein unabhängiges Projekt und steht in keiner offiziellen Verbindung zu YouTube oder Google.

Die Nutzung und das Speichern von Inhalten müssen den geltenden Urheberrechtsbestimmungen sowie den Nutzungsbedingungen der jeweiligen Plattform entsprechen.

## Drittanbieter und Lizenzen

Dieses Projekt verwendet unter anderem:

- [NewPipe Extractor](https://github.com/TeamNewPipe/NewPipeExtractor)
- [yt-dlp](https://github.com/yt-dlp/yt-dlp)
- [FFmpeg](https://ffmpeg.org/)
- [AndroidX Media3](https://developer.android.com/media/media3)

---

**Yggdrasil Player – Deine Musik. Dein Radio. Deine Bibliothek.**
