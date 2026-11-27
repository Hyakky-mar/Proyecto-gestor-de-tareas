package principal;

import Estructuras.ListaCircularDoble;
import Estructuras.ListaCircularSimple;
import Estructuras.ListaDoblementeEnlazada;
import Estructuras.ListaEnlazadaSimple;
import Estructuras.ListaTareas;
import java.util.Scanner;

import modelo.Tarea;
import operaciones.OperacionesTareas;

public class GestorTareas {

    // Lee un entero de forma segura (evita que el programa se caiga con texto)
    private static int leerEntero(Scanner scanner) {
        while (true) {
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ELECCIÓN DE LA ESTRUCTURA (todas implementan el TAD ListaTareas)
        System.out.println("   ELIJA LA ESTRUCTURA DE DATOS");
        System.out.println("1. Lista enlazada simple");
        System.out.println("2. Lista doblemente enlazada");
        System.out.println("3. Lista circular simple");
        System.out.println("4. Lista circular doble");
        System.out.print("Seleccione una opción: ");

        int eleccion = leerEntero(scanner);
        ListaTareas lista;

        switch (eleccion) {
            case 2:
                lista = new ListaDoblementeEnlazada();
                break;
            case 3:
                lista = new ListaCircularSimple();
                break;
            case 4:
                lista = new ListaCircularDoble();
                break;
            default:
                lista = new ListaEnlazadaSimple();
        }

        OperacionesTareas gestor = new OperacionesTareas(lista);

        System.out.println("\nTrabajando con: " + gestor.getNombreEstructura());

        int opcion;

        do {
            System.out.println("\n       GESTOR DE TAREAS");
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
            System.out.println("11. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero(scanner);

            switch (opcion) {

                // 1. AGREGAR AL FINAL
                case 1: {
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String descripcion = scanner.nextLine();

                    if (descripcion.trim().isEmpty()) {
                        System.out.println("La descripción no puede estar vacía.");
                        break;
                    }
                    gestor.agregar(new Tarea(descripcion));
                    System.out.println("¡Tarea agregada al final!");
                    break;
                }

                // 2. AGREGAR AL INICIO
                case 2: {
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String descripcion = scanner.nextLine();

                    if (descripcion.trim().isEmpty()) {
                        System.out.println("La descripción no puede estar vacía.");
                        break;
                    }
                    gestor.agregarAlInicio(new Tarea(descripcion));
                    System.out.println("¡Tarea agregada al inicio!");
                    break;
                }

                // 3. AGREGAR EN UNA POSICIÓN
                case 3: {
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String descripcion = scanner.nextLine();

                    if (descripcion.trim().isEmpty()) {
                        System.out.println("La descripción no puede estar vacía.");
                        break;
                    }
                    System.out.print("Ingrese la posición (1 a "
                            + (gestor.getCantidad() + 1) + "): ");
                    int pos = leerEntero(scanner);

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
                        System.out.println("Tarea encontrada en la posición "
                                + (posicion + 1));
                    } else {
                        System.out.println("Tarea no encontrada.");
                    }
                    break;
                }

                // 6. COMPLETAR
                case 6:
                    gestor.mostrar();

                    if (gestor.getCantidad() > 0) {
                        System.out.print("Ingrese el número de tarea: ");
                        int numero = leerEntero(scanner);

                        if (gestor.completar(numero - 1)) {
                            System.out.println("¡Tarea completada!");
                        } else {
                            System.out.println("Número de tarea inválido.");
                        }
                    }
                    break;

                // 7. ELIMINAR
                case 7:
                    gestor.mostrar();

                    if (gestor.getCantidad() > 0) {
                        System.out.print("Ingrese el número de tarea a eliminar: ");
                        int numeroEliminar = leerEntero(scanner);

                        if (gestor.eliminar(numeroEliminar - 1)) {
                            System.out.println("¡Tarea eliminada!");
                        } else {
                            System.out.println("Número de tarea inválido.");
                        }
                    }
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
                    if (gestor.getCantidad() == 0) {
                        System.out.println("No hay información para mostrar.");
                        break;
                    }

                    System.out.println("\n INFORMACIÓN DE TAREAS ");
                    System.out.printf("%-10s %-30s %-15s%n",
                            "N°", "DESCRIPCIÓN", "ESTADO");
                    System.out.println(
                            "--------------------------------------------------");

                    for (int i = 0; i < gestor.getCantidad(); i++) {
                        Tarea t = gestor.obtener(i);
                        System.out.printf("%-10d %-30s %-15s%n",
                                i + 1,
                                t.getDescripcion(),
                                t.isCompletada() ? "Completada" : "Pendiente");
                    }
                    break;

                // 10. ALMACENAMIENTO
                case 10:
                    System.out.println("\n ALMACENAMIENTO EN MEMORIA ");
                    System.out.println("Estructura: " + gestor.getNombreEstructura());
                    System.out.println("Tareas almacenadas: " + gestor.getCantidad());
                    break;

                // 11. SALIR
                case 11:
                    System.out.println("Saliendo del gestor...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 11);

        scanner.close();
    }
}