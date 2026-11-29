package Estructuras;

import modelo.Tarea;

/**
 * ÁRBOL BINARIO DE BÚSQUEDA (ABB) - Semana 16
 *
 * Regla del ABB (se compara la descripción en orden alfabético):
 *   - En el subárbol IZQUIERDO van las tareas MENORES que el nodo.
 *   - En el subárbol DERECHO van las tareas MAYORES que el nodo.
 *   - No se permiten tareas repetidas.
 *
 * Gracias a esta regla, al buscar solo se baja por UN camino del árbol
 * (no hay que revisar todos los nodos como en una lista).
 */
public class ArbolBinarioBusqueda extends ArbolBase {

    public ArbolBinarioBusqueda() {
        raiz = null;
        tamanio = 0;
    }

    @Override
    public String getNombre() {
        return "Árbol binario de búsqueda (ABB)";
    }

    // Compara una descripción con la del nodo:
    // negativo = va a la izquierda, 0 = es igual, positivo = va a la derecha
    protected int comparar(String descripcion, NodoArbol nodo) {
        return descripcion.compareToIgnoreCase(nodo.getDato().getDescripcion());
    }

    // =====================================================================
    // INSERCIÓN
    //   si nodo es nulo -> se crea el nuevo nodo
    //   si valor < nodo -> insertar en el izquierdo
    //   si valor > nodo -> insertar en el derecho
    // =====================================================================
    @Override
    public boolean insertar(Tarea tarea) {
        if (buscarTarea(tarea.getDescripcion()) != null) {
            return false; // ya existe: no se permiten duplicados
        }
        raiz = insertarRec(raiz, tarea);
        tamanio++;
        return true;
    }

    protected NodoArbol insertarRec(NodoArbol nodo, Tarea tarea) {
        if (nodo == null) {
            return new NodoArbol(tarea);
        }
        if (comparar(tarea.getDescripcion(), nodo) < 0) {
            nodo.setIzquierdo(insertarRec(nodo.getIzquierdo(), tarea));
        } else {
            nodo.setDerecho(insertarRec(nodo.getDerecho(), tarea));
        }
        return balancear(nodo);
    }

    // En el ABB NO se balancea: devuelve el nodo tal cual.
    // El árbol AVL sobrescribe este método para hacer las rotaciones.
    protected NodoArbol balancear(NodoArbol nodo) {
        return nodo;
    }

    // =====================================================================
    // BÚSQUEDA
    //   si nodo es nulo o nodo == valor -> retornar nodo
    //   si valor < nodo -> buscar en el izquierdo
    //   si no           -> buscar en el derecho
    // =====================================================================
    @Override
    public Tarea buscarTarea(String descripcion) {
        reiniciarBusqueda();
        NodoArbol encontrado = buscarRec(raiz, descripcion);
        return (encontrado == null) ? null : encontrado.getDato();
    }

    private NodoArbol buscarRec(NodoArbol nodo, String descripcion) {
        if (nodo == null) {
            return null;
        }
        registrarPaso(nodo);
        int cmp = comparar(descripcion, nodo);
        if (cmp == 0) {
            return nodo;
        }
        if (cmp < 0) {
            return buscarRec(nodo.getIzquierdo(), descripcion);
        }
        return buscarRec(nodo.getDerecho(), descripcion);
    }

    // =====================================================================
    // ELIMINACIÓN (3 casos)
    //   Caso 1: nodo hoja        -> se elimina directamente
    //   Caso 2: un solo hijo     -> se reemplaza por su hijo
    //   Caso 3: dos hijos        -> se reemplaza por su SUCESOR
    //                               (el mínimo del subárbol derecho)
    // =====================================================================
    @Override
    public boolean eliminar(int posicion) {
        Tarea objetivo = obtener(posicion);
        if (objetivo == null) {
            return false;
        }
        raiz = eliminarRec(raiz, objetivo.getDescripcion());
        tamanio--;
        return true;
    }

    protected NodoArbol eliminarRec(NodoArbol nodo, String descripcion) {
        if (nodo == null) {
            return null;
        }
        int cmp = comparar(descripcion, nodo);
        if (cmp < 0) {
            nodo.setIzquierdo(eliminarRec(nodo.getIzquierdo(), descripcion));
        } else if (cmp > 0) {
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), descripcion));
        } else {
            // Caso 1 y Caso 2: no tiene hijo izquierdo o no tiene hijo derecho
            if (nodo.getIzquierdo() == null) return nodo.getDerecho();
            if (nodo.getDerecho() == null) return nodo.getIzquierdo();

            // Caso 3: tiene dos hijos -> se copia el sucesor y se elimina el sucesor
            NodoArbol sucesor = encontrarMinimo(nodo.getDerecho());
            nodo.setDato(sucesor.getDato());
            nodo.setDerecho(eliminarRec(nodo.getDerecho(),
                                        sucesor.getDato().getDescripcion()));
        }
        return balancear(nodo);
    }

    // El mínimo está siempre en el nodo más a la izquierda
    protected NodoArbol encontrarMinimo(NodoArbol nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }
}
