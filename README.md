# Evaluación 2: Ingeniería de Software
## Back-End para "Mueblería los Muebles Hermanos S.A"

**Autor:** Javier Baeza Toro

**Asignatura:** Ingeniería de Software

**Profesores:** Roberto Anabalón, Gastón Márquez, César Aguilera

---

## 1. Descripción del Proyecto

Este proyecto consiste en el desarrollo de un Back-End (API REST) utilizando **Spring Boot** para gestionar las operaciones de la "Mueblería los Muebles Hermanos S.A". El sistema permite administrar un catálogo de muebles, gestionar variaciones que afectan el precio, realizar cotizaciones y confirmar ventas, asegurando la consistencia del inventario.

El objetivo es aplicar los conocimientos del stack tecnológico del curso, implementando patrones de diseño y asegurando la calidad del código mediante pruebas unitarias con JUnit.

## 2. Tecnologías y Dependencias Utilizadas

Para cumplir con los requisitos, se utilizó el siguiente stack:

* **Java 21:** Lenguaje de programación base.
* **Spring Boot:** Framework principal para la creación de la aplicación.
* **Spring Web:** Para la creación de la API REST y los controladores.
* **Spring Data JPA:** Para la persistencia de datos y la comunicación con la base de datos (Patrón Repository).
* **MySQL Driver:** Conector para la base de datos MySQL.
* **Spring Boot DevTools:** Para el reinicio automático en desarrollo.
* **Maven:** Gestor de dependencias del proyecto.
* **JUnit 5 y Mockito:** Para la realización de pruebas unitarias y mocks.

## 3. Instrucciones de Ejecución

Para ejecutar este proyecto localmente, sigue estos pasos:

### Prerrequisitos
* Tener instalado Java 21.
* Tener un servidor MySQL local que en nuestro caso es XAMPP corriendo en el puerto `3306`.

### Pasos
1.  **Clonar el Repositorio:**
    ```bash
    git clone [https://github.com/JavierBaeza/evaluacion-muebleria.git]
    cd evaluacion-muebleria
    ```

2.  **Configurar Base de Datos:**
    * Abre tu gestor de MySQL.
    * Crea una nueva base de datos vacía con el nombre: `muebleria_db`.
    * **Nota:** No es necesario crear las tablas manualmente, JPA lo hará automáticamente.

3.  **Configurar Variables de Entorno:**
    * Navega a `src/main/resources/application.properties`.
    * Asegúrate de que las credenciales de tu base de datos coincidan con las del archivo:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/muebleria_db
    spring.datasource.username=root
    spring.datasource.password=[Acá debe ir tu contraseña de MySQL, en el caso de que no tengas contraseña, debes dejarla vacía]
    spring.jpa.hibernate.ddl-auto=update
    ```

4.  **Ejecutar la Aplicación:**
    * Abre el proyecto en tu IDE (En mi caso utilice Visual Studio Code).
    * Ejecuta la clase principal: `EvaluacionMuebleriaApplication.java`.
    * La API estará disponible en `http://localhost:8080`.

## 4. Patrones de Diseño Implementados

Se implementaron y explicaron 2+ patrones de diseño, como se solicita:

### Patrón 1: Strategy (Estrategia)
* **Problema:** El sistema necesitaba calcular el precio final de un producto de diferentes maneras. Un mueble "normal" usa su precio base, pero un mueble con "variantes" debe sumar el costo de esos extras.
* **Solución:** Se creó la interfaz `EstrategiaPrecio`. Luego, se implementaron dos estrategias concretas:
    1.  `PrecioNormalStrategy`: Devuelve solo el `precioBase`.
    2.  `PrecioConVariantesStrategy`: Devuelve el `precioBase` más la suma de todos los `precioAdicional` de las variantes seleccionadas.
* **Beneficio:** El `VentaService` decide qué estrategia usar en tiempo de ejecución sin necesidad de `if-else` complejos. Si en el futuro se añade un "precio con descuento", solo se crea una nueva estrategia sin modificar el servicio.

### Patrón 2: Repository (DAO)
* **Problema:** Se necesitaba una forma limpia y estandarizada de acceder a la base de datos (CRUD) sin escribir código SQL repetitivo.
* **Solución:** Se utilizó Spring Data JPA, que implementa este patrón. Creamos interfaces como `MuebleRepository` que extienden de `JpaRepository`.
* **Beneficio:** Abstrae la lógica de acceso a datos. Spring nos "regala" métodos como `save()`, `findById()`, `findAll()`, etc., cumpliendo con la gestión de catálogo.

## 5. Pruebas y Evidencia (JUnit)

Se realizaron pruebas unitarias con JUnit y Mockito para validar la lógica de negocio crítica.

* **`CalculoPrecioTest.java`**: Prueba que el `PrecioConVariantesStrategy` realice la suma matemática correctamente (precio base + variantes).
* **`VentaServiceTest.java`**: Contiene las pruebas más importantes:
    1.  **Venta Exitosa:** Verifica que al realizar una venta, el stock del mueble **disminuye** correctamente.
    2.  **Stock Insuficiente:** Simula una venta donde la cantidad pedida es mayor al stock. Verifica que el sistema lance la excepción `RuntimeException` con el mensaje exacto: **"stock insuficiente"**.

### Captura de Pruebas
![alt text](test.png)

## 6. Endpoints de la API (Uso con Postman)

### Gestión de Catálogo (Muebles)
| Método | URL | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/muebles` | Crea un nuevo mueble.<details><summary>Ver Ejemplo de Body (JSON)</summary>```json{    "nombre": "Silla Gamer Ejecutiva",    "tipo": "Silla",    "precioBase": 150000,    "stock": 20,    "tamano": "Grande",    "material": "Cuero Sintetico",    "estado": "activo"}```</details> |
| `GET` | `/api/muebles` | Lista todos los muebles. |
| `GET` | `/api/muebles/{id}` | Obtiene un mueble por ID. |
| `PUT` | `/api/muebles/{id}` | Actualiza un mueble. (Usa el mismo JSON que el POST). |
| `DELETE` | `/api/muebles/{id}` | **Desactiva** un mueble (Borrado lógico, cambia estado a "inactivo"). |

### Gestión de Variantes
| Método | URL | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/variantes` | Crea una nueva variante (ej: Barniz).<details><summary>Ver Ejemplo de Body (JSON)</summary>```json{    "nombre": "Barniz Premium",    "precioAdicional": 20000}```</details> |

### Cotizaciones y Ventas
| Método | URL | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/ventas/cotizar` | Calcula el precio total de una lista de productos sin comprar. (Usa el mismo JSON que el `comprar`). |
| `POST` | `/api/ventas/comprar` | **Confirma la venta**, calcula el precio y **descuenta el stock**.<details><summary>Ver Ejemplo de Body (JSON)</summary>```json[    {        "muebleId": 1,        "varianteIds": [1],        "cantidad": 2    }]```</details> |