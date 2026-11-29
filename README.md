# registro-backend

Backend REST en Spring Boot 4.2.0 / Java 21 para el registro de usuarios con PostgreSQL (Supabase).

## Requisitos

- Java 21
- Maven (o usar el wrapper incluido `mvnw`)
- PostgreSQL accesible (ver configuración)

## Configuración

Copia el archivo de ejemplo y completa tus credenciales:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edita `application.properties` con la URL, usuario y contraseña de tu base de datos.

## Ejecutar localmente

```bash
./mvnw spring-boot:run
```

En Windows:

```cmd
mvnw.cmd spring-boot:run
```

El servidor queda disponible en `http://localhost:8080`.

---

## Endpoints

### POST /api/auth/register

Registra un nuevo usuario.

**Body JSON:**

```json
{
  "nombre": "Carlos Perez",
  "email": "carlos@correo.com",
  "password": "MiPassword123"
}
```

**Respuesta exitosa (201):**

```json
{
  "id": 1,
  "nombre": "Carlos Perez",
  "email": "carlos@correo.com",
  "mensaje": "Usuario registrado"
}
```

---

## Probar con cURL

**CMD (Windows):**

```cmd
curl -i -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{\"nombre\":\"Carlos Perez\",\"email\":\"carlos@correo.com\",\"password\":\"MiPassword123\"}"
```

**Linux / Mac / Git Bash:**

```bash
curl -i -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Carlos Perez","email":"carlos@correo.com","password":"MiPassword123"}'
```

---

## Probar con Postman

1. Abre Postman y crea una nueva request.
2. Método: `POST`
3. URL: `http://localhost:8080/api/auth/register`
4. Pestaña **Body** → selecciona **raw** → tipo **JSON**
5. Pega el siguiente body:

```json
{
  "nombre": "Carlos Perez",
  "email": "carlos@correo.com",
  "password": "MiPassword123"
}
```

6. Haz clic en **Send**.
7. Deberías recibir un `201 Created` con los datos del usuario registrado.
