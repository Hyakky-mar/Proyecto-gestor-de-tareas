package operaciones;

import Estructuras.ArbolBase;
import modelo.Tarea;

/**
 * Operaciones propias de los árboles.
 * Hereda de OperacionesTareas (completar, eliminar, obtener, etc.)
 * y agrega lo que solo tienen los árboles: recorridos, altura, balance y dibujo.
 */
public class OperacionesArbol extends OperacionesTareas {

    private ArbolBase arbol;

    public OperacionesArbol(ArbolBase arbol) {
        super(arbol);
        this.arbol = arbol;
    }

    // Devuelve false si la tarea ya existe (ABB y AVL no aceptan repetidas)
    public boolean agregarTarea(Tarea tarea) {
        return arbol.insertar(tarea);
    }

    public Tarea buscarTarea(String descripcion) {
        return arbol.buscarTarea(descripcion);
    }

    public String getCaminoBusqueda() {
        return arbol.getCaminoBusqueda();
    }

    public int getPasosBusqueda() {
        return arbol.getPasosBusqueda();
    }

    public String getRegistroRotaciones() {
        return arbol.getRegistroRotaciones();
    }

    public int getAltura() {
        return arbol.getAltura();
    }

    public boolean estaBalanceado() {
        return arbol.estaBalanceado();
    }

    public String dibujar() {
        return arbol.dibujar();
    }

    // Muestra las tareas en inorden, numeradas (se usa para elegir una tarea)
    @Override
    public void mostrar() {
        if (arbol.estaVacia()) {
            System.out.println("No hay tareas.");
            return;
        }
        System.out.println("\n--- TAREAS (recorrido inorden) ---");
        Tarea[] tareas = arbol.recorrerInorden();
        for (int i = 0; i < tareas.length; i++) {
            System.out.println((i + 1) + ". " + tareas[i]);
        }
    }

    // Muestra los 3 recorridos del árbol
    public void mostrarRecorridos() {
        if (arbol.estaVacia()) {
            System.out.println("No hay tareas.");
            return;
        }
        System.out.println("\nInorden   (Izq - Raíz - Der): " + unir(arbol.recorrerInorden()));
        System.out.println("Preorden  (Raíz - Izq - Der): " + unir(arbol.recorrerPreorden()));
        System.out.println("Postorden (Izq - Der - Raíz): " + unir(arbol.recorrerPostorden()));
    }

    private String unir(Tarea[] tareas) {
        String texto = "";
        for (int i = 0; i < tareas.length; i++) {
            if (i > 0) texto += ", ";
            texto += tareas[i].getDescripcion();
        }
        return texto;
    }
}
