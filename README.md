# Wok Take-Away Manager

Aplicación de consola desarrollada en **Java** para la gestión integral del flujo de pedidos de un restaurante *take-away*. El sistema controla el ciclo de vida completo de cada comanda (creación personalizada, cola de pendientes en cocina, preparación y listados ordenados por precio) implementando arquitectura limpia, patrones de diseño y persistencia híbrida tolerante a fallos.

---

## Funcionalidades principales

* **Creación de pedidos a medida:** Configuración dinámica de platos combinando `Base`, `Ingredient` y `Salsa`, asignando un identificador único auto-incremental (`id`) y añadiéndolo automáticamente a la cola de pendientes.
* **Gestión de flujo en cocina (FIFO):** Extracción del pedido más antiguo de la lista de pendientes (*First-In, First-Out*) para procesarlo y moverlo a la lista de preparados.
* **Consultas y listados:** Visualización de pedidos pendientes, pedidos preparados y un listado global combinado ordenado por precio de menor a mayor.
* **Control de errores y validaciones:** Gestión de entradas por consola y manejo de excepciones personalizadas (`WokNoDisponibleException`).

---

## Arquitectura y Patrones de Diseño

El proyecto desacopla estrictamente el modelo de negocio (`model`), la capa de acceso a datos (`DAO`) y la interfaz de usuario (`WokApp`), aplicando los siguientes patrones:

* **Singleton (`DBConnection`):** Garantiza una única instancia activa de conexión con la base de datos MySQL.
* **Factory (`DAOWokFactory`):** Permite seleccionar e instanciar dinámicamente el sistema de almacenamiento deseado (`TipusDAO`: Base de datos, Fichero o Híbrido).
* **DAO (`DAOWok`):** Interfaz común implementada por `DAOWokBBDD`, `DAOWokFile` y `DAOWokHybrid`.

### Persistencia Híbrida y Recuperación ante Fallos (`DAOWokHybrid`)
El sistema replica todas las operaciones simultáneamente en **MySQL** y en **ficheros de texto planos** (`pendents.txt` y `preparats.txt`). Además, monitoriza la disponibilidad de ambos repositorios en tiempo real: si uno de los sistemas sufre una caída y vuelve a estar operativo, el sistema **restaura y sincroniza automáticamente los datos** desde el soporte principal para evitar pérdida de información.

---

## Calidad del Código y Testing

* **Documentación Javadoc:** Clases y métodos documentados siguiendo el estándar oficial.
* **Tests Unitaris (JUnit):** Pruebas unitarias en `WokTest` que validan la lógica crítica del modelo, como el cálculo de precios y el proceso de servir pedidos.

---

## Tecnologías utilizadas

* **Lenguaje:** Java (POO avanzada, colecciones y excepciones)
* **Base de datos:** MySQL 9.5 (`mysql-connector-j-9.5.0`)
* **Infraestructura:** Docker & Docker Compose (`compose.yml`)
* **Testing:** JUnit

---

## Instalación y ejecución

### 1. Levantar la base de datos con Docker
Asegúrate de tener Docker en ejecución y lanza el contenedor de MySQL:
```bash
docker-compose up -d
```
*(El esquema inicial de tablas se encuentra en `src/wok.sql`)*.

### 2. Ejecutar la aplicación
1. Clona este repositorio:
   ```bash
   git clone https://github.com
   ```
2. Abre el proyecto en **IntelliJ IDEA** y verifica que `mysql-connector-j-9.5.0.jar` esté añadido en las librerías del proyecto.
3. Ejecuta la clase principal `src/WokApp.java` para iniciar el menú interactivo.

---

## Estructura del proyecto

```text
├── src/
│   ├── DAO/            # Interfaz DAOWok, implementaciones (BBDD, File, Hybrid) y Factory
│   ├── model/          # Entidades (Wok, Base, Ingredient, Salsa, LLista) y excepciones
│   ├── test/model/     # Tests unitarios con JUnit (WokTest)
│   ├── wok.sql         # Script SQL de creación de tablas
│   └── WokApp.java     # Punto de entrada y menú interactiu de consola
├── compose.yml         # Configuración del contenedor MySQL en Docker
├── pendents.txt        # Registro en fichero de pedidos pendientes
└── preparats.txt       # Registro en fichero de pedidos preparados
```

