(# Experimental Arep - Microservicio)

## Descripción

Este es un microservicio Spring Boot (proyecto de ejemplo) que implementa un pequeño backend tipo foro/social con usuarios, hilos (threads) y posts. Actualmente el backend corre en modo "in-memory": no requiere base de datos externa. Los datos se guardan en estructuras en memoria y se pierden al reiniciar la aplicación.

## Requisitos

- Java 17 (JDK)
- Maven (el proyecto incluye el wrapper `mvnw` / `mvnw.cmd`)

Desarrollado y probado en Windows PowerShell; los ejemplos de comandos usan PowerShell o curl equivalentes.

## Cómo compilar

Abrir PowerShell y situarse en la carpeta del módulo `experimentalArep`:

```powershell
cd C:\Users\Juan\Desktop\AREP\Taller8\Microservicios-Arep\experimentalArep
. mvn clean package
```

```powershell
. mvn spring-boot:run
```

La aplicación por defecto escucha en el puerto 8080.

## Endpoints principales

Base URL: http://localhost:8080/api

- Crear usuario
	- Método: POST
	- Ruta: `/api/users`
	- Body JSON: `{ "username": "juan" }`
	- Ejemplo (curl):

```powershell
curl -X POST "http://localhost:8080/api/users" -H "Content-Type: application/json" -d '{"username":"juan"}'
```

- Crear hilo (thread)
	- Método: POST
	- Ruta: `/api/threads`
	- Body JSON: `{ "title": "Título del hilo" }`

```powershell
curl -X POST "http://localhost:8080/api/threads" -H "Content-Type: application/json" -d '{"title":"General"}'
```

- Crear post en un hilo
	- Método: POST
	- Ruta: `/api/threads/{threadId}/posts`
	- Body JSON: `{ "userId": 1, "content": "Texto del post (<=140 chars)" }`

```powershell
curl -X POST "http://localhost:8080/api/threads/1/posts" -H "Content-Type: application/json" -d '{"userId":1,"content":"Hola desde PowerShell"}'
```

- Obtener stream (todos los posts ordenados por fecha descendente)
	- Método: GET
	- Ruta: `/api/stream`

```powershell
curl "http://localhost:8080/api/stream"
```

- Obtener posts de un hilo
	- Método: GET
	- Ruta: `/api/threads/{threadId}/posts`

```powershell
curl "http://localhost:8080/api/threads/1/posts"
```

- Obtener posts de un usuario
	- Método: GET
	- Ruta: `/api/users/{userId}/posts`

```powershell
curl "http://localhost:8080/api/users/1/posts"
```

Notas sobre ejemplos: en PowerShell la interpretación de comillas puede variar; si prefieres, usa Postman o Insomnia para enviar los JSON.

## Comportamiento y limitaciones

- El almacenamiento es en memoria: al reiniciar la app, todos los datos desaparecen.
- El campo `content` de un `Post` tiene una validación para no exceder 140 caracteres 



