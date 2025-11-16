# Autorización OAuth2

## Descripción
Este proyecto implementa un sistema de seguridad utilizando OAuth2, Keycloak y Spring Boot. Proporciona una solución robusta para la autenticación y autorización en aplicaciones web.

## Tecnologías utilizadas
- Java 17
- Spring Boot 3.5.7
- Spring Security
- OAuth2 Resource Server
- Keycloak
- Maven

## Requisitos previos
- JDK 17 o superior
- Maven 3.6.0 o superior
- Un servidor Keycloak configurado (para autenticación)

## Configuración
Para configurar este proyecto, necesitarás:

1. Configurar un servidor Keycloak
2. Crear un realm y un cliente en Keycloak
3. Configurar las propiedades de Spring Security en `application.properties` o `application.yml`

## Instalación y ejecución

### Clonar el repositorio
```bash
git clone [URL_DEL_REPOSITORIO]
cd autorizacion_oauth2
```

### Compilar el proyecto
```bash
mvn clean install
```

### Ejecutar la aplicación
```bash
mvn spring-boot:run
```

O alternativamente:
```bash
java -jar target/autorizacion_oauth2-0.0.1-SNAPSHOT.jar
```

## Estructura del proyecto
El proyecto sigue una estructura estándar de Spring Boot:

- `src/main/java/com/oauth2/`: Código fuente de la aplicación
- `src/main/resources/`: Archivos de configuración
- `src/test/`: Tests unitarios e integración

## Características principales
- Autenticación mediante OAuth2
- Autorización basada en roles
- Integración con Keycloak
- Protección de endpoints REST

