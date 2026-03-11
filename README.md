# LiterAlura :books:

Literalura es una aplicación de consola interactiva que conecta a los usuarios con el mundo de la literatura clásica. Permite buscar, registrar y explorar libros y autores de dominio público a través de la API de Gutendex, almacenando la información localmente en una base de datos PostgreSQL. El proyecto está diseñado para ser una referencia educativa y práctica sobre integración de APIs, persistencia de datos y desarrollo moderno en Java con Spring Boot.

## Características principales
- Consulta de libros en línea a través de la API pública de Gutendex ([https://gutendex.com/books](https://gutendex.com/books)). No requiere instalar Gutendex ni crear cuenta.
- Registro automático de libros y autores en una base de datos PostgreSQL local.
- Menú interactivo para:
  - Buscar libros por título y guardarlos
  - Listar libros y autores registrados
  - Consultar autores vivos en un año específico
  - Listar libros por idioma
- Uso de tecnologías modernas: Java 17, Spring Boot 3, JPA, Jackson, HttpClient.

## Arquitectura y tecnologías
- **Lenguaje:** Java 17
- **Framework:** Spring Boot 3
- **Persistencia:** JPA/Hibernate con PostgreSQL
- **Consumo de API:** HttpClient, Jackson para deserialización JSON
- **Testing:** JUnit

## Estructura del proyecto
```
├── src/
│   ├── main/
│   │   ├── java/com/alura/challenge_literalura/
│   │   │   ├── dto/           # Objetos de transferencia de datos
│   │   │   ├── model/         # Entidades y modelos de dominio
│   │   │   ├── principal/     # Lógica principal y menú
│   │   │   ├── repository/    # Interfaces de acceso a datos
│   │   │   └── service/       # Servicios de negocio y utilidades
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/alura/challenge_literalura/
│           └── service/       # Pruebas unitarias
├── pom.xml
└── README.md
```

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

### Configuración rápida de PostgreSQL (ejemplo)
```
CREATE DATABASE literalura;
CREATE USER literalura_user WITH PASSWORD 'tu_contraseña';
GRANT ALL PRIVILEGES ON DATABASE literalura TO literalura_user;
```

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

## Ejemplo de uso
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

## Contribución
¡Las contribuciones son bienvenidas! Puedes abrir issues o pull requests para sugerir mejoras, reportar errores o agregar nuevas funcionalidades.

## Licencia
Este proyecto se distribuye bajo la licencia MIT. Consulta el archivo LICENSE para más detalles.

---
¡Disfruta explorando libros y autores con LiterAlura!

Desarrollado por: Diego Candamil.






