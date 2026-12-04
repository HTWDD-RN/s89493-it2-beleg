# Aufgabe 6 - Analyse der Leistungsfähigkeit des implementierten FEC-Verfahrens

## 6.1 Parameterwahl

**Parameter**

- Paketverlustrate `P` = 10%
- FEC Group Size `k` = 2

**Ergebniss**

- gesendete / verlorene RTP-Pakete: 5063 / 619
- korrigiert / nicht korrigiert: 464 / 155
- Verlustrate vor / nach FEC: 11,0% / 2.8%
  
Von den insgesamt 619 verlorenen Paketen konnten durch FEC 464 Pakete wiederhergestellt werden. Dies entspricht einer Korrekturrate von etwa 75%. Dadurch konnte die tatsächliche Paketverlustrate von ursprünglich 11,0% auf 2,8% reduziert werden

## 6.2 Bestimmung der Verlustraten mittels Simulation

**Beabachtung**

| `P` / `k` | 2 | 6 | 12 | 48 |
|---|---|---|---|---|
| 0.02 | 0.001 | 0.002 | 0.012 | 0.019 |
| 0.05 | 0.005 | 0.018 | 0.036 | 0.050 |
| 0.10 | 0.020 | 0.060 | 0.088 | 0.100 |
| 0.20 | 0.075 | 0.145 | 0.200 | 0.200 |
| 0.40 | 0.265 | 0.390 | 0.400 | 0.400 |

Die Werte für die Ratio nach FEC wurden direkt aus der GUI abgelesen und anschließend mit Gnuplot visualisiert.

Bei `k` = 2 können selbst bei höheren Paketverlustraten noch viele verlorene Pakete korrigiert werden. 
Im Gegensatz dazu ist bei `k` = 48 bereits bei niedrigen Verlustraten kaum eine Verbesserung erkennbar. 
Mit zunehmendem FEC Group Size `k` steigt die Wahrscheinlichkeit, dass innerhalb einer Gruppe mehrere Pakete gleichzeitig verloren gehen und dadurch nicht mehr vollständig rekonstruiert werden können.

## 6.3 Abschätzung der zu erwartenden Verlustraten mittels theoretischer Betrachtung

## 6.4 Abschätzung der Bilddefektwahrscheinlichkeit

