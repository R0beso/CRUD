# CRUD

Aplicación web full-stack con Angular 21 + Spring Boot 4.1 + PostgreSQL.

## Stack

| Capa       | Tecnología                                         |
| ---------- | -------------------------------------------------- |
| Frontend   | Angular 21, TypeScript, Tailwind CSS, Vitest       |
| Backend    | Spring Boot 4.1.0, Java 21, Gradle, Hibernate      |
| Base datos | PostgreSQL 16                                      |
| Contenedor | Docker, Docker Compose                             |

## Estructura

```
CRUD/
├── backend/             # Spring Boot (Gradle)
│   ├── src/
│   ├── build.gradle
│   ├── Dockerfile
│   └── settings.gradle
├── frontend/            # Angular 21
│   ├── src/
│   ├── angular.json
│   ├── package.json
│   ├── Dockerfile
│   └── nginx.conf
├── docker-compose.yml
└── .dockerignore
```

## Requisitos

- [Docker](https://docs.docker.com/desktop/setup/install/windows-install/) y Docker Compose (incluido en Docker Desktop)

## Ejecutar con Docker

```bash
# Construir y levantar los 3 servicios
docker compose up --build

# En segundo plano
docker compose up --build -d

# Ver logs
docker compose logs -f

# Detener
docker compose down
```

Una vez iniciado:

- **Frontend:** http://localhost
- **Backend:** http://localhost:8080
- **Base de datos:** localhost:5432 (usuario `postgres`, contraseña `root`, db `crud_db`)

Los datos de PostgreSQL persisten en un volumen Docker (`crud_pgdata`).

## API

Base URL: `http://localhost:8080/api/v1/usuarios`

| Método | Ruta                  | Descripción                       |
| ------ | --------------------- | --------------------------------- |
| GET    | `/api/v1/usuarios`    | Listar todos los usuarios activos |
| GET    | `/api/v1/usuarios/{id}` | Buscar usuario por ID           |
| POST   | `/api/v1/usuarios`    | Crear usuario                     |
| PUT    | `/api/v1/usuarios/{id}` | Actualizar usuario              |
| PUT    | `/api/v1/usuarios/{id}/estado` | Cambiar estado (ACTIVO/ELIMINADO) |

### POST / PUT body

```json
{
  "nombre": "Juan Pérez",
  "email": "juan@email.com",
  "password": "secreta123",
  "telefono": "555-1234"
}
```

### PUT /{id}/estado body

```json
{
  "estado": "ACTIVO"
}
```

## Desarrollo local (sin Docker)

### Backend

Necesitas Java 21 y PostgreSQL corriendo en local.

```bash
cd backend
./gradlew bootRun
```

### Frontend

```bash
cd frontend
npm install
ng serve
```

El proxy de Angular redirige `/api` a `http://localhost:8080` (configurado en `proxy.conf.json`).

## Tests

```bash
# Backend
cd backend && ./gradlew test

# Frontend
cd frontend && ng test
```
