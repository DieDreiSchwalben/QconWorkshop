# 🐳 Docker Cheat Sheet — Java Workshop

## Maven (App)

| Befehl | Was es tut |
|---|---|
| `./mvnw spring-boot:run` | App lokal starten (ohne Container) |
| `./mvnw package -DskipTests` | JAR bauen (landet in `target/`) |
| `./mvnw spring-boot:build-image` | Image bauen — ohne Dockerfile |

## Docker — die wichtigsten 8 Kommandos

| Befehl | Was es tut |
|---|---|
| `docker build -t NAME .` | Image bauen aus aktuellem Verzeichnis |
| `docker run -p 8080:8080 NAME` | Container starten, Port mappen |
| `docker run -d -p 8080:8080 NAME` | Im Hintergrund starten (`-d` = detached) |
| `docker ps` | Laufende Container anzeigen |
| `docker ps -a` | Alle (auch gestoppte) Container |
| `docker images` | Lokale Images anzeigen |
| `docker logs CONTAINER_ID` | Logs eines Containers anzeigen |
| `docker stop CONTAINER_ID` | Container stoppen |

## Image weitergeben

```bash
docker save meinName-container -o meinName-container.tar    # Export
docker load -i partner-container.tar                # Import
```

## Aufräumen

```bash
docker container prune -f          # Gestoppte Container weg
docker image prune -f              # Ungenutzte Images weg
docker system prune -af            # ALLES ungenutzte (Vorsicht!)
```

## Dockerfile-Bausteine

| Anweisung | Bedeutung |
|---|---|
| `FROM image` | Basis-Image (z. B. `eclipse-temurin:21-jre`) |
| `WORKDIR /app` | Arbeitsverzeichnis im Container |
| `COPY src dst` | Datei vom Host ins Image kopieren |
| `RUN cmd` | Befehl beim Build ausführen |
| `EXPOSE 8080` | Port dokumentieren |
| `ENV KEY=VAL` | Environment-Variable setzen |
| `USER app` | Nicht als root laufen |
| `ENTRYPOINT [...]` | Was beim Start läuft |

