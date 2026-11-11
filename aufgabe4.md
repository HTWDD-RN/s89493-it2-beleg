# Aufgabe 4

## Dokumentation Paketfehlerwahrscheinlichkeit
| Verlustrate | ohne Restartmarker | mit Restartmarker |
| 1% | ... | keine lost image und paar graue balken |
| 5% | ... | alle paar sec lost image aber nicht schlimm |
| 10% | ... | häufiger lost image aber Kontext noch klar erkennbar |
| 25% | ... | oft lost image, unangenehm zum angucken, aber erkennbar |
| 50% | ... | Kontext nur schwer erkennbar |
| >50% | kaum irgendwas erkennbar | Kontext nicht wirklich erkennbar |
<br>
Grenze:
- ohne Restartmarker ~3%
- mit Restartmarker ~35% 

## Herleitung Wahrscheinlichkeit für Verlust von Bild
Parameter: 
- Paketverlustrate P
- Anzahl der Pakete n

1 - P           Wahrscheinlichkeit für 1 Paket geht nicht verloren <br>
(1 - P)^n       Wahrscheinlichkeit für n Pakete gehen nicht verloren <br>
1 - (1 - P)^n   Wahrscheinlichkeit für n Pakete gehen verloren <br>

B = 1 - (1 - P)^n

## Vergleich
