package operaciones;

import Estructuras.ListaTareas;
import modelo.Tarea;

public class OperacionesTareas {

    private ListaTareas lista;

    // Recibe cualquier implementación del TAD
    public OperacionesTareas(ListaTareas lista) {
        this.lista = lista;
    }

    public String getNombreEstructura() {
        return lista.getNombre();
    }

    public void agregar(Tarea tarea) {
        lista.insertarAlFinal(tarea);
    }

    public void agregarAlInicio(Tarea tarea) {
        lista.insertarAlInicio(tarea);
    }

    public boolean agregarEnPosicion(int posicion, Tarea tarea) {
        return lista.insertarEnPosicion(posicion, tarea);
    }

    public void mostrar() {
        if (lista.estaVacia()) {
            System.out.println("No hay tareas.");
            return;
        }
        System.out.println("\n--- LISTA DE TAREAS ---");
        Tarea[] tareas = lista.recorrer();
        for (int i = 0; i < tareas.length; i++) {
            System.out.println((i + 1) + ". " + tareas[i]);
        }
    }

    public int buscar(String descripcion) {
        return lista.buscar(descripcion);
    }

    public boolean completar(int posicion) {
        Tarea tarea = lista.obtener(posicion);
        if (tarea == null) {
            return false;
        }
        tarea.setCompletada(true);
        return true;
    }

    public boolean eliminar(int posicion) {
        return lista.eliminar(posicion);
    }

    public void ordenar() {
        lista.ordenar();
    }

    public Tarea obtener(int posicion) {
        return lista.obtener(posicion);
    }

    public int getCantidad() {
        return lista.getTamanio();
    }
}