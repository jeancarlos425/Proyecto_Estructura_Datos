# Sistema de Biblioteca — Estructuras de Datos

Aplicación de consola desarrollada en **Java** (proyecto **Maven**) que gestiona un sistema de biblioteca aplicando distintas estructuras de datos fundamentales.

## Funcionalidades del Menú
1. **Agregar libro** — Registra libros en el catálogo.
2. **Mostrar libros** — Lista los libros almacenados.
3. **Registrar préstamo** — Registra el préstamo de un libro a un usuario.
4. **Mostrar préstamos** — Muestra los préstamos registrados.
5. **Agregar usuario a cola** — Encola un usuario para atención.
6. **Atender usuario (cola)** — Desencola y atiende al siguiente usuario en orden de llegada.
7. **Push pila libros** — Apila un libro en la pila.
8. **Mostrar pila** — Muestra los elementos actuales de la pila.
9. **Cola prioridad (reserva)** — Gestiona reservas según prioridad.
10. **Mostrar Historial (Lista Doble)** — Recorre/muestra el historial mediante una lista doblemente enlazada.
11. **Pasar Siguiente Turno (Circular)** — Avanza al siguiente turno usando una lista circular.
12. **Salir** — Finaliza la ejecución del programa.

## Estructuras de Datos y Organización del Proyecto
* **`Modelo` (`Libro`, `Prestamo`, `Reserva`, `Usuario`):** Entidades principales del dominio de biblioteca.
* **`Arreglos` (`CatalogoLibros`):** Almacenamiento y gestión de libros mediante arreglos.
* **`Colas` (`NodoCola`, `ColaEstatica`, `ColaDinamica`, `ColaPrioridad`):** Manejo de turnos/atención (FIFO) y reservas prioritarias.
* **`Pilas` (`NodoPila`, `PilaEstatica`, `PilaDinamica`):** Operaciones LIFO sobre libros.
* **`Listas` (`NodoSimple`, `ListaSimplePrestamos`, `NodoDoble`, `ListaDobleHistorial`, `NodoCircular`, `ListaCircularTurnos`):** Gestión de préstamos, historial y turnos circulares.
* **`com.mycompany.proyecto_estructura_datos.Proyecto_Estructura_Datos`:** Clase principal con el menú interactivo por consola.

## Requisitos y Ejecución
* **Requisitos:** JDK instalado y proyecto Maven.
* **Ejecución:** Abrir la carpeta del proyecto en VS Code o IDE compatible y ejecutar la clase `Proyecto_Estructura_Datos` (o correr el `.jar` / comando Maven correspondiente).