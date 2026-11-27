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
 * Lista circular doblemente enlazada: el siguiente del último es la cabeza
 * y el anterior de la cabeza es el último.
 * Los recorridos usan el tamaño para evitar un bucle infinito.
 */
public class ListaCircularDoble implements ListaTareas {

    private NodoDoble cabeza;
    private int tamanio;

    public ListaCircularDoble() {
        cabeza = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Lista circular doble";
    }

    @Override
    public boolean estaVacia() {
        return cabeza == null;
    }

    @Override
    public int getTamanio() {
        return tamanio;
    }

    private NodoDoble nodoEn(int posicion) {
        NodoDoble actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual;
    }

    // Enlaza "nuevo" justo antes de "referencia" (lista no vacía)
    private void enlazarAntesDe(NodoDoble referencia, NodoDoble nuevo) {
        NodoDoble anterior = referencia.getAnterior();
        nuevo.setAnterior(anterior);
        nuevo.setSiguiente(referencia);
        anterior.setSiguiente(nuevo);
        referencia.setAnterior(nuevo);
    }

    private NodoDoble crearPrimerNodo(Tarea tarea) {
        NodoDoble nuevo = new NodoDoble(tarea);
        nuevo.setSiguiente(nuevo);
        nuevo.setAnterior(nuevo);
        cabeza = nuevo;
        tamanio++;
        return nuevo;
    }

    @Override
    public void insertarAlInicio(Tarea tarea) {
        if (cabeza == null) {
            crearPrimerNodo(tarea);
            return;
        }
        NodoDoble nuevo = new NodoDoble(tarea);
        enlazarAntesDe(cabeza, nuevo);
        cabeza = nuevo;
        tamanio++;
    }

    @Override
    public void insertarAlFinal(Tarea tarea) {
        if (cabeza == null) {
            crearPrimerNodo(tarea);
            return;
        }
        NodoDoble nuevo = new NodoDoble(tarea);
        enlazarAntesDe(cabeza, nuevo); // antes de la cabeza = al final
        tamanio++;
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
            NodoDoble nuevo = new NodoDoble(tarea);
            enlazarAntesDe(nodoEn(posicion), nuevo);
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
            cabeza = null;
        } else {
            NodoDoble nodo = nodoEn(posicion);
            nodo.getAnterior().setSiguiente(nodo.getSiguiente());
            nodo.getSiguiente().setAnterior(nodo.getAnterior());
            if (nodo == cabeza) {
                cabeza = nodo.getSiguiente();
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
        NodoDoble actual = cabeza;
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
        NodoDoble actual = cabeza;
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