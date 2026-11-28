CratesTP – Paper 26.3

Funktionen:
- /setcrates: Speichert deine aktuelle Position als Crates-Ziel (nur OPs / cratestp.set).
- /tptocrates: Teleportiert jeden Spieler zum gespeicherten Crates-Ziel.
- Die Position wird in plugins/CratesTP/config.yml gespeichert und bleibt nach Neustarts erhalten.

Installation:
1. Baue das Projekt mit Java 25 und Maven: mvn package
2. Die Datei target/CratesTP.jar in den Ordner plugins/ deines Paper-Servers legen.
3. Server neu starten.
4. Als Admin an die Crates gehen und /setcrates ausführen.
5. Spieler können danach /tptocrates verwenden.

Hinweis:
Paper 26.3 benötigt Java 25. Das Projekt verwendet die Paper-API 26.3.
