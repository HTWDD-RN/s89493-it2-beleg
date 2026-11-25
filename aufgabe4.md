# Aufgabe 4 – Auswertung der Fehlerstatistiken ohne Fehlerkorrektur

## 4.1 Paketfehlerwahrscheinlichkeit und sichtbare Beeinträchtigung

**Beobachtung:**

| Verlustrate | ohne Restartmarker | mit Restartmarker |
|---|---|---|
| 1 % | … | keine lost images, einzelne graue Balken |
| 5 % | … | alle paar Sekunden lost image, aber nicht schlimm |
| 10 % | … | häufiger lost image, Kontext noch klar erkennbar |
| 25 % | … | oft lost image, unangenehm anzusehen, aber erkennbar |
| 50 % | kaum etwas erkennbar | Kontext nur schwer erkennbar |
| > 50 % | kaum etwas erkennbar | Kontext nicht mehr wirklich erkennbar |

Spürbare Beeinträchtigung:

- ohne Restartmarker: ca. 3 % (ein fehlendes Paket macht das komplette
  JPEG-Bild unbrauchbar.)
- mit Restartmarker: ca. 35 % (ein fehlendes Paket zerstört nur die
  betroffene MCU-Zeile, der Rest des Bildes bleibt dekodierbar.)

## 4.2 Theoretische Bildverlustwahrscheinlichkeit

**Parameter**

- `P` – Kanal-Paketverlustwahrscheinlichkeit
- `n` – Anzahl der RTP-Pakete pro Bild

**Herleitung** (Gegenwahrscheinlichkeit)

`1 - P`            Wahrscheinlichkeit, dass ein Paket ankommt <br>
`(1 - P)^n`         Wahrscheinlichkeit, dass alle `n` Pakete ankommen <br>
`1 - (1 - P)^n`     Wahrscheinlichkeit, dass mindestens ein Paket fehlt

**Bildverlustwahrscheinlichkeit**

`B(P, n) = 1 - (1 - P)^n`

**Werte für `B(P, n)`**

| P \ n | 1 | 2 | 5 | 10 | 20 |
|---|---|---|---|---|---|
| 1 % | 0,0100 | 0,0199 | 0,0490 | 0,0956 | 0,1821 |
| 2 % | 0,0200 | 0,0396 | 0,0961 | 0,1829 | 0,3324 |
| 5 % | 0,0500 | 0,0975 | 0,2262 | 0,4013 | 0,6415 |
| 10 % | 0,1000 | 0,1900 | 0,4095 | 0,6513 | 0,8784 |
| 20 % | 0,2000 | 0,3600 | 0,6723 | 0,8926 | 0,9885 |

## 4.3 Simulation für die Kanal-Paketverlustwahrscheinlichkeiten

**Berechnung:**

0% Paketverlustwahrscheinlichkeiten:
- 3713 RTPs, Bilder(Nr. 182) --> 3713 / 182 = ~20 Pakete pro Bild
2% Paketverlustwahrscheinlichkeiten: 
- 3089 RTPs, Bilder(Nr. 139 / 50 frag. / 2 fehl.) --> 52 / 139 = ~37%
10% Paketverlustwahrscheinlichkeiten:
- 3128 RTPs, Bilder(Nr. 168 / 140 frag. / 18 fehl.) --> 158 / 168 = ~94%

