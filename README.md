# Microservicio - Prueba tecnica

## Descripción General

Este es un microservicio de gestión de clientes desarrollado con Spring Boot 3.5.14 y Java 21. El servicio proporciona una API REST para crear, leer, actualizar y eliminar información de clientes, incluyendo sus direcciones.

### Arquitectura

El microservicio sigue una arquitectura hexagonal (puertos y adaptadores) con las siguientes capas:

- **Dominio**: Contiene las entidades de negocio (Cliente, Direccion) y los puertos de salida (repositorios)
- **Aplicación**: Contiene los casos de uso y servicios de aplicación
- **Infraestructura**: Implementa los adaptadores de entrada (controladores REST) y salida (persistencia JPA)

## Estructura de Paquetes

```
com.audifarma.microservicio_cliente
├── domain
│   ├── model          # Entidades de dominio (Cliente, Direccion)
│   └── port           # Puertos de salida (interfaces de repositorio)
├── application
│   └── service        # Servicios de aplicación (casos de uso)
└── infrastructure
    ├── adapter
    │   ├── in         # Adaptadores de entrada (controladores REST)
    │   └── out        # Adaptadores de salida (persistencia)
    └── config         # Configuración de la aplicación
```

## Diagrama de clases
[![Tarjeta-Activation-Workflow-2026-05-11-223959.png](https://i.postimg.cc/RVNMbk3M/Tarjeta-Activation-Workflow-2026-05-11-223959.png)](https://postimg.cc/zVYZyPSM)
Este mismo diagrama se encuentra en l raiz con el nombre diagram.mermaid

## Requisitos Previos

Para ejecutar el microservicio, se necesitara tener instalado:

- **JDK 21** o superior
- **Maven 3.8+** (opcional, ya que se incluye el wrapper mvnw)
- **Docker** y **Docker Compose** (para ejecutar en contenedores)
- **kubectl** y un clúster de Kubernetes (para despliegue en K8s)
- **Postman** o cualquier cliente HTTP (para probar la API - Aunque ya viene incorporado con **Swagger**)

## Ejecución Local con Maven

1. Clona el repositorio
2. Navega al directorio del proyecto
3. Ejecuta el siguiente comando:

```bash
./mvnw spring-boot:run
```

El servicio se iniciará en el puerto 8080 y estará disponible en:
- API REST: http://localhost:8080/api/clientes
- Documentación Swagger: http://localhost:8080/swagger-ui.html
- Actuator: http://localhost:8080/actuator
- BD H2: http://localhost:8080/h2-console/login.jsp

**Credenciales BD H2**
| Entidad | Datos |
|--------|----------|
| Controlador | `org.h2.Driver` |
| URL JDBC | `jdbc:h2:mem:clientedb` |
| User Name | `sa` |
| Password | `password` |


## Construcción y Ejecución con Docker

### Construir la imagen Docker

```bash
docker build -t microservicio-cliente:latest .
```

### Ejecutar con Docker Compose

```bash
docker-compose up --build
```

El servicio estará disponible en http://localhost:8080

### Ejecutar directamente con Docker

```bash
docker run -p 8080:8080 microservicio-cliente:latest
```

## Despliegue en Kubernetes

1. Asegúrase de tener un clúster de Kubernetes configurado y con kubectl apuntando a él
2. Construye y etiqueta la imagen Docker:

```bash
docker build -t microservicio-cliente:latest .
docker tag microservicio-cliente:latest <tu-registry>/microservicio-cliente:latest
docker push <tu-registry>/microservicio-cliente:latest
```

3. Aplica los manifiestos de Kubernetes:

```bash
kubectl apply -f k8s/deployment.yaml
```

4. Verifica el despliegue:

```bash
kubectl get pods
kubectl get services
```

El servicio estará disponible a través del Service de tipo LoadBalancer en el puerto 80.

## Consumo de la API

### Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/v1/clientes` | Obtener lista de todos los clientes |
| GET | `/api/v1/clientes/{id}` | Obtener un cliente por su ID |
| POST | `/api/v1/clientes` | Crear un nuevo cliente |
| PUT | `/api/v1/clientes/{id}` | Actualizar un cliente existente por ID |
| DELETE | `/api/v1/clientes/{id}` | Eliminar un cliente por ID|

### Ejemplos con curl

#### Obtener todos los clientes
```bash
curl -X GET http://localhost:8080/api/v1/clientes
```

#### Obtener un cliente por ID
```bash
curl -X GET http://localhost:8080/api/v1/clientes/ID
```

#### Crear un nuevo cliente
```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/clientes' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "numeroDocumento": "1142514224",
  "tipoDocumento": "TI",
  "nombre": "Víctor Manuel",
  "apellido": "Oviedo Cardona",
  "edad": 20,
  "activo": true,
  "direcciones": [
    {
      "departamento": "Risaralda",
      "ciudad": "Dosquebradas",
      "direccionCompleta": "A.V 30 de agosto # 50-84"
    }
  ]
}'
```

#### Actualizar un cliente
```bash
curl -X 'PUT' \
  'http://localhost:8080/api/v1/clientes/1' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "numeroDocumento": "1142514224",
  "tipoDocumento": "C.C",
  "nombre": "Víctor Manuel",
  "apellido": "Oviedo Cardona",
  "edad": 20,
  "activo": true,
  "direcciones": [
    {
      "departamento": "Risaralda",
      "ciudad": "Dosquebradas",
      "direccionCompleta": "A.V 30 de agosto # 50-84"
    }
  ]
}'
```

#### Eliminar un cliente
```bash
curl -X DELETE http://localhost:8080/api/v1/clientes/ID
```

### Colección de Postman

Puedes importar la siguiente colección a Postman:

1. Crear una nueva colección llamada "Microservicio Cliente"
2. Añadir las siguientes peticiones:

**GET All Clientes**
- Método: GET
- URL: `http://localhost:8080/api/v1/clientes`

**GET Cliente por ID**
- Método: GET
- URL: `http://localhost:8080/api/v1/clientes/{id}`

**POST Crear Cliente**
- Método: POST
- URL: `http://localhost:8080/api/v1/clientes`
- Headers: Content-Type: application/json
- Body (raw JSON):
```json
{
  "numeroDocumento": "1142514224",
  "tipoDocumento": "TI",
  "nombre": "Víctor Manuel",
  "apellido": "Oviedo Cardona",
  "edad": 20,
  "activo": true,
  "direcciones": [
    {
      "departamento": "Risaralda",
      "ciudad": "Dosquebradas",
      "direccionCompleta": "A.V 30 de agosto # 50-84"
    }
  ]
}
```

**PUT Actualizar Cliente**
- Método: PUT
- URL: `http://localhost:8080/api/v1/clientes/{id}`
- Headers: Content-Type: application/json
- Body (raw JSON):
```json
{
  "numeroDocumento": "1142514224",
  "tipoDocumento": "C.C",
  "nombre": "Víctor Manuel",
  "apellido": "Oviedo Cardona",
  "edad": 20,
  "activo": true,
  "direcciones": [
    {
      "departamento": "Risaralda",
      "ciudad": "Dosquebradas",
      "direccionCompleta": "A.V 30 de agosto # 50-84"
    }
  ]
}
```

**DELETE Eliminar Cliente**
- Método: DELETE
- URL: `http://localhost:8080/api/v1/clientes/{id}`

## Screenshots de Swagger y H2
[![imagen-2026-05-11-172546630.png](https://i.postimg.cc/DwJtqFSc/imagen-2026-05-11-172546630.png)](https://postimg.cc/NKtJc37y)

[![imagen-2026-05-11-172233063.png](https://i.postimg.cc/bwwv8ZFy/imagen-2026-05-11-172233063.png)](https://postimg.cc/JGS85zLv)

## Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.5.14**
- **Spring Data JPA**
- **H2 Database** (para desarrollo/testing)
- **Lombok** (para reducir código boilerplate)
- **Springdoc OpenAPI** (para generación automática de documentación Swagger)
- **Docker** (para contenerización)
- **Kubernetes** (para orquestación)

## Pruebas

Para ejecutar las pruebas unitarias:

```bash
./mvnw test
```

Para generar reporte de cobertura:

```bash
./mvnw jacoco:report
```

El reporte estará disponible en `target/site/jacoco/index.html`

### Screenshot del reporte de jacoco
[![imagen-2026-05-11-173747123.png](https://i.postimg.cc/gJ8hRwpm/imagen-2026-05-11-173747123.png)](https://postimg.cc/sQf1Cg1N)

---
## Author
- [@Víctor](https://github.com/vicrak)