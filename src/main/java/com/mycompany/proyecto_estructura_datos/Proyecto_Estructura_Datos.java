package com.mycompany.proyecto_estructura_datos;
import java.util.Scanner;
import Arreglos.CatalogoLibros;
import Colas.ColaEstatica;
import Colas.ColaPrioridad;
import Listas.ListaSimplePrestamos;
import Listas.ListaDobleHistorial;  // NUEVO: Importación de lista doble
import Listas.ListaCircularTurnos; // NUEVO: Importación de lista circular
import Modelo.Libro;
import Modelo.Prestamo;
import Modelo.Reserva;
import Modelo.Usuario;
import Pilas.PilaEstatica;

/**
 *
 * @author Yucra
 */
public class Proyecto_Estructura_Datos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CatalogoLibros catalogo = new CatalogoLibros(20);
        ListaSimplePrestamos lista = new ListaSimplePrestamos();
        ColaEstatica cola = new ColaEstatica(20);
        PilaEstatica pila = new PilaEstatica(20);
        ColaPrioridad cp = new ColaPrioridad(20);
        
        // NUEVO: Instanciación de las dos nuevas estructuras
        ListaDobleHistorial historial = new ListaDobleHistorial();
        ListaCircularTurnos turnos = new ListaCircularTurnos();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA BIBLIOTECA =====");
            System.out.println("1. Agregar libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Registrar préstamo");
            System.out.println("4. Mostrar préstamos");
            System.out.println("5. Agregar usuario a cola");
            System.out.println("6. Atender usuario (cola)");
            System.out.println("7. Push pila libros");
            System.out.println("8. Mostrar pila");
            System.out.println("9. Cola prioridad (reserva)");
            System.out.println("10. Mostrar Historial (Lista Doble)");   // NUEVO: Opción agregada
            System.out.println("11. Pasar Siguiente Turno (Circular)"); // NUEVO: Opción agregada
            System.out.println("12. Salir");                             // NUEVO: Cambiado de 10 a 12

            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                // =====================
                case 1:
                    System.out.print("Código: ");
                    String c = sc.nextLine();

                    System.out.print("Título: ");
                    String t = sc.nextLine();

                    System.out.print("Autor: ");
                    String a = sc.nextLine();

                    System.out.print("Año: ");
                    int anio = sc.nextInt();
                    sc.nextLine();

                    catalogo.insertarLibro(new Libro(c, t, a, anio));
                    System.out.println("Libro agregado.");
                    break;

                // =====================
                case 2:
                    catalogo.mostrarLibros();
                    break;

                // =====================
                case 3:
                    System.out.print("Código libro: ");
                    String cod = sc.nextLine();

                    Libro libro = catalogo.buscarLibro(cod);

                    if (libro == null) {
                        System.out.println("Libro no encontrado");
                        break;
                    }

                    System.out.print("Código usuario: ");
                    String cu = sc.nextLine();

                    System.out.print("Nombre usuario: ");
                    String nom = sc.nextLine();

                    Usuario u = new Usuario(cu, nom, "Alumno");

                    Prestamo p = new Prestamo(libro, u, "hoy", "pendiente");

                    lista.insertar(p); // Se guarda en la lista de préstamos activos
                    historial.insertar(p); // ¡NUEVO! Se respalda automáticamente en el historial doble

                    System.out.println("Préstamo registrado");
                    break;
                // =====================
                case 4:
                    lista.mostrar();
                    break;

                // =====================
                case 5:
                    System.out.print("Código usuario: ");
                    String cu2 = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nom2 = sc.nextLine();

                    cola.enqueue(new Usuario(cu2, nom2, "Alumno"));

                    System.out.println("Usuario en cola");
                    break;

                // =====================
                case 6:
                    Usuario atendido = cola.dequeue();

                    if (atendido != null) {
                        System.out.println("Atendido: " + atendido);
                    }
                    break;

                // =====================
                case 7:
                    System.out.print("Código libro: ");
                    String cb = sc.nextLine();

                    Libro lb = catalogo.buscarLibro(cb);

                    if (lb != null) {
                        pila.push(lb);
                        System.out.println("Agregado a pila");
                    }
                    break;

                // =====================
                case 8:
                    pila.mostrar();
                    break;

                // =====================
                case 9:
                    System.out.print("Código libro: ");
                    String cr = sc.nextLine();

                    Libro lbr = catalogo.buscarLibro(cr);

                    if (lbr == null) break;

                    System.out.print("Código usuario: ");
                    String cu3 = sc.nextLine();

                    System.out.print("Nombre usuario: ");
                    String nom3 = sc.nextLine();

                    System.out.print("Prioridad (1-3): ");
                    int pr = sc.nextInt();
                    sc.nextLine();

                    cp.enqueue(new Reserva(lbr, new Usuario(cu3, nom3, "Alumno"), pr));

                    System.out.println("Reserva agregada");
                    break;

                // =====================
                // NUEVO: Métodos de la Lista Doblemente Enlazada
                // =====================
                case 10:
                    System.out.println("\n--- HISTORIAL DE MOVIMIENTOS (De primero a último) ---");
                    if (historial == null) {
                        System.out.println("Historial vacío.");
                    } else {
                        historial.mostrarAdelante(); 
                    }
                    break;


                // =====================
                // NUEVO: Métodos de la Lista Circular
                case 11:
                    System.out.println("\n--- GESTIÓN DE TURNOS ROTATIVOS ---");
                    // NOTA: Si el método de tu clase se llama diferente (ej. siguiente(), avanzar()), cámbialo aquí
                    turnos.mostrar(); 
                    break;

                // =====================
                case 12: // NUEVO: Cambiado de 10 a 12 para cerrar el ciclo correctamente
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 12); // NUEVO: Evaluamos hasta la opción 12

        sc.close();
    }
}
