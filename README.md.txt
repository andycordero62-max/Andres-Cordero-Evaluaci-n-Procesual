Sistema de Gestión de Instituto - Evaluación Hito 3

Este proyecto consiste en el desarrollo de una API REST utilizando Spring Boot para la organización administrativa de un instituto. El sistema implementa diversas estructuras de datos fundamentales para resolver problemas de almacenamiento y organización de información.

##Tecnologías Utilizadas
Java
Spring Boot
Git y GitHub
Arreglos unidimensionales, bidimensionales y listas enlazadas

##Pasos a seguir

Desde el IDE: Busca la clase ProyectoApplication.java (ubicada en src/main/java/com/example/andrescordero/), haz clic derecho y selecciona Run

La URL base para interactuar con las APIs es:

    http://localhost:8080/notas

PARTE 1

Este módulo se encarga de la lógica de negocio y la exposición de los puntos de acceso (endpoints) para gestionar las notas.

Capacidad Máxima: 10 notas.

Rango Permitido: Solo se aceptan valores entre 1 y 100.

Validaciones: El sistema impide el ingreso de notas fuera de rango o cuando el arreglo ha alcanzado su límite.

Agregar	GET	/notas/agregar?valor=n	
Registra una nueva nota (ej: .../agregar?valor=85).
Listar	GET	/notas	
Devuelve un arreglo con todas las notas ingresadas.
Promedio GET	/notas/promedio	
Calcula el promedio aritmético de las notas actuales.
Máximo	GET	/notas/max	
Retorna la calificación más alta registrada.
Mínimo	GET	/notas/min	
Retorna la calificación más baja registrada.

PARTE 2

Esta sección implementa una matriz de 5 x 5 que representa la distribución de asientos de un aula. Cada posición almacena un valor entero donde 0 indica un asiento libre y 1 un asiento ocupado

Ver matriz completa: GET /aula   

Contar asientos ocupados: GET /aula/ocupados   

Ocupar un asiento específico: GET /aula/ocupar?fila=1&columna=2   

Liberar un asiento específico: GET /aula/liberar?fila=1&columna=2

PARTE 3

Agregar un estudiante: GET /estudiantes/agregar?nombre=Ana&puntaje=95   

Mostrar todos los estudiantes: GET /estudiantes   

Mostrar estudiantes ordenados (Mayor a Menor): GET /estudiantes/ordenados   

Buscar estudiante por nombre: GET /estudiantes/buscar/{nombre}









