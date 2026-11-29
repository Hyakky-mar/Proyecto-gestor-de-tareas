package Estructuras;

import modelo.Tarea;

/**
 * ÁRBOL AVL (Adelson-Velsky y Landis) - Semana 17
 *
 * Un AVL ES un Árbol Binario de Búsqueda (por eso hereda de él):
 * inserta, busca y elimina igual que el ABB, pero después de cada
 * inserción o eliminación revisa el FACTOR DE BALANCE y, si el árbol
 * se desbalancea, hace ROTACIONES para equilibrarlo.
 *
 *   FB(nodo) = altura(izquierdo) - altura(derecho)
 *   El árbol está balanceado si en todos los nodos: -1 <= FB <= 1
 *
 * Así la altura siempre es pequeña (logarítmica) y las operaciones son rápidas.
 */
public class ArbolAVL extends ArbolBinarioBusqueda {

    // Anota qué rotaciones se hicieron en la última inserción o eliminación
    private String registroRotaciones = "";

    public ArbolAVL() {
        super();
    }

    @Override
    public String getNombre() {
        return "Árbol AVL";
    }

    @Override
    public String getRegistroRotaciones() {
        return registroRotaciones;
    }

    @Override
    public boolean insertar(Tarea tarea) {
        registroRotaciones = "";
        return super.insertar(tarea);
    }

    @Override
    public boolean eliminar(int posicion) {
        registroRotaciones = "";
        return super.eliminar(posicion);
    }

    // =====================================================================
    // ALTURA Y FACTOR DE BALANCE (usando la altura guardada en cada nodo)
    // =====================================================================

    private int altura(NodoArbol nodo) {
        return (nodo == null) ? 0 : nodo.getAltura();
    }

    private int factorBalance(NodoArbol nodo) {
        return (nodo == null) ? 0 : altura(nodo.getIzquierdo()) - altura(nodo.getDerecho());
    }

    private void actualizarAltura(NodoArbol nodo) {
        nodo.setAltura(1 + Math.max(altura(nodo.getIzquierdo()), altura(nodo.getDerecho())));
    }

    // =====================================================================
    // ROTACIONES SIMPLES
    // =====================================================================

    //        y                x
    //       / \              / \
    //      x   T3   --->    T1  y
    //     / \                  / \
    //    T1  T2               T2  T3
    private NodoArbol rotarDerecha(NodoArbol y) {
        NodoArbol x = y.getIzquierdo();
        NodoArbol t2 = x.getDerecho();

        x.setDerecho(y);
        y.setIzquierdo(t2);

        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    //      x                    y
    //     / \                  / \
    //    T1  y      --->      x   T3
    //       / \              / \
    //      T2  T3           T1  T2
    private NodoArbol rotarIzquierda(NodoArbol x) {
        NodoArbol y = x.getDerecho();
        NodoArbol t2 = y.getIzquierdo();

        y.setIzquierdo(x);
        x.setDerecho(t2);

        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    // =====================================================================
    // BALANCEO: se ejecuta en cada nodo al "regresar" de la recursión,
    // desde el nodo insertado/eliminado hasta la raíz.
    // =====================================================================
    @Override
    protected NodoArbol balancear(NodoArbol nodo) {
        actualizarAltura(nodo);
        int balance = factorBalance(nodo);
        String nombre = nodo.getDato().getDescripcion();

        // Caso Izquierda-Izquierda -> rotación simple a la derecha
        if (balance > 1 && factorBalance(nodo.getIzquierdo()) >= 0) {
            anotar("Rotación simple a la DERECHA en \"" + nombre + "\"");
            return rotarDerecha(nodo);
        }
        // Caso Izquierda-Derecha -> rotación doble (izquierda y luego derecha)
        if (balance > 1 && factorBalance(nodo.getIzquierdo()) < 0) {
            anotar("Rotación doble IZQUIERDA-DERECHA en \"" + nombre + "\"");
            nodo.setIzquierdo(rotarIzquierda(nodo.getIzquierdo()));
            return rotarDerecha(nodo);
        }
        // Caso Derecha-Derecha -> rotación simple a la izquierda
        if (balance < -1 && factorBalance(nodo.getDerecho()) <= 0) {
            anotar("Rotación simple a la IZQUIERDA en \"" + nombre + "\"");
            return rotarIzquierda(nodo);
        }
        // Caso Derecha-Izquierda -> rotación doble (derecha y luego izquierda)
        if (balance < -1 && factorBalance(nodo.getDerecho()) > 0) {
            anotar("Rotación doble DERECHA-IZQUIERDA en \"" + nombre + "\"");
            nodo.setDerecho(rotarDerecha(nodo.getDerecho()));
            return rotarIzquierda(nodo);
        }
        // Está balanceado: no se hace nada
        return nodo;
    }

    private void anotar(String mensaje) {
        if (!registroRotaciones.isEmpty()) {
            registroRotaciones += "\n";
        }
        registroRotaciones += "   " + mensaje;
    }
}
