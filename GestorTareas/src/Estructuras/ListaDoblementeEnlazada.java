/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructuras;

/**
 *
 * @author ttito
 */
import modelo.Tarea;

public class ListaDoblementeEnlazada implements ListaTareas {

    private NodoDoble cabeza;
    private NodoDoble cola;
    private int tamanio;

    public ListaDoblementeEnlazada() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Lista doblemente enlazada";
    }

    @Override
    public boolean estaVacia() {
        return cabeza == null;
    }

    @Override
    public int getTamanio() {
        return tamanio;
    }

    // Devuelve el nodo en la posición indicada (se asume válida)
    private NodoDoble nodoEn(int posicion) {
        NodoDoble actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual;
    }

    @Override
    public void insertarAlInicio(Tarea tarea) {
        NodoDoble nuevo = new NodoDoble(tarea);
        nuevo.setSiguiente(cabeza);
        if (cabeza != null) {
            cabeza.setAnterior(nuevo);
        } else {
            cola = nuevo;
        }
        cabeza = nuevo;
        tamanio++;
    }

    @Override
    public void insertarAlFinal(Tarea tarea) {
        NodoDoble nuevo = new NodoDoble(tarea);
        nuevo.setAnterior(cola);
        if (cola != null) {
            cola.setSiguiente(nuevo);
        } else {
            cabeza = nuevo;
        }
        cola = nuevo;
        tamanio++;
    }

    // Se actualizan el puntero siguiente y el anterior de los nodos adyacentes
    @Override
    public boolean insertarEnPosicion(int posicion, Tarea tarea) {
        if (posicion < 0 || posicion > tamanio) {
            return false;
        }
        if (posicion == 0) {
            insertarAlInicio(tarea);
        } else if (posicion == tamanio) {
            insertarAlFinal(tarea);
        } else {
            NodoDoble actual = nodoEn(posicion);
            NodoDoble anterior = actual.getAnterior();
            NodoDoble nuevo = new NodoDoble(tarea);
            nuevo.setAnterior(anterior);
            nuevo.setSiguiente(actual);
            anterior.setSiguiente(nuevo);
            actual.setAnterior(nuevo);
            tamanio++;
        }
        return true;
    }

    // Se ajustan ambos punteros de los nodos adyacentes
    @Override
    public boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return false;
        }
        NodoDoble nodo = nodoEn(posicion);
        if (nodo.getAnterior() != null) {
            nodo.getAnterior().setSiguiente(nodo.getSiguiente());
        } else {
            cabeza = nodo.getSiguiente();
        }
        if (nodo.getSiguiente() != null) {
            nodo.getSiguiente().setAnterior(nodo.getAnterior());
        } else {
            cola = nodo.getAnterior();
        }
        tamanio--;
        return true;
    }

    @Override
    public Tarea obtener(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return null;
        }
        return nodoEn(posicion).getDato();
    }

    @Override
    public int buscar(String descripcion) {
        NodoDoble actual = cabeza;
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

    @Override
    public Tarea[] recorrer() {
        Tarea[] resultado = new Tarea[tamanio];
        NodoDoble actual = cabeza;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return resultado;
    }

    @Override
    public void ordenar() {
        if (tamanio < 2) {
            return;
        }
        for (int i = 0; i < tamanio - 1; i++) {
            NodoDoble actual = cabeza;
            for (int j = 0; j < tamanio - 1 - i; j++) {
                NodoDoble siguiente = actual.getSiguiente();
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