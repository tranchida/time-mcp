# time-mcp

Un serveur MCP (Model Context Protocol) basé sur Quarkus qui expose des outils de gestion du temps pour les capitales mondiales.

## Prérequis

- Java 21+
- Maven 3.9+ (ou utiliser le wrapper `./mvnw` inclus)

## Outils MCP exposés

### `getCurrentTime(city: string)`

Retourne l'heure locale actuelle dans une capitale donnée.

**Exemples de villes supportées :** Paris, Tokyo, New York, London, Dubai, Berlin, Sydney, Moscow, Beijing, São Paulo…

```
getCurrentTime("Paris")
→ "Il est actuellement 14:32:05 (lundi 01 mars 2026, CET) à Paris."
```

### `getTimeDifference(city1: string, city2: string)`

Calcule le décalage horaire entre deux capitales et retourne une phrase explicative.

```
getTimeDifference("Paris", "Tokyo")
→ "Il y a 8 heures de décalage entre Paris et Tokyo (Tokyo est en avance sur Paris)."
```

## Lancer le serveur en mode développement

```bash
./mvnw quarkus:dev
```

Le serveur démarre sur `http://localhost:8080`.

Le endpoint MCP SSE est disponible sur : `http://localhost:8080/mcp/sse`

## Compiler le projet

```bash
./mvnw compile
```

## Construire le JAR exécutable

```bash
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

## Transport MCP

Ce serveur utilise le transport **HTTP/SSE** (`quarkus-mcp-server-http`), compatible avec les clients MCP modernes (Claude Desktop, Continue, etc.).

Pour configurer Claude Desktop, ajoutez dans `claude_desktop_config.json` :

```json
{
  "mcpServers": {
    "time-mcp": {
      "url": "http://localhost:8080/mcp/sse"
    }
  }
}
```

## Structure du projet

```
time-mcp/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/ai/openclaw/mcp/time/
        │   └── TimeResource.java        # Outils MCP
        └── resources/
            └── application.properties  # Configuration Quarkus
```
