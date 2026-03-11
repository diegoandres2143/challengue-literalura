# LiterAlura :books:

Literalura es una aplicación de consola desarrollada en Java 17 y Spring Boot 3 que permite consultar, registrar y explorar información de libros y autores utilizando la API pública de Gutendex y una base de datos PostgreSQL para persistencia local.

## Características principales
...

# LiterAlura :books:

Literalura es una aplicación de consola desarrollada en Java 17 y Spring Boot 3 que permite consultar, registrar y explorar información de libros y autores utilizando la API pública de Gutendex y una base de datos PostgreSQL para persistencia local.

## Características principales
- Consulta de libros en línea a través de la API pública de Gutendex ([https://gutendex.com/books](https://gutendex.com/books)). No requiere instalar Gutendex ni crear cuenta.
- Registro automático de libros y autores en una base de datos PostgreSQL local.
- Menú interactivo para:
	- Buscar libros por título y guardarlos
	- Listar libros y autores registrados
	- Consultar autores vivos en un año específico
	- Listar libros por idioma
- Uso de tecnologías modernas: Java 17, Spring Boot 3, JPA, Jackson, HttpClient.

## Instalación y requisitos
1. **Java 17** instalado en el sistema.
2. **PostgreSQL** instalado y corriendo. Crea una base de datos llamada `literalura`.
3. Configura el archivo `src/main/resources/application.properties` con tus credenciales de PostgreSQL:
	 ```
	 spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
	 spring.datasource.username=postgres
	 spring.datasource.password=tu_contraseña
	 ```
4. Conexión a internet para consumir la API de Gutendex.

## Ejecución
Desde la raíz del proyecto, ejecuta:
```
./mvnw spring-boot:run
```
o compila y ejecuta el JAR:
```
./mvnw clean package
java -jar target/challenge-literalura-0.0.1-SNAPSHOT.jar
```

## Uso de la aplicación
Al iniciar, verás un menú interactivo:

1. **Buscar libro por título:** Ingresa el nombre de un libro, la app consultará Gutendex y, si existe, lo guardará junto a su autor.
2. **Ver todos los libros registrados:** Muestra los libros almacenados en tu base de datos local.
3. **Ver todos los autores registrados:** Lista los autores guardados.
4. **Autores vivos en un año específico:** Consulta qué autores estaban vivos en un año dado.
5. **Listar libros por idioma:** Filtra los libros registrados por idioma.
0. **Salir:** Cierra la aplicación.

## Notas adicionales
- La aplicación solo consume datos públicos de Gutendex, no requiere autenticación ni instalación de servicios externos.
- Si tienes problemas de conexión, revisa tu firewall, permisos de Java y que PostgreSQL esté corriendo.
- El código está abierto para modificaciones y aprendizaje.

---
¡Disfruta explorando libros y autores con Literalura!

Elaborado por: Diego Candamil.






