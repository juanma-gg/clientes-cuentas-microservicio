# Microservicio de Gestión de Cuentas Bancarias

## 📋 Descripción
Microservicio REST desarrollado con **Spring Boot 3.x**, **Arquitectura Hexagonal (Ports & Adapters)** y **OpenAPI 3.0** para gestionar clientes y cuentas bancarias.  
El servicio utiliza una base de datos **H2 en memoria** y sigue principios de **TDD (Test-Driven Development)**.

---

## 🚀 Tecnologías
- **Java 17**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **H2 Database** (en memoria)
- **OpenAPI 3.0 / Swagger**
- **Lombok**
- **JUnit 5** + **Mockito**
- **Maven**

---

## 📁 Estructura del Proyecto
```text
src/
├── main/java/com/example/cuentas/
│   ├── domain/                          # Entidades y Value Objects
│   ├── application/                     # Casos de uso y puertos
│   └── infrastructure/                  # Controladores, repositorios JPA
├── test/java/com/example/cuentas/
│   ├── domain/                          # Tests de dominio
│   ├── application/                     # Tests de casos de uso
│   └── features/                        # Tests de integración E2E
└── api/                                 # Contratos OpenAPI generados
```

---

## 🛠️ Cómo Ejecutar el Proyecto
### Prerrequisitos

- Java 17 o superior
- Maven 3.8+
- Git (opcional)

### Opción 1: Ejecutar con Maven
```text
git clone <repository-url>
cd clientes-cuentas-microservicio
mvn clean spring-boot:run
```

### Opción 2: Ejecutar desde IDE

- Importar como proyecto Maven en IntelliJ IDEA, Eclipse o VS Code
- Ejecutar la clase principal: CuentasApplication.java
- Acceder en: http://localhost:8080

### Opción 3: Ejecutar tests
```text
mvn test
mvn test -Dtest=ObtenerClientesTest
mvn test -Dtest="*Test"
mvn clean test jacoco:report
```

## 🧪 Cómo Ejecutar los Tests
### Tipos de Tests

```text
mvn test -Dtest="*Test"
```

### Orden recomendado (TDD)
```text
mvn test -Dtest="ClienteTest,CuentaBancariaTest,DniTest,SaldoTest"
mvn test -Dtest="*UseCaseTest"
mvn test -Dtest="ClienteControllerTest,CuentaControllerTest"
```
## 🌐 Endpoints Disponibles

### Clientes
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /clientes | Obtiene todos los clientes con sus cuentas |
| GET | /clientes/mayores-de-edad | Obtiene clientes mayores de 18 años |
| GET | /clientes/con-cuenta-superior-a/{cantidad} | Clientes con saldo total superior |
| GET | /clientes/{dni} | Obtiene un cliente por DNI |

### Cuentas

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /cuentas | Crea una nueva cuenta bancaria |
| PUT | /cuentas/{idCuenta} | Actualiza el saldo de una cuenta |

## 📊 Ejemplos de Peticiones
### Obtener todos los clientes
```text
curl -X GET http://localhost:8080/clientes
```
### Crear una cuenta bancaria
```text
curl -X POST http://localhost:8080/cuentas \
-H "Content-Type: application/json" \
-d '{
"dniCliente": "11111111A",
"tipoCuenta": "NORMAL",
"total": 50000
}'
```
## 🔍 Documentación API

### Swagger UI:
http://localhost:8080/swagger-ui.html

### OpenAPI JSON:
http://localhost:8080/v3/api-docs

### OpenAPI YAML:
http://localhost:8080/v3/api-docs.yaml

## 🗄️ Base de Datos H2
### Consola H2
http://localhost:8080/h2-console

### Configuración

- **JDBC URL**: jdbc:h2:mem:bancodb

- **Usuario**: sa

- **Contraseña**: (vacía)

### Datos Iniciales

- 5 clientes

- 7 cuentas bancarias
```text
SELECT * FROM cliente;
SELECT * FROM cuenta_bancaria;
```

## 🧪 Cobertura de Tests

### Tests cubiertos:

- **Clientes (listado, filtros, búsqueda por DNI)**

- **Cuentas (creación y actualización de saldo)**

- **Validaciones y errores HTTP**
```text
mvn clean test
```

## ⚙️ Configuración Avanzada
### Variables de Entorno
- **SERVER_PORT=8080**
- **SPRING_DATASOURCE_URL=jdbc:h2:mem:bancodb**
- **SPRING_DATASOURCE_USERNAME=sa**
- **SPRING_DATASOURCE_PASSWORD=**
- **LOGGING_LEVEL_COM_EXAMPLE_CUENTAS=DEBUG**

## Nota:
El proyecto se ha desarrollado siguiendo Arquitectura Hexagonal, DDD y TDD.