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

/**
 * Lista circular simple: el último nodo apunta al primero.
 * Se guarda solo el puntero al último; el primero es ultimo.getSiguiente().
 * Todos los recorridos usan el tamaño para evitar un bucle infinito.
 */
public class ListaCircularSimple implements ListaTareas {

    private NodoTarea ultimo;
    private int tamanio;

    public ListaCircularSimple() {
        ultimo = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Lista circular simple";
    }

    @Override
    public boolean estaVacia() {
        return ultimo == null;
    }

    @Override
    public int getTamanio() {
        return tamanio;
    }

    private NodoTarea nodoEn(int posicion) {
        NodoTarea actual = ultimo.getSiguiente();
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual;
    }

    @Override
    public void insertarAlInicio(Tarea tarea) {
        NodoTarea nuevo = new NodoTarea(tarea);
        if (ultimo == null) {
            nuevo.setSiguiente(nuevo);
            ultimo = nuevo;
        } else {
            nuevo.setSiguiente(ultimo.getSiguiente());
            ultimo.setSiguiente(nuevo);
        }
        tamanio++;
    }

    @Override
    public void insertarAlFinal(Tarea tarea) {
        insertarAlInicio(tarea);
        ultimo = ultimo.getSiguiente(); // el nuevo nodo pasa a ser el último
    }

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
            NodoTarea anterior = nodoEn(posicion - 1);
            NodoTarea nuevo = new NodoTarea(tarea);
            nuevo.setSiguiente(anterior.getSiguiente());
            anterior.setSiguiente(nuevo);
            tamanio++;
        }
        return true;
    }

    @Override
    public boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return false;
        }
        if (tamanio == 1) {
            ultimo = null;
        } else {
            NodoTarea anterior = (posicion == 0) ? ultimo : nodoEn(posicion - 1);
            NodoTarea eliminado = anterior.getSiguiente();
            anterior.setSiguiente(eliminado.getSiguiente());
            if (eliminado == ultimo) {
                ultimo = anterior;
            }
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
        if (ultimo == null) {
            return -1;
        }
        NodoTarea actual = ultimo.getSiguiente();
        for (int i = 0; i < tamanio; i++) {
            if (actual.getDato().getDescripcion()
                    .equalsIgnoreCase(descripcion)) {
                return i;
            }
            actual = actual.getSiguiente();
        }
        return -1;
    }

    @Override
    public Tarea[] recorrer() {
        Tarea[] resultado = new Tarea[tamanio];
        if (ultimo == null) {
            return resultado;
        }
        NodoTarea actual = ultimo.getSiguiente();
        for (int i = 0; i < tamanio; i++) {
            resultado[i] = actual.getDato();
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
            NodoTarea actual = ultimo.getSiguiente();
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