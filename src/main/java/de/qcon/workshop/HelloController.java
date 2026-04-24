package de.qcon.workshop;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Hello-Endpoint für den Workshop.
 *
 * SCHRITT 2 — Personalisieren:
 *   Ändere "DEIN_NAME" unten in deinen eigenen Namen,
 *   speichere die Datei und starte die App neu.
 */
@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        String name = "QUPIE"; // <-- hier deinen Namen eintragen!
        return """
                <!DOCTYPE html>
                <html lang="de">
                  <head>
                    <meta charset="utf-8"/>
                    <title>Java Container Workshop</title>
                    <style>
                      body { font-family: -apple-system, system-ui, sans-serif;
                             display: flex; align-items: flex-start; justify-content: center;
                             height: 100vh; margin: 0; padding-top: 18vh;
                             box-sizing: border-box;
                             background: url('/qupe-bg.png') center/cover no-repeat;
                             color: white; }
                      .card { text-align: center; padding: 3rem 4rem;
                              background: rgba(0,0,0,0.45);
                              backdrop-filter: blur(6px);
                              border-radius: 16px; }
                      h1 { font-size: 3rem; margin: 0 0 1rem;
                           text-shadow: 0 2px 12px rgba(0,0,0,0.6); }
                      p  { font-size: 1.2rem; opacity: 0.9; }
                      code { background: rgba(0,0,0,0.4); padding: 0.2rem 0.5rem;
                             border-radius: 4px; }
                    </style>
                  </head>
                  <body>
                    <div class="card">
                      <h1>Hallo, %s! 👋</h1>
                      <p>Diese App läuft gerade aus einem <code>Container</code>.</p>
                    </div>
                  </body>
                </html>
                """.formatted(name);
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    /**
     * Führt Python IM Container aus und gibt dessen Ausgabe zurück.
     */
    @GetMapping(value = "/python", produces = "text/plain; charset=UTF-8")
    public String python(
        @RequestParam(defaultValue = "import sys; print(sys.version)") String code) {
      try {
        Process p = new ProcessBuilder("python3", "-c", code)
            .redirectErrorStream(true)
            .start();
        String output;
        try (BufferedReader r = new BufferedReader(
            new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
          output = r.lines().collect(Collectors.joining("\n"));
        }
        int exit = p.waitFor();
        return "exit=" + exit + "\n" + output + "\n";
      } catch (Exception e) {
        return "FEHLER: " + e.getMessage()
            + "\n(Ist python3 im Container installiert? Dockerfile prüfen.)\n";
      }
    }
}
