package Estructuras;

import modelo.Tarea;

/**
 * ÁRBOL BINARIO GENERAL
 *
 * Cada nodo tiene como máximo 2 hijos, pero NO sigue ningún orden.
 * Las tareas se insertan por niveles (de izquierda a derecha), llenando
 * el primer espacio libre. Así el árbol siempre queda "completo".
 *
 * Como no hay orden, para buscar hay que revisar TODOS los nodos.
 */
public class ArbolBinario extends ArbolBase {

    public ArbolBinario() {
        raiz = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Árbol binario";
    }

    // INSERCIÓN POR NIVELES usando una cola auxiliar
    @Override
    public boolean insertar(Tarea tarea) {
        NodoArbol nuevo = new NodoArbol(tarea);
        if (raiz == null) {
            raiz = nuevo;
            tamanio++;
            return true;
        }
        NodoArbol[] cola = new NodoArbol[tamanio + 1];
        int frente = 0, fin = 0;
        cola[fin++] = raiz;

        while (frente < fin) {
            NodoArbol actual = cola[frente++];

            if (actual.getIzquierdo() == null) {
                actual.setIzquierdo(nuevo);
                tamanio++;
                return true;
            }
            cola[fin++] = actual.getIzquierdo();

            if (actual.getDerecho() == null) {
                actual.setDerecho(nuevo);
                tamanio++;
                return true;
            }
            cola[fin++] = actual.getDerecho();
        }
        return false;
    }

    // BÚSQUEDA: como no hay orden, revisa la raíz, luego todo el lado
    // izquierdo y, si no la encontró, todo el lado derecho
    @Override
    public Tarea buscarTarea(String descripcion) {
        reiniciarBusqueda();
        NodoArbol encontrado = buscarRec(raiz, descripcion);
        return (encontrado == null) ? null : encontrado.getDato();
    }

    private NodoArbol buscarRec(NodoArbol nodo, String descripcion) {
        if (nodo == null) return null;
        registrarPaso(nodo);
        if (nodo.getDato().getDescripcion().equalsIgnoreCase(descripcion)) {
            return nodo;
        }
        NodoArbol enIzquierda = buscarRec(nodo.getIzquierdo(), descripcion);
        if (enIzquierda != null) return enIzquierda;
        return buscarRec(nodo.getDerecho(), descripcion);
    }

    // ELIMINACIÓN: vuelve a construir el árbol con las tareas restantes
    // para que siga completo por niveles
    @Override
    public boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return false;
        }
        Tarea[] actuales = recorrer();
        raiz = null;
        tamanio = 0;
        for (int i = 0; i < actuales.length; i++) {
            if (i != posicion) {
                insertar(actuales[i]);
            }
        }
        return true;
    }

    // ORDENAMIENTO: ordena las tareas con burbuja y las vuelve a colocar
    // en los nodos siguiendo el recorrido inorden
    @Override
    public void ordenar() {
        if (tamanio < 2) return;
        Tarea[] arreglo = recorrer();
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j].getDescripcion().compareToIgnoreCase(
                        arreglo[j + 1].getDescripcion()) > 0) {
                    Tarea temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
        asignarInOrden(raiz, arreglo, new int[]{0});
    }

    private void asignarInOrden(NodoArbol nodo, Tarea[] arreglo, int[] idx) {
        if (nodo == null) return;
        asignarInOrden(nodo.getIzquierdo(), arreglo, idx);
        nodo.setDato(arreglo[idx[0]++]);
        asignarInOrden(nodo.getDerecho(), arreglo, idx);
    }
}
