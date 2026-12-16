# Aufgabe 7 - Generierung von Restart-Markern

## Dokumentation

**Befehle** 
Hinzufügen von Restartmarker nach jeder MCU Zeile
`jpegtran -restart 1 -copy all -outfile htw-0080-restart.jpg htw-0080.jpg`

öfnnen in ghex und Daten geändertn mit
`ghex htw-0080.jpg`
`ghex htw-0080-restart.jpg`

**Beabachtung**

| ohne Restartmarker | mit Restartmarker |
|---|---|
| ![ohne Restartmarker](videos/htw-0080.jpeg) | ![mit Restartmarker](videos/htw-0080-restart.jpeg) |

| `P` | ohne Restartmarker | mit Restartmarker |
|---|---|---|
| 0.10 | Störungen erstrecken sich öfter über größere Bildbereiche. Decoder kann die Synchronisation verlieren. Große Bildbereiche werden unbrauchbar.| Störungen sind öfter lokal begrenzt. Decoder kann am nächsten Marker neu synchronisieren. Weitere Bildbereiche bleiben eher erhalten. |

# Aufgabe 8 - Fehlerkaschierung 

## Dokumentation

ab ~20% Paketverlustrate wird es unangenehm