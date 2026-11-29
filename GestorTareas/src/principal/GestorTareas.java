package principal;

import Estructuras.ArbolAVL;
import Estructuras.ArbolBase;
import Estructuras.ArbolBinario;
import Estructuras.ArbolBinarioBusqueda;
import Estructuras.ListaCircularDoble;
import Estructuras.ListaCircularSimple;
import Estructuras.ListaDoblementeEnlazada;
import Estructuras.ListaEnlazadaSimple;
import Estructuras.ListaTareas;
import java.util.Scanner;

import modelo.Tarea;
import operaciones.OperacionesArbol;
import operaciones.OperacionesTareas;

/**
 * Clase principal: menú por consola organizado en 3 niveles
 *
 *   1) Menú principal  -> Listas enlazadas | Árboles binarios
 *   2) Elegir la estructura (ej: Lista doble, Árbol AVL)
 *   3) Operaciones de esa estructura
 *
 * Cada estructura se crea UNA sola vez, así que al volver al menú
 * las tareas no se pierden (sirve para comparar estructuras).
 */
public class GestorTareas {

    private static Scanner scanner = new Scanner(System.in);

    // Las 4 listas (semanas anteriores)
    private static ListaTareas[] listas = {
        new ListaEnlazadaSimple(),
        new ListaDoblementeEnlazada(),
        new ListaCircularSimple(),
        new ListaCircularDoble()
    };

    // Los 3 árboles (semanas 16 y 17)
    private static ArbolBase[] arboles = {
        new ArbolBinario(),
        new ArbolBinarioBusqueda(),
        new ArbolAVL()
    };

    // =====================================================================
    // NIVEL 1: MENÚ PRINCIPAL
    // =====================================================================
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n==============================");
            System.out.println("       GESTOR DE TAREAS");
            System.out.println("==============================");
            System.out.println("1. Listas enlazadas");
            System.out.println("2. Árboles binarios");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuListas();
                    break;
                case 2:
                    menuArboles();
                    break;
                case 3:
                    System.out.println("Saliendo del gestor...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 3);

        scanner.close();
    }

    // =====================================================================
    // NIVEL 2: ELEGIR LA ESTRUCTURA
    // =====================================================================
    private static void menuListas() {
        System.out.println("\n--- LISTAS ENLAZADAS ---");
        System.out.println("1. Lista enlazada simple");
        System.out.println("2. Lista doblemente enlazada");
        System.out.println("3. Lista circular simple");
        System.out.println("4. Lista circular doble");
        System.out.println("5. Volver");
        System.out.print("Seleccione una opción: ");
        int eleccion = leerEntero();

        if (eleccion >= 1 && eleccion <= 4) {
            operacionesLista(listas[eleccion - 1]);
        } else if (eleccion != 5) {
            System.out.println("Opción no válida.");
        }
    }

    private static void menuArboles() {
        System.out.println("\n--- ÁRBOLES BINARIOS ---");
        System.out.println("1. Árbol binario");
        System.out.println("2. Árbol binario de búsqueda (ABB)");
        System.out.println("3. Árbol AVL");
        System.out.println("4. Volver");
        System.out.print("Seleccione una opción: ");
        int eleccion = leerEntero();

        if (eleccion >= 1 && eleccion <= 3) {
            operacionesArbol(arboles[eleccion - 1]);
        } else if (eleccion != 4) {
            System.out.println("Opción no válida.");
        }
    }

    // =====================================================================
    // NIVEL 3A: OPERACIONES DE LAS LISTAS
    // =====================================================================
    private static void operacionesLista(ListaTareas lista) {
        OperacionesTareas gestor = new OperacionesTareas(lista);
        int opcion;

        do {
            System.out.println("\n--- " + gestor.getNombreEstructura().toUpperCase() + " ---");
            System.out.println("1. Agregar tarea al final");
            System.out.println("2. Agregar tarea al inicio");
            System.out.println("3. Agregar tarea en una posición");
            System.out.println("4. Mostrar tareas");
            System.out.println("5. Buscar tarea");
            System.out.println("6. Completar tarea");
            System.out.println("7. Eliminar tarea");
            System.out.println("8. Ordenar tareas");
            System.out.println("9. Mostrar información en tabla");
            System.out.println("10. Mostrar almacenamiento");
            System.out.println("11. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero();

            switch (opcion) {

                // 1. AGREGAR AL FINAL
                case 1: {
                    String descripcion = pedirDescripcion();
                    if (descripcion == null) break;
                    gestor.agregar(new Tarea(descripcion));
                    System.out.println("¡Tarea agregada al final!");
                    break;
                }

                // 2. AGREGAR AL INICIO
                case 2: {
                    String descripcion = pedirDescripcion();
                    if (descripcion == null) break;
                    gestor.agregarAlInicio(new Tarea(descripcion));
                    System.out.println("¡Tarea agregada al inicio!");
                    break;
                }

                // 3. AGREGAR EN UNA POSICIÓN
                case 3: {
                    String descripcion = pedirDescripcion();
                    if (descripcion == null) break;
                    System.out.print("Ingrese la posición (1 a "
                            + (gestor.getCantidad() + 1) + "): ");
                    int pos = leerEntero();

                    if (gestor.agregarEnPosicion(pos - 1, new Tarea(descripcion))) {
                        System.out.println("¡Tarea agregada en la posición " + pos + "!");
                    } else {
                        System.out.println("Posición inválida.");
                    }
                    break;
                }

                // 4. MOSTRAR
                case 4:
                    gestor.mostrar();
                    break;

                // 5. BUSCAR
                case 5: {
                    System.out.print("Ingrese la tarea que desea buscar: ");
                    String busqueda = scanner.nextLine();
                    int posicion = gestor.buscar(busqueda);

                    if (posicion != -1) {
                        System.out.println("Tarea encontrada en la posición " + (posicion + 1));
                    } else {
                        System.out.println("Tarea no encontrada.");
                    }
                    break;
                }

                // 6. COMPLETAR
                case 6:
                    completarTarea(gestor);
                    break;

                // 7. ELIMINAR
                case 7:
                    eliminarTarea(gestor);
                    break;

                // 8. ORDENAR
                case 8:
                    if (gestor.getCantidad() < 2) {
                        System.out.println("No hay suficientes tareas para ordenar.");
                    } else {
                        gestor.ordenar();
                        System.out.println("¡Tareas ordenadas alfabéticamente!");
                        gestor.mostrar();
                    }
                    break;

                // 9. TABLA DE INFORMACIÓN
                case 9:
                    mostrarTabla(gestor);
                    break;

                // 10. ALMACENAMIENTO
                case 10:
                    System.out.println("\n ALMACENAMIENTO EN MEMORIA ");
                    System.out.println("Estructura: " + gestor.getNombreEstructura());
                    System.out.println("Tareas almacenadas: " + gestor.getCantidad());
                    break;

                // 11. VOLVER
                case 11:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 11);
    }

    // =====================================================================
    // NIVEL 3B: OPERACIONES DE LOS ÁRBOLES
    // (no tiene "agregar al inicio/en posición" ni "ordenar" porque el
    //  árbol decide dónde va cada tarea)
    // =====================================================================
    private static void operacionesArbol(ArbolBase arbol) {
        OperacionesArbol gestor = new OperacionesArbol(arbol);
        int opcion;

        do {
            System.out.println("\n--- " + gestor.getNombreEstructura().toUpperCase() + " ---");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Buscar tarea");
            System.out.println("4. Completar tarea");
            System.out.println("5. Eliminar tarea");
            System.out.println("6. Mostrar recorridos (inorden, preorden, postorden)");
            System.out.println("7. Ver estructura del árbol (altura y factor de balance)");
            System.out.println("8. Mostrar información en tabla");
            System.out.println("9. Mostrar almacenamiento");
            System.out.println("10. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero();

            switch (opcion) {

                // 1. AGREGAR
                case 1: {
                    String descripcion = pedirDescripcion();
                    if (descripcion == null) break;

                    if (gestor.agregarTarea(new Tarea(descripcion))) {
                        System.out.println("¡Tarea agregada!");
                        mostrarRotaciones(gestor);
                    } else {
                        System.out.println("Esa tarea ya existe (el árbol no acepta repetidas).");
                    }
                    break;
                }

                // 2. MOSTRAR
                case 2:
                    gestor.mostrar();
                    break;

                // 3. BUSCAR (muestra el camino recorrido dentro del árbol)
                case 3: {
                    System.out.print("Ingrese la tarea que desea buscar: ");
                    String busqueda = scanner.nextLine();
                    Tarea encontrada = gestor.buscarTarea(busqueda);

                    if (encontrada != null) {
                        System.out.println("Tarea encontrada: " + encontrada);
                    } else {
                        System.out.println("Tarea no encontrada.");
                    }
                    if (gestor.getPasosBusqueda() > 0) {
                        System.out.println("Camino recorrido: " + gestor.getCaminoBusqueda());
                        System.out.println("Nodos visitados: " + gestor.getPasosBusqueda()
                                + " de " + gestor.getCantidad());
                    }
                    break;
                }

                // 4. COMPLETAR
                case 4:
                    completarTarea(gestor);
                    break;

                // 5. ELIMINAR
                case 5:
                    if (eliminarTarea(gestor)) {
                        mostrarRotaciones(gestor);
                    }
                    break;

                // 6. RECORRIDOS
                case 6:
                    gestor.mostrarRecorridos();
                    break;

                // 7. ESTRUCTURA DEL ÁRBOL
                case 7:
                    System.out.println("\n" + gestor.dibujar());
                    System.out.println("h = altura del nodo | FB = altura izq - altura der");
                    break;

                // 8. TABLA DE INFORMACIÓN
                case 8:
                    mostrarTabla(gestor);
                    break;

                // 9. ALMACENAMIENTO
                case 9:
                    System.out.println("\n ALMACENAMIENTO EN MEMORIA ");
                    System.out.println("Estructura: " + gestor.getNombreEstructura());
                    System.out.println("Tareas almacenadas (nodos): " + gestor.getCantidad());
                    System.out.println("Altura del árbol: " + gestor.getAltura());
                    System.out.println("¿Está balanceado?: " + (gestor.estaBalanceado() ? "Sí" : "No"));
                    break;

                // 10. VOLVER
                case 10:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 10);
    }

    // =====================================================================
    // MÉTODOS DE APOYO (los usan las listas y los árboles)
    // =====================================================================

    // Lee un entero de forma segura (evita que el programa se caiga con texto)
    private static int leerEntero() {
        while (true) {
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }

    // Pide la descripción; devuelve null si está vacía
    private static String pedirDescripcion() {
        System.out.print("Ingrese la descripción de la tarea: ");
        String descripcion = scanner.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return null;
        }
        return descripcion;
    }

    private static void completarTarea(OperacionesTareas gestor) {
        gestor.mostrar();
        if (gestor.getCantidad() == 0) return;

        System.out.print("Ingrese el número de tarea: ");
        int numero = leerEntero();
        if (gestor.completar(numero - 1)) {
            System.out.println("¡Tarea completada!");
        } else {
            System.out.println("Número de tarea inválido.");
        }
    }

    private static boolean eliminarTarea(OperacionesTareas gestor) {
        gestor.mostrar();
        if (gestor.getCantidad() == 0) return false;

        System.out.print("Ingrese el número de tarea a eliminar: ");
        int numero = leerEntero();
        if (gestor.eliminar(numero - 1)) {
            System.out.println("¡Tarea eliminada!");
            return true;
        }
        System.out.println("Número de tarea inválido.");
        return false;
    }

    private static void mostrarTabla(OperacionesTareas gestor) {
        if (gestor.getCantidad() == 0) {
            System.out.println("No hay información para mostrar.");
            return;
        }
        System.out.println("\n INFORMACIÓN DE TAREAS ");
        System.out.printf("%-10s %-30s %-15s%n", "N°", "DESCRIPCIÓN", "ESTADO");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < gestor.getCantidad(); i++) {
            Tarea t = gestor.obtener(i);
            System.out.printf("%-10d %-30s %-15s%n",
                    i + 1,
                    t.getDescripcion(),
                    t.isCompletada() ? "Completada" : "Pendiente");
        }
    }

    // Solo el AVL hace rotaciones; si hubo alguna, se muestra
    private static void mostrarRotaciones(OperacionesArbol gestor) {
        String rotaciones = gestor.getRegistroRotaciones();
        if (!rotaciones.isEmpty()) {
            System.out.println("El árbol se desbalanceó y se corrigió con:");
            System.out.println(rotaciones);
        }
    }
}
