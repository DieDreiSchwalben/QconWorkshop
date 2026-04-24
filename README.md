# Java Container Workshop

Eine kleine Spring Boot App, die wir gemeinsam **containerisieren**.
Am Ende läuft eure App in Docker und ihr habt sie an eine:n Kolleg:in weitergegeben.

---

## 0 · Voraussetzungen


- **Docker Desktop**  ·  https://www.docker.com/products/docker-desktop
- **Java 21**  · 
- **Git** und ein Editor (VS Code oder Intellij reicht)

Check, ob alles läuft:

```bash
docker run hello-world
java -version
```

---

## 1 · Schritt 1 — App lokal starten 

```bash
cd java-container-workshop
./mvnw spring-boot:run (oder mvn spring-boot:run wenn installiert )
```

Browser öffnen → http://localhost:8080
→ Du siehst eine bunte Seite mit „Hallo, Qupie!“.

Stoppen mit `Ctrl+C`.

---

## 2 · Schritt 2 — Personalisieren 

Datei öffnen: `src/main/java/com/example/workshop/HelloController.java`

```java
String name = "QUPIE"; // <-- hier deinen Namen eintragen!
```

→ Trage deinen Namen ein, speichere die Datei.

```bash
./mvnw spring-boot:run
```

Browser aktualisieren → dein Name steht jetzt da.

---

## 3 · Schritt 3 — Funktionierendes Dockerfile

Im Projekt liegt schon ein vorbereitetes [`Dockerfile`](./Dockerfile).
Starte mit diesen 4 Zeilen:

```dockerfile
FROM eclipse-temurin:21-jre
COPY target/workshop-0.0.1-SNAPSHOT.jar /app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

```bash
# 1) JAR bauen
./mvnw package -DskipTests

# 2) Image bauen
docker build -t meinName-container .

# 3) Container starten
docker run -p 8080:8080 meinName-container
```

Browser → http://localhost:8080

Stoppen mit `Ctrl+C`.

---

## 4 · Schritt 4 — Python installieren

Erweitert das Dockerfile um Python:

```dockerfile
FROM eclipse-temurin:21-jre

RUN apt-get update && \
    apt-get install -y --no-install-recommends python3 python3-pip && \
    rm -rf /var/lib/apt/lists/*

COPY target/workshop-0.0.1-SNAPSHOT.jar /app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

```bash
docker build -t meinName-container .
docker run -p 8080:8080 meinName-container
```

---

## 5 · Schritt 5 — Nicht als root laufen

Container laufen standardmäßig als `root` — das ist ein Sicherheitsrisiko.
Legt einen eigenen User an:

```dockerfile
FROM eclipse-temurin:21-jre

RUN apt-get update && \
    apt-get install -y --no-install-recommends python3 python3-pip && \
    rm -rf /var/lib/apt/lists/*

# Eigenen User anlegen
RUN groupadd -r app && useradd -r -g app app

COPY target/workshop-0.0.1-SNAPSHOT.jar /app.jar

USER app

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

```bash
docker build -t meinName-container .
docker run -p 8080:8080 meinName-container
```

Prüfen, als welcher User der Container läuft:

curl 'http://localhost:8080/python?code=import+getpass;print(getpass.getuser())'

→ Ausgabe: `app` — nicht mehr `root`.

Python über den Container-Endpoint testen (Container muss laufen):

```bash
# Python-Version aus dem Container
curl http://localhost:8080/python

# Eigenen Python-Code ausführen
curl 'http://localhost:8080/python?code=print(2*3)'

# Plattform-Info aus dem Container
curl 'http://localhost:8080/python?code=import+platform;print(platform.platform())'
```

---

## 6 · Schritt 6 — Das Image anfassen

```bash
# Welche Images habe ich?
docker images

# Welche Container laufen gerade?
docker ps

# Image als einzelne Datei exportieren
docker save meinName-container -o meinName-container.tar

# Im Finder anschauen
open .
```

→ Diese `.tar`-Datei ist eure App.
Sie enthält Java, das OS und eure Anwendung

---

## 7 · Schritt 7 — Austauschen

Bildet Paare. Tauscht eure `.tar`-Dateien (AirDrop, Slack, etc…).

Dann jeweils:

```bash
# Image der Partner:in laden
docker load -i partner-container.tar

# Auf einem ANDEREN Port starten
docker run -p 8081:8080 meinName-container
```

Browser → http://localhost:8081
→ Ihr seht den Namen eurer/s Partner:in.


---

## 8 · Bonus — Spring Boot Buildpacks


```bash
./mvnw spring-boot:build-image
```

Spring Boot baut automatisch ein optimiertes Image — ganz ohne Dockerfile.

---

## Aufräumen

```bash
# Alle laufenden Container stoppen
docker ps -q | xargs docker stop

# Alle gestoppten Container entfernen
docker container prune -f

# Image entfernen
docker rmi meinName-container
```

---

## Cheat Sheet

Siehe [`CHEATSHEET.md`](./CHEATSHEET.md) — die wichtigsten Befehle auf einer Seite.

---
