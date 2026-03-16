# API REST - Primer Parcial Programación 3

## Descripción
Este proyecto consiste en el desarrollo de una API REST utilizando Java con Spring Boot.  
La aplicación administra datos en memoria mediante una estructura de datos tipo cola (Queue).

## Estructura de datos
Se implementó una cola utilizando nodos enlazados, siguiendo el principio FIFO (First In First Out), donde el primer elemento en entrar es el primero en salir.

## Arquitectura
La aplicación sigue una arquitectura por capas:

Controller → Service → Repository → Structure → Model

## Endpoints

POST /tasks/enqueue  
Agrega una tarea a la cola.

GET /tasks/front  
Muestra el primer elemento de la cola.

DELETE /tasks/dequeue  
Elimina el primer elemento de la cola.

## Tecnologías utilizadas

- Java
- Spring Boot
- Maven