# Local App

Aplicación de escritorio Java que expone una API local. Utiliza SQLite embebido para persistencia local.

## Stack Tecnológico

- **Java**: 21 LTS
- **Build**: Gradle
- **Servidor HTTP**: Javalin
- **DI**: Guice
- **JSON**: Jackson
- **DB**: SQLite (org.xerial:sqlite-jdbc)
- **Boilerplate**: Lombok
- **Logging**: slf4j-api + logback-classic

## Cómo Ejecutar

```bash
./gradlew run
```

El servidor se iniciará en `http://localhost:8080`

## Endpoints

### Ping

Verifica que el servidor esté funcionando.

```bash
curl http://localhost:8080/api/ping
```

Respuesta:
```
pong
```

### Crear Item

Crea un nuevo item en la base de datos.

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"name": "Mi primer item"}'
```

Respuesta:
```json
{
  "id": 1,
  "name": "Mi primer item",
  "createdAt": "2024-01-15T10:30:00.123Z"
}
```

### Listar Items

Obtiene todos los items guardados.

```bash
curl http://localhost:8080/api/items
```

Respuesta:
```json
[
  {
    "id": 1,
    "name": "Mi primer item",
    "createdAt": "2024-01-15T10:30:00.123Z"
  },
  {
    "id": 2,
    "name": "Segundo item",
    "createdAt": "2024-01-15T10:35:00.456Z"
  }
]
```

## Ubicación de la Base de Datos

La base de datos SQLite (`app.db`) se crea automáticamente en:

- **Windows**: `${user.home}/AppData/Local/LocalApp/app.db`
- **Linux/macOS**: `${user.home}/.localapp/app.db`

El directorio se crea automáticamente si no existe.

## Arquitectura

El proyecto sigue un patrón de capas:

- **Router**: Mapea HTTP, parsea input, valida mínimamente, llama a Endpoint
- **Endpoint**: Orquesta request/response, llama UseCases, arma DTO/Response
- **UseCase**: Lógica de negocio, NO sabe de HTTP ni de JDBC
- **Repository**: Interfaz; implementación concreta en `impl/` usando JDBC/SQLite

