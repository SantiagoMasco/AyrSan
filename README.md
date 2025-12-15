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

## Importación de Archivos Diarios

### Preparar Archivos Demo

Primero, crea la carpeta SVAPP y archivos de ejemplo:

**Windows:**
```bash
mkdir %USERPROFILE%\SVAPP
```

**Linux/macOS:**
```bash
mkdir -p ~/SVAPP
```

**Crear archivo de ventas (VE170825):**
```bash
# Windows
echo ticket_id,lugar,medio_pago,importe,fecha_hora > %USERPROFILE%\SVAPP\VE170825
echo T001,0,CONTADO,1500.50,2024-08-17 10:30:00 >> %USERPROFILE%\SVAPP\VE170825
echo T002,1,CTACTE,2500.75,2024-08-17 11:15:00 >> %USERPROFILE%\SVAPP\VE170825
echo T003,0,CONTADO,800.25,2024-08-17 12:00:00 >> %USERPROFILE%\SVAPP\VE170825

# Linux/macOS
echo "ticket_id,lugar,medio_pago,importe,fecha_hora" > ~/SVAPP/VE170825
echo "T001,0,CONTADO,1500.50,2024-08-17 10:30:00" >> ~/SVAPP/VE170825
echo "T002,1,CTACTE,2500.75,2024-08-17 11:15:00" >> ~/SVAPP/VE170825
echo "T003,0,CONTADO,800.25,2024-08-17 12:00:00" >> ~/SVAPP/VE170825
```

**Crear archivo de tanques (TA170825):**
```bash
# Windows
echo tanque_id,combustible,lugar,litros,stock_litros,fecha_hora > %USERPROFILE%\SVAPP\TA170825
echo T1,NAFTA,1,5000.0,15000.0,2024-08-17 10:00:00 >> %USERPROFILE%\SVAPP\TA170825
echo T2,GASOIL,1,3000.0,12000.0,2024-08-17 10:00:00 >> %USERPROFILE%\SVAPP\TA170825

# Linux/macOS
echo "tanque_id,combustible,lugar,litros,stock_litros,fecha_hora" > ~/SVAPP/TA170825
echo "T1,NAFTA,1,5000.0,15000.0,2024-08-17 10:00:00" >> ~/SVAPP/TA170825
echo "T2,GASOIL,1,3000.0,12000.0,2024-08-17 10:00:00" >> ~/SVAPP/TA170825
```

### Importar Ventas (VE)

Importa un archivo de ventas diario desde SVAPP.

```bash
curl -X POST "http://localhost:8080/api/import/ve?date=170825"
```

Respuesta:
```json
{
  "imported": 3,
  "date": "170825",
  "file": "C:\\Users\\usuario\\SVAPP\\VE170825"
}
```

### Importar Tanques (TA)

Importa un archivo de tanques diario desde SVAPP.

```bash
curl -X POST "http://localhost:8080/api/import/ta?date=170825"
```

Respuesta:
```json
{
  "imported": 2,
  "date": "170825",
  "file": "C:\\Users\\usuario\\SVAPP\\TA170825"
}
```

**Nota:** Si el archivo no existe, se devuelve 404 con `{"error":"file not found"}`.

### Consultar Ventas

Obtiene las ventas de un día y lugar específico, con totales por medio de pago.

```bash
curl "http://localhost:8080/api/ventas?date=170825&lugar=0"
```

Respuesta:
```json
{
  "date": "170825",
  "lugar": 0,
  "items": [
    {
      "id": 1,
      "dateKey": "170825",
      "ticketId": "T001",
      "lugar": 0,
      "medioPago": "CONTADO",
      "importe": 1500.5,
      "fechaHora": "2024-08-17 10:30:00"
    },
    {
      "id": 3,
      "dateKey": "170825",
      "ticketId": "T003",
      "lugar": 0,
      "medioPago": "CONTADO",
      "importe": 800.25,
      "fechaHora": "2024-08-17 12:00:00"
    }
  ],
  "totals": {
    "contado": 2300.75,
    "ctacte": 0.0
  }
}
```

**Parámetros:**
- `date` (obligatorio): Fecha en formato ddmmaa (ej: 170825)
- `lugar` (obligatorio): Lugar (0=Shop, 1=Playa, 2=GNC)

### Consultar Tanques

Obtiene el estado de los tanques de un día y lugar específico.

```bash
curl "http://localhost:8080/api/tanques?date=170825&lugar=1"
```

Respuesta:
```json
{
  "date": "170825",
  "lugar": 1,
  "items": [
    {
      "id": 1,
      "dateKey": "170825",
      "tanqueId": "T1",
      "combustible": "NAFTA",
      "lugar": 1,
      "litros": 5000.0,
      "stockLitros": 15000.0,
      "fechaHora": "2024-08-17 10:00:00"
    },
    {
      "id": 2,
      "dateKey": "170825",
      "tanqueId": "T2",
      "combustible": "GASOIL",
      "lugar": 1,
      "litros": 3000.0,
      "stockLitros": 12000.0,
      "fechaHora": "2024-08-17 10:00:00"
    }
  ]
}
```

**Parámetros:**
- `date` (obligatorio): Fecha en formato ddmmaa (ej: 170825)
- `lugar` (obligatorio): Lugar (generalmente 1 para tanques)

## Ubicación de Archivos

### Base de Datos

La base de datos SQLite (`app.db`) se crea automáticamente en:

- **Windows**: `${user.home}/AppData/Local/LocalApp/app.db`
- **Linux/macOS**: `${user.home}/.localapp/app.db`

El directorio se crea automáticamente si no existe.

### Archivos SVAPP

Los archivos de ventas y tanques se leen desde:

- **Windows**: `${user.home}/SVAPP/`
- **Linux/macOS**: `${user.home}/SVAPP/`

El directorio se crea automáticamente si no existe.

**Formato de archivos:**
- Ventas: `VE170825` (VE + ddmmaa)
- Tanques: `TA170825` (TA + ddmmaa)

**Formato CSV esperado:**

**VE (Ventas):**
```csv
ticket_id,lugar,medio_pago,importe,fecha_hora
T001,0,CONTADO,1500.50,2024-08-17 10:30:00
T002,1,CTACTE,2500.75,2024-08-17 11:15:00
```

**TA (Tanques):**
```csv
tanque_id,combustible,lugar,litros,stock_litros,fecha_hora
T1,NAFTA,1,5000.0,15000.0,2024-08-17 10:00:00
T2,GASOIL,1,3000.0,12000.0,2024-08-17 10:00:00
```

## Arquitectura

El proyecto sigue un patrón de capas:

- **Router**: Mapea HTTP, parsea input, valida mínimamente, llama a Endpoint
- **Endpoint**: Orquesta request/response, llama UseCases, arma DTO/Response
- **UseCase**: Lógica de negocio, NO sabe de HTTP ni de JDBC
- **Repository**: Interfaz; implementación concreta en `impl/` usando JDBC/SQLite

## Características de Importación

- **Idempotencia**: Importar el mismo archivo múltiples veces no duplica datos (usa `INSERT OR IGNORE` con constraints UNIQUE)
- **Validación**: Valida formato de fecha (ddmmaa) y parámetros requeridos
- **Manejo de errores**: Devuelve 404 si el archivo no existe, 400 si los parámetros son inválidos

