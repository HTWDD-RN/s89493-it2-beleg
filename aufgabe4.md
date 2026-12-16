# Aufgabe 4 – Auswertung der Fehlerstatistiken ohne Fehlerkorrektur

## 4.1 Paketfehlerwahrscheinlichkeit und sichtbare Beeinträchtigung

**Beobachtung**

| Paketverlustrate | ohne Restartmarker | mit Restartmarker |
|---|---|---|
| 0.01 | Der Paketverlust ist spürbar, das Video bleibt jedoch gut erkennbar | Gelegentlich treten Balken auf, der Bildinhalt bleibt aber sehr gut erkennbar |
| 0.05 | Deutliche Bildstörungen, teilweise gehen ganze Frames verloren. Die Wiedergabe ist dadurch unangenehm | Viele Balken treten auf, gelegentlich erscheint „Lost Image“. Der Bildinhalt bleibt dennoch gut erkennbar |
| 0.10 | „Lost Image“ tritt häufiger auf. Die Wiedergabe ist durch starke Bildstörungen sehr unangenehm | Häufigeres Auftreten von „Lost Image“ und vielen Balken. Der Bildinhalt bleibt jedoch noch erkennbar |
| 0.25 | „Lost Image“ tritt nahezu durchgehend auf. Zudem sind die Farben stark verfälscht, wodurch das Video kaum noch anschaubar ist | „Lost Image“ tritt sehr häufig auf und es erscheinen viele Balken. Der Bildinhalt bleibt dennoch erkennbar |
| 0.50 | Kaum noch verwertbares Bildmaterial vorhanden. Das Video ist praktisch nicht mehr anschaubar | Etwa die Hälfte des Bildschirms ist mit Balken bedeckt. Der Bildinhalt ist noch schwach erkennbar, die Wiedergabe jedoch kaum noch anschaubar |
| >0.50 | Fast ausschließlich „Lost Image“ wird angezeigt | Fast ausschließlich „Lost Image“ oder überwiegend graue Balken werden angezeigt |

Spürbare Beeinträchtigung:

- ohne Restartmarker: ca. 3 % (ein fehlendes Paket macht das komplette
  JPEG-Bild unbrauchbar.)
- mit Restartmarker: ca. 35 % (ein fehlendes Paket zerstört nur die
  betroffene MCU-Zeile, der Rest des Bildes bleibt dekodierbar.)

## 4.2 Theoretische Bildverlustwahrscheinlichkeit

**Parameter**

- `P` – Paketverlustrate
- `n` – Anzahl der RTP-Pakete pro Bild

**Herleitung** (Gegenwahrscheinlichkeit)

1. `1 - P`            Wahrscheinlichkeit, dass ein Paket ankommt <br>
2. `(1 - P)^n`         Wahrscheinlichkeit, dass alle `n` Pakete ankommen <br>
3. `1 - (1 - P)^n`     Wahrscheinlichkeit, dass mindestens ein Paket fehlt

**Bildverlustwahrscheinlichkeit**
[aufgabe4.md](aufgabe4.md)
`B(P, n) = 1 - (1 - P)^n`

**Werte für `B(P, n)`**

| `P` \ `n` | 1 | 2 | 5 | 10 | 20 |
|---|---|---|---|---|---|
| 0.01 | 0,0100 | 0,0199 | 0,0490 | 0,0956 | 0,1821 |
| 0.02 | 0,0200 | 0,0396 | 0,0961 | 0,1829 | 0,3324 |
| 0.05 | 0,0500 | 0,0975 | 0,2262 | 0,4013 | 0,6415 |
| 0.10 | 0,1000 | 0,1900 | 0,4095 | 0,6513 | 0,8784 |
| 0.20 | 0,2000 | 0,3600 | 0,6723 | 0,8926 | 0,9885 |

## 4.3 Simulation für die Kanal-Paketverlustwahrscheinlichkeiten

**Beabachtung**
 
| `P` | Empfangene RTP-Pakete | Bilder insgesamt | Fragmentierte Bilder | Fehlende Bilder | Verhältnis |
|---|---|---|---|---|---|
| 0.00 | 3713 | 182 | 0 | 0 | 20 Pakete pro Bild |
| 0.02 | 3089 | 139 | 50 | 2 | 52 / 139 ≈ 37% |
| 0.10 | 3128 | 168 | 140 | 18 | 158 / 168 ≈ 94% |

