package Estructuras;

import modelo.Tarea;

public class ListaEnlazadaSimple implements ListaTareas {

    private NodoTarea cabeza;
    private int tamanio;

    public ListaEnlazadaSimple() {
        cabeza = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Lista enlazada simple";
    }

    @Override
    public boolean estaVacia() {
        return cabeza == null;
    }

    @Override
    public int getTamanio() {
        return tamanio;
    }

    // INSERCIÓN AL INICIO
    @Override
    public void insertarAlInicio(Tarea tarea) {
        NodoTarea nuevo = new NodoTarea(tarea);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        tamanio++;
    }

    // INSERCIÓN AL FINAL
    @Override
    public void insertarAlFinal(Tarea tarea) {
        NodoTarea nuevo = new NodoTarea(tarea);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoTarea actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    // INSERCIÓN EN UNA POSICIÓN
    @Override
    public boolean insertarEnPosicion(int posicion, Tarea tarea) {
        if (posicion < 0 || posicion > tamanio) {
            return false;
        }
        if (posicion == 0) {
            insertarAlInicio(tarea);
            return true;
        }
        NodoTarea anterior = cabeza;
        for (int i = 0; i < posicion - 1; i++) {
            anterior = anterior.getSiguiente();
        }
        NodoTarea nuevo = new NodoTarea(tarea);
        nuevo.setSiguiente(anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        tamanio++;
        return true;
    }

    // ELIMINACIÓN: se busca el predecesor y se omite el nodo
    @Override
    public boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return false;
        }
        if (posicion == 0) {
            cabeza = cabeza.getSiguiente();
        } else {
            NodoTarea anterior = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                anterior = anterior.getSiguiente();
            }
            anterior.setSiguiente(anterior.getSiguiente().getSiguiente());
        }
        tamanio--;
        return true;
    }

    @Override
    public Tarea obtener(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return null;
        }
        NodoTarea actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    // BÚSQUEDA
    @Override
    public int buscar(String descripcion) {
        NodoTarea actual = cabeza;
        int indice = 0;
        while (actual != null) {
            if (actual.getDato().getDescripcion()
                    .equalsIgnoreCase(descripcion)) {
                return indice;
            }
            actual = actual.getSiguiente();
            indice++;
        }
        return -1;
    }

    // RECORRIDO: desde la cabeza hasta null
    @Override
    public Tarea[] recorrer() {
        Tarea[] resultado = new Tarea[tamanio];
        NodoTarea actual = cabeza;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return resultado;
    }

    // ORDENAMIENTO (burbuja intercambiando los datos de los nodos)
    @Override
    public void ordenar() {
        if (tamanio < 2) {
            return;
        }
        for (int i = 0; i < tamanio - 1; i++) {
            NodoTarea actual = cabeza;
            for (int j = 0; j < tamanio - 1 - i; j++) {
                NodoTarea siguiente = actual.getSiguiente();
                if (actual.getDato().getDescripcion().compareToIgnoreCase(
                        siguiente.getDato().getDescripcion()) > 0) {
                    Tarea temp = actual.getDato();
                    actual.setDato(siguiente.getDato());
                    siguiente.setDato(temp);
                }
                actual = siguiente;
            }
        }
    }
}