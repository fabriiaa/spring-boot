# spring-boot
# 🚀 API REST - Sistema de Gestión de Créditos

API REST desarrollada con **Java y Spring Boot** para la gestión de clientes, créditos financieros, contratos, pagos y productos.

El proyecto implementa una API REST documentada con **OpenAPI / Swagger**, utiliza **MySQL** como base de datos y **Spring Data JPA / Hibernate** para la persistencia de información.

---

## 📌 Descripción

El sistema permite administrar las principales operaciones relacionadas con un sistema de créditos:

* 👤 Gestión de clientes
* 💰 Gestión de créditos
* 📝 Gestión de contratos
* 💵 Gestión de pagos
* 🛍️ Gestión de productos financieros
* 🔗 Asociación de productos con créditos

La API proporciona operaciones para registrar, consultar, actualizar y eliminar información según el recurso.

---

# 🛠️ Tecnologías utilizadas

* ☕ Java
* 🌱 Spring Boot
* 🌐 Spring Web
* 🗄️ Spring Data JPA
* 🔄 Hibernate
* 🐬 MySQL
* 📚 Swagger / OpenAPI 3
* 📦 Maven
* 🔀 Git
* 🐙 GitHub

---

# 🗄️ Base de datos

El proyecto utiliza **MySQL**.

Nombre de la base de datos:

```text
bd_movimientos
```

## Tablas principales

```text
clientes
credito
contatos
pago
productos
credito_producto
movimientos
```

### Relaciones principales

```text
CLIENTE
   │
   ├───────────────┐
   │               │
   ▼               ▼
CREDITO          PAGO
   │
   ├───────────────┐
   │               │
   ▼               ▼
CONTRATO      CREDITO_PRODUCTO
                   │
                   ▼
                PRODUCTO
```

---

# ⚙️ Configuración

La configuración de conexión con MySQL se encuentra normalmente en:

```text
src/main/resources/application.properties
```

Ejemplo de configuración:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bd_movimientos
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

> ⚠️ No subir contraseñas reales, tokens ni credenciales a GitHub.

---

# ▶️ Ejecución del proyecto

## Requisitos

Antes de ejecutar el proyecto se necesita tener instalado:

* Java JDK
* MySQL
* Maven o Maven Wrapper
* Git

---

## Clonar el repositorio

```bash
git clone https://github.com/fabriiaa/spring-boot.git
```

Ingresar a la carpeta:

```bash
cd spring-boot
```

---

## Ejecutar con Maven

En Windows:

```bash
mvnw.cmd spring-boot:run
```

En Linux/macOS:

```bash
./mvnw spring-boot:run
```

También es posible ejecutar el proyecto directamente desde Eclipse, IntelliJ IDEA, Spring Tool Suite o Visual Studio Code.

---

# 🌐 URL base

La aplicación utiliza el siguiente servidor:

```text
http://localhost:8082/snpp
```

Por lo tanto, todas las rutas de la API comienzan con:

```text
http://localhost:8082/snpp
```

---

# 📚 Swagger / OpenAPI

La API cuenta con documentación interactiva mediante Swagger UI.

## Swagger UI

```text
http://localhost:8082/snpp/swagger-ui/index.html
```

Desde Swagger se pueden:

* Consultar todos los endpoints.
* Ver los métodos HTTP disponibles.
* Ver los parámetros.
* Consultar los modelos de entrada y salida.
* Ejecutar peticiones directamente.
* Probar los diferentes recursos de la API.

---

# 📖 OpenAPI

La especificación OpenAPI puede consultarse en:

```text
http://localhost:8082/snpp/v3/api-docs
```

La API utiliza:

```text
OpenAPI 3.0.1
```

---

# 🔌 API REST

## 👤 Clientes

Recurso:

```text
/api/clientes
```

URL completa:

```text
http://localhost:8082/snpp/api/clientes
```

---

## Listar todos los clientes

### GET

```http
GET /api/clientes
```

URL:

```text
http://localhost:8082/snpp/api/clientes
```

### Respuesta de ejemplo

```json
[
  {
    "id": 1,
    "nombre": "Osvaldo Benítez Cáceres",
    "documento": "3.845.221"
  },
  {
    "id": 2,
    "nombre": "María Concepción Ortellado",
    "documento": "2.190.774"
  }
]
```

---

## Registrar un cliente

### POST

```http
POST /api/clientes
```

URL:

```text
http://localhost:8082/snpp/api/clientes
```

### Body

```json
{
  "nombre": "Juan Carlos González",
  "documento": "5.123.456"
}
```

### Campos

| Campo       | Tipo   | Descripción           |
| ----------- | ------ | --------------------- |
| `nombre`    | String | Nombre completo       |
| `documento` | String | Documento del cliente |

---

## Buscar cliente por ID

### GET

```http
GET /api/clientes/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/clientes/1
```

### Respuesta

```json
{
  "id": 1,
  "nombre": "Osvaldo Benítez Cáceres",
  "documento": "3.845.221"
}
```

---

## Actualizar cliente

### PUT

```http
PUT /api/clientes/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/clientes/1
```

### Body

```json
{
  "nombre": "Osvaldo Benítez Cáceres",
  "documento": "3.845.221"
}
```

---

## Eliminar cliente

### DELETE

```http
DELETE /api/clientes/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/clientes/1
```

---

# 💰 Créditos

Recurso:

```text
/api/creditos
```

URL:

```text
http://localhost:8082/snpp/api/creditos
```

---

## Listar todos los créditos

### GET

```http
GET /api/creditos
```

URL:

```text
http://localhost:8082/snpp/api/creditos
```

### Respuesta de ejemplo

```json
[
  {
    "id": 1,
    "monto": 15000000,
    "fecha": "2026-02-10",
    "nombreCliente": "Osvaldo Benítez Cáceres",
    "productos": [
      "Seguro de Desgravamen",
      "Tarjeta Adicional Visa"
    ]
  }
]
```

---

## Registrar un crédito

### POST

```http
POST /api/creditos
```

### Body

```json
{
  "monto": 15000000,
  "fecha": "2026-02-10",
  "idCliente": 1,
  "idsProductos": [
    1,
    2
  ]
}
```

### Campos

| Campo          | Tipo        | Descripción                    |
| -------------- | ----------- | ------------------------------ |
| `monto`        | Double      | Monto del crédito              |
| `fecha`        | Date        | Fecha del crédito              |
| `idCliente`    | Long        | ID del cliente                 |
| `idsProductos` | Array<Long> | IDs de los productos asociados |

---

## Buscar crédito por ID

### GET

```http
GET /api/creditos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/creditos/1
```

### Respuesta

```json
{
  "id": 1,
  "monto": 15000000,
  "fecha": "2026-02-10",
  "nombreCliente": "Osvaldo Benítez Cáceres",
  "productos": [
    "Seguro de Desgravamen",
    "Tarjeta Adicional Visa"
  ]
}
```

---

## Eliminar crédito

### DELETE

```http
DELETE /api/creditos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/creditos/1
```

---

# 📝 Contratos

Recurso:

```text
/api/contratos
```

URL:

```text
http://localhost:8082/snpp/api/contratos
```

---

## Listar todos los contratos

### GET

```http
GET /api/contratos
```

### Respuesta de ejemplo

```json
[
  {
    "id": 1,
    "condiciones": "Plazo 24 meses, tasa 1.8% mensual",
    "fechaFirma": "2026-02-10",
    "idCredito": 1
  }
]
```

---

## Registrar un contrato

### POST

```http
POST /api/contratos
```

### Body

```json
{
  "condiciones": "Plazo 24 meses, tasa 1.8% mensual",
  "fechaFirma": "2026-02-10",
  "idCredito": 1
}
```

### Campos

| Campo         | Tipo   | Descripción              |
| ------------- | ------ | ------------------------ |
| `condiciones` | String | Condiciones del contrato |
| `fechaFirma`  | Date   | Fecha de firma           |
| `idCredito`   | Long   | Crédito relacionado      |

---

## Buscar contrato por ID

### GET

```http
GET /api/contratos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/contratos/1
```

---

## Eliminar contrato

### DELETE

```http
DELETE /api/contratos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/contratos/1
```

---

# 💵 Pagos

Recurso:

```text
/api/pagos
```

URL:

```text
http://localhost:8082/snpp/api/pagos
```

---

## Listar todos los pagos

### GET

```http
GET /api/pagos
```

### Respuesta de ejemplo

```json
[
  {
    "id": 1,
    "monto": 750000,
    "fecha": "2026-03-10",
    "nombreCliente": "Osvaldo Benítez Cáceres",
    "idCredito": 1
  }
]
```

---

## Registrar un pago

### POST

```http
POST /api/pagos
```

### Body

```json
{
  "monto": 750000,
  "fecha": "2026-03-10",
  "idCliente": 1,
  "idCredito": 1
}
```

### Campos

| Campo       | Tipo   | Descripción    |
| ----------- | ------ | -------------- |
| `monto`     | Double | Monto pagado   |
| `fecha`     | Date   | Fecha del pago |
| `idCliente` | Long   | ID del cliente |
| `idCredito` | Long   | ID del crédito |

---

## Buscar pago por ID

### GET

```http
GET /api/pagos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/pagos/1
```

---

## Eliminar pago

### DELETE

```http
DELETE /api/pagos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/pagos/1
```

---

# 🛍️ Productos

Recurso:

```text
/api/productos
```

URL:

```text
http://localhost:8082/snpp/api/productos
```

---

## Listar todos los productos

### GET

```http
GET /api/productos
```

### Respuesta de ejemplo

```json
[
  {
    "id": 1,
    "nombre": "Seguro de Desgravamen",
    "precio": 120000
  },
  {
    "id": 2,
    "nombre": "Tarjeta Adicional Visa",
    "precio": 65000
  }
]
```

---

## Registrar un producto

### POST

```http
POST /api/productos
```

### Body

```json
{
  "nombre": "Seguro contra Robo",
  "precio": 95000
}
```

### Campos

| Campo    | Tipo   | Descripción         |
| -------- | ------ | ------------------- |
| `nombre` | String | Nombre del producto |
| `precio` | Double | Precio del producto |

---

## Buscar producto por ID

### GET

```http
GET /api/productos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/productos/1
```

### Respuesta

```json
{
  "id": 1,
  "nombre": "Seguro de Desgravamen",
  "precio": 120000
}
```

---

## Eliminar producto

### DELETE

```http
DELETE /api/productos/{id}
```

Ejemplo:

```text
http://localhost:8082/snpp/api/productos/1
```

---

# 📋 Resumen de endpoints

| Método | Endpoint              | Descripción        |
| ------ | --------------------- | ------------------ |
| GET    | `/api/clientes`       | Listar clientes    |
| POST   | `/api/clientes`       | Crear cliente      |
| GET    | `/api/clientes/{id}`  | Buscar cliente     |
| PUT    | `/api/clientes/{id}`  | Actualizar cliente |
| DELETE | `/api/clientes/{id}`  | Eliminar cliente   |
| GET    | `/api/creditos`       | Listar créditos    |
| POST   | `/api/creditos`       | Crear crédito      |
| GET    | `/api/creditos/{id}`  | Buscar crédito     |
| DELETE | `/api/creditos/{id}`  | Eliminar crédito   |
| GET    | `/api/contratos`      | Listar contratos   |
| POST   | `/api/contratos`      | Crear contrato     |
| GET    | `/api/contratos/{id}` | Buscar contrato    |
| DELETE | `/api/contratos/{id}` | Eliminar contrato  |
| GET    | `/api/pagos`          | Listar pagos       |
| POST   | `/api/pagos`          | Crear pago         |
| GET    | `/api/pagos/{id}`     | Buscar pago        |
| DELETE | `/api/pagos/{id}`     | Eliminar pago      |
| GET    | `/api/productos`      | Listar productos   |
| POST   | `/api/productos`      | Crear producto     |
| GET    | `/api/productos/{id}` | Buscar producto    |
| DELETE | `/api/productos/{id}` | Eliminar producto  |

---

# 📦 Modelos de datos

## ClienteRequest

```json
{
  "nombre": "string",
  "documento": "string"
}
```

## ClienteResponse

```json
{
  "id": 0,
  "nombre": "string",
  "documento": "string"
}
```

---

## ProductoRequest

```json
{
  "nombre": "string",
  "precio": 0
}
```

## ProductoResponse

```json
{
  "id": 0,
  "nombre": "string",
  "precio": 0
}
```

---

## PagoRequest

```json
{
  "monto": 0,
  "fecha": "2026-01-01",
  "idCliente": 0,
  "idCredito": 0
}
```

## PagoResponse

```json
{
  "id": 0,
  "monto": 0,
  "fecha": "2026-01-01",
  "nombreCliente": "string",
  "idCredito": 0
}
```

---

## CreditoRequest

```json
{
  "monto": 0,
  "fecha": "2026-01-01",
  "idCliente": 0,
  "idsProductos": [
    0
  ]
}
```

## CreditoResponse

```json
{
  "id": 0,
  "monto": 0,
  "fecha": "2026-01-01",
  "nombreCliente": "string",
  "productos": [
    "string"
  ]
}
```

---

## ContratoRequest

```json
{
  "condiciones": "string",
  "fechaFirma": "2026-01-01",
  "idCredito": 0
}
```

## ContratoResponse

```json
{
  "id": 0,
  "condiciones": "string",
  "fechaFirma": "2026-01-01",
  "idCredito": 0
}
```

---

# 🇵🇾 Datos de prueba

El proyecto puede utilizar los siguientes datos de prueba:

## Clientes

| ID | Nombre                     | Documento |
| -: | -------------------------- | --------- |
|  1 | Osvaldo Benítez Cáceres    | 3.845.221 |
|  2 | María Concepción Ortellado | 2.190.774 |
|  3 | Derlis Ramón Villalba      | 4.502.918 |

## Créditos

| ID |       Monto | Fecha      |                    Cliente |
| -: | ----------: | ---------- | -------------------------: |
|  1 | ₲15.000.000 | 2026-02-10 |    Osvaldo Benítez Cáceres |
|  2 |  ₲8.500.000 | 2026-03-05 | María Concepción Ortellado |
|  3 | ₲25.000.000 | 2026-04-18 |      Derlis Ramón Villalba |

## Contratos

| ID | Condiciones                       | Fecha      | Crédito |
| -: | --------------------------------- | ---------- | ------: |
|  1 | Plazo 24 meses, tasa 1.8% mensual | 2026-02-10 |       1 |
|  2 | Plazo 12 meses, tasa 2.1% mensual | 2026-03-05 |       2 |
|  3 | Plazo 36 meses, tasa 1.5% mensual | 2026-04-18 |       3 |

## Pagos

| ID |    Monto | Fecha      | Cliente | Crédito |
| -: | -------: | ---------- | ------: | ------: |
|  1 | ₲750.000 | 2026-03-10 |       1 |       1 |
|  2 | ₲425.000 | 2026-04-05 |       2 |       2 |
|  3 | ₲900.000 | 2026-05-18 |       3 |       3 |

## Productos

| ID | Producto               |   Precio |
| -: | ---------------------- | -------: |
|  1 | Seguro de Desgravamen  | ₲120.000 |
|  2 | Tarjeta Adicional Visa |  ₲65.000 |
|  3 | Seguro contra Robo     |  ₲95.000 |

## Productos asociados a créditos

```text
Crédito 1 → Seguro de Desgravamen
Crédito 1 → Tarjeta Adicional Visa
Crédito 2 → Seguro de Desgravamen
Crédito 3 → Seguro contra Robo
```

---

# 🧪 Pruebas rápidas

Una vez iniciada la aplicación, se puede comprobar que la API funciona realizando una petición:

```bash
curl http://localhost:8082/snpp/api/clientes
```

También se puede utilizar Swagger:

```text
http://localhost:8082/snpp/swagger-ui/index.html
```

---

# 📡 Códigos HTTP

La API utiliza códigos HTTP estándar.

| Código | Significado                     |
| -----: | ------------------------------- |
|  `200` | Operación exitosa               |
|  `201` | Recurso creado                  |
|  `204` | Operación exitosa sin contenido |
|  `400` | Solicitud incorrecta            |
|  `404` | Recurso no encontrado           |
|  `500` | Error interno del servidor      |

> Los códigos exactos devueltos por cada operación pueden depender de la implementación de los controladores y servicios.

---

# 🔀 Git

Para comprobar el estado del proyecto:

```bash
git status
```

Para descargar los últimos cambios:

```bash
git pull origin main
```

Para agregar modificaciones:

```bash
git add .
```

Para crear un commit:

```bash
git commit -m "Descripción del cambio"
```

Para subir los cambios:

```bash
git push origin main
```

---

# 📁 Estructura recomendada

Una estructura típica del proyecto Spring Boot es:

```text
spring-boot/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ...
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── ...
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

# 🔐 Seguridad

Actualmente la API está configurada para ejecutarse de manera local.

La URL:

```text
http://localhost:8082/snpp
```

solamente está disponible en la computadora donde se encuentra ejecutándose el proyecto.

Para un entorno de producción se recomienda implementar:

* Autenticación
* Autorización
* HTTPS
* Variables de entorno
* Manejo seguro de credenciales
* Validación de datos
* Manejo global de excepciones
* Control de acceso a los endpoints

---

# 👨‍💻 Autor

**Fabriiaa**

Proyecto desarrollado utilizando Java, Spring Boot, JPA, Hibernate y MySQL como parte del aprendizaje y desarrollo de aplicaciones backend y APIs REST.

---

# 📄 Licencia

Este proyecto tiene fines educativos y de desarrollo.

---

# ⭐ Documentación rápida

### API

```text
http://localhost:8082/snpp
```

### Swagger

```text
http://localhost:8082/snpp/swagger-ui/index.html
```

### OpenAPI JSON

```text
http://localhost:8082/snpp/v3/api-docs
```

### Repositorio

```text
https://github.com/fabriiaa/spring-boot
```
