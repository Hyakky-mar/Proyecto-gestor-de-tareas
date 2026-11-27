package Estructuras;

import modelo.Tarea;

public class NodoTarea {

    private Tarea dato;
    private NodoTarea siguiente;

    public NodoTarea(Tarea dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Tarea getDato() {
        return dato;
    }

    public void setDato(Tarea dato) {
        this.dato = dato;
    }

    public NodoTarea getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoTarea siguiente) {
        this.siguiente = siguiente;
    }
}