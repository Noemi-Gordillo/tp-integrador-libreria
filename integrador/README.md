# 📚 API Biblioteca — Sistema de Gestión de Librería


Alumna: **Gordillo Noemi Cristina** 

Enunciado elegido: Biblioteca

---

##  Cómo correr el proyecto

### Requisitos

- Java 21 instalado
- Maven **"no es necesario"** — el proyecto incluye el wrapper `mvnw.cmd`

### Levantar el backend

```powershell
# Desde la carpeta del proyecto
.\mvnw.cmd spring-boot:run```

Al ejecutar este comando se levanta el servidor y queda habilitada toda la API.
La base de datos H2 funciona en memoria, por lo que al reiniciar el backend se eliminan los registros cargados. Para probar los préstamos primero deben existir un socio y un libro en la base.

El servidor queda en disponible en **`http://localhost:8080`**.

### Consola H2 (Base de datos en memoria)
Con el backend corriendo, ingresá en el navegador:
**http://localhost:8080/h2‑console**
JDBC URL: `jdbc:h2:mem:libreria`

> Para detenerlo: `Ctrl + C` en la terminal donde está corriendo.

### Consola H2 (base de datos en memoria)

Con el backend corriendo, abrí en el navegador:

```
http://localhost:8080/h2-console
```

| Campo    | Valor                  |
|----------|------------------------|
| JDBC URL | `jdbc:h2:mem:libreria` |
| User     | `sa`                   |
| Password | (vacío)                |

Al completar estos campos y presionar Conectar, se pueden ver las tablas de la librería y ejecutar consultas SQL para revisar los registros guardados en la base de datos en memoria.

---

##  Rutas de la API

Base URL: `http://localhost:8080`

### Libros

| Método | Ruta                       | Descripción                      |
|--------|----------------------------|----------------------------------|
| GET    | `/api/libros`              | Listar todos los libros          |
| GET    | `/api/libros?disponible=true`| Listar solo libros disponibles |
| GET    | `/api/libros/{id}`         | Buscar libro por ID              |
| POST   | `/api/libros`              | Crear un libro                   |
| PUT    | `/api/libros/{id}`         | Modificar un libro               |
| DELETE | `/api/libros/{id}`         | Borrar un libro                  |

### Socios

| Método | Ruta                        | Descripción               |
|--------|-----------------------------|---------------------------|
| GET    | `/api/socios`               | Listar todos los socios   |
| GET    | `/api/socios/{id}`          | Buscar socio por ID       |
| GET    | `/api/socios/{id}/prestamos`| Préstamos de un socio     |
| POST   | `/api/socios`               | Crear un socio            |
| PUT    | `/api/socios/{id}`          | Modificar un socio        |
| DELETE | `/api/socios/{id}`          | Borrar un socio           |

### Préstamos

| Método | Ruta                             | Descripción                                     |
|--------|----------------------------------|------------------------------------------------ |
| GET    | `/api/prestamos`                 | Listar todos los préstamos                      |
| GET    | `/api/prestamos/{id}`            | Buscar préstamo por ID                          |
| POST   | `/api/prestamos`                 | Crear un préstamo                               |  
| PATCH  | `/api/prestamos/{id}/estado`     | Cambiar estado de un préstamo {"estado: "..."} |

---

##  Ejemplos de uso con curl

```bash
# Listar todos
curl http://localhost:8080/api/libros

# Solo disponibles
curl "http://localhost:8080/api/libros?disponible=true"

# Buscar por ID
curl http://localhost:8080/api/libros/1

# Crear
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"isbn":"9789500765213","titulo":"Cien años de soledad","edicion":"1ra","editorial":"Sudamericana","autores":"Gabriel Garcia Marquez","disponible":true}'

# Modificar
curl -X PUT http://localhost:8080/api/libros/2 \
  -H "Content-Type: application/json" \
  -d '{"isbn":"9789500765220","titulo":"Titulo nuevo","edicion":"2da","editorial":"Sudamericana","autores":"Gabriel Garcia Marquez","disponible":true}'

# Borrar
curl -X DELETE http://localhost:8080/api/libros/2
```

### Socios
```bash
# Listar todos
curl http://localhost:8080/api/socios

# Buscar por ID
curl http://localhost:8080/api/socios/1

# Ver préstamos del socio
curl http://localhost:8080/api/socios/1/prestamos

# Crear
curl -X POST http://localhost:8080/api/socios \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Juan","apellido":"Perez","email":"juan@test.com"}'

# Modificar
curl -X PUT http://localhost:8080/api/socios/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Juan Carlos","apellido":"Perez","email":"juancarlos@test.com","tieneMultasSinPagar":false}'

# Borrar
curl -X DELETE http://localhost:8080/api/socios/1
```

### Préstamos
```bash
# Listar todos
curl http://localhost:8080/api/prestamos

# Filtrar por estado
curl "http://localhost:8080/api/prestamos?estado=ACTIVO"

# Buscar por ID
curl http://localhost:8080/api/prestamos/1

# Crear (el socio y el libro deben existir primero; el estado inicial lo asigna el sistema)
curl -X POST http://localhost:8080/api/prestamos \
  -H "Content-Type: application/json" \
  -d '{"libroId":1,"socioId":1,"fechaDevolucion":"2026-12-21"}'

# Renovar préstamo (+7 días)
curl -X PATCH http://localhost:8080/api/prestamos/1/renovar

# Cambiar estado / marcar devuelto
curl -X PATCH http://localhost:8080/api/prestamos/1/estado \
  -H "Content-Type: application/json" \
  -d '{"estado":"DEVUELTO"}'
```

## Reglas de negocio - Préstamos

Al crear y gestionar préstamos se valida:

1. El socio y el libro deben existir en el sistema (`404 Not Found` si no existen).
2. Un libro con un préstamo no devuelto no se puede volver a prestar (`409 Conflict`).
3. Un socio puede tener como máximo 3 préstamos no devueltos (`409 Conflict`).
4. No puede haber dos libros con el mismo ISBN (`409 Conflict`).

Los errores se devuelven de forma estructurada con `ProblemDetail` (`400 Bad Request` en validaciones o JSON mal formado, `404 Not Found` si no existe el recurso y `409 Conflict` ante conflictos de reglas de negocio).

---

## Interfaz web de rutas

Abrí el archivo **`API_Rutas.html`** (en la raíz del proyecto) en el navegador para probar cada endpoint con un clic, con el backend corriendo.

---

## Estado actual del proyecto

Se implementaron las rutas API para Libros, Socios y Préstamos, junto con ejemplos de prueba mediante `curl`.
Las reglas de negocio para la creación de préstamos validan la existencia del socio y el libro (`404 Not Found` si no existen), el límite de tres préstamos activos por socio y la disponibilidad del libro (`409 Conflict` ante conflictos de reglas de negocio), devolviendo errores estructurados con `ProblemDetail` (`400 Bad Request` en validaciones de datos).

### Casos de prueba verificados

* **Creación de socio (`POST /api/socios` en `http://localhost:8080`):** devolvió `201 Created` con el socio registrado (`id: 1`, `nombre: "Lucía"`, `apellido: "Gómez"`, `email: "lucia.gomez@ejemplo.com"`).
* **Creación de libro (`POST /api/libros` en `http://localhost:8080`):** devolvió `201 Created` con el libro registrado (`id: 1`, `isbn: "9789870000011"`, `titulo: "Rayuela"`, `autores: "Julio Cortazar"`, `disponible: true`).
* **Creación de préstamo (`POST /api/prestamos` en `http://localhost:8080`):** devolvió `201 Created` con el préstamo registrado (`id: 1`, `libroId: 1`, `socioId: 1`, `fechaInicio: "2026-12-14"`, `fechaDevolucion: "2026-12-21"`, `estado: "ACTIVO"`).
* **Listado de socios (`GET /api/socios` en `http://localhost:8080`):** devolvió `200 OK` con los socios registrados.
* **Modificación de socio (`PUT /api/socios/1` en `http://localhost:8080`):** con cuerpo completo (`nombre`, `apellido` y `email`) devolvió `200 OK` con los datos actualizados (`email: "lucia.actualizada@ejemplo.com"`).
* **Eliminación de socio (`DELETE /api/socios/1` en `http://localhost:8080`):** devolvió `200 OK` con el mensaje `"Socio eliminado correctamente"`.
* **Creación de préstamo con socio inexistente (`POST /api/prestamos` en `http://localhost:8080`):** devolvió `404 Not Found` en formato `ProblemDetail` (`title: "No encontrado"`, `status: 404`, `detail: "El socio no existe"`, `instance: "/api/prestamos"`).
* **Envío de cuerpo de préstamo a socios (`POST /api/socios` en `http://localhost:8080`):** devolvió `400 Bad Request` en formato `ProblemDetail` (`title: "Datos inválidos"`, `status: 400`, `detail: "La petición tiene errores"`, `instance: "/api/socios"`).
* **Modificación incompleta de socio (`PUT /api/socios/1` en `http://localhost:8080`):** al omitir el campo obligatorio `apellido`, devolvió `400 Bad Request` en formato `ProblemDetail` (`title: "Datos inválidos"`, `status: 400`, `detail: "La petición tiene errores"`).
* **Excepciones resueltas observadas en consola (`ProblemDetail`):** se verificaron en la salida de ejecución casos de ISBN ya registrado (`IllegalStateException`: `"El ISBN ya está registrado"`) y préstamo no encontrado (`NoSuchElementException`: `"Préstamo no encontrado"`).

---

## Conclusión

El proyecto integrador de biblioteca está desarrollado bajo una arquitectura por capas, contando con operaciones CRUD para las entidades principales, reglas de negocio definidas para la gestión de préstamos, base de datos H2 en memoria, ejemplos `curl` para testear cada endpoint y una interfaz web `API_Rutas.html` para facilitar las pruebas.

El sistema cumple con los requisitos solicitados en el enunciado del trabajo práctico, aplicando validaciones de datos (incluyendo unicidad del ISBN y reglas de préstamo) y retornando los códigos de error correspondientes (`400`, `404`, `409`) con `ProblemDetail`. Para la entrega final se recomienda levantar el backend y comprobar el funcionamiento completo de todas las rutas.