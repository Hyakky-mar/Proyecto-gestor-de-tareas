package Estructuras;

import modelo.Tarea;

/**
 * CLASE BASE DE LOS ÁRBOLES
 *
 * Aquí está todo lo que los 3 árboles (Binario, ABB y AVL) tienen en común:
 *   - la raíz y el tamaño
 *   - los recorridos: inorden, preorden y postorden
 *   - la altura y el factor de balance de cada nodo
 *   - el dibujo del árbol en consola
 *
 * Cada árbol hijo solo define CÓMO inserta, busca y elimina.
 *
 * Implementa el TAD ListaTareas, por eso el árbol también se puede usar
 * donde se usaban las listas (OperacionesTareas, pruebas, etc.).
 */
public abstract class ArbolBase implements ListaTareas {

    protected NodoArbol raiz;
    protected int tamanio;

    // Guarda el camino de la última búsqueda (para mostrarlo en el menú)
    protected String caminoBusqueda = "";
    protected int pasosBusqueda = 0;

    // =====================================================================
    // OPERACIONES QUE CADA ÁRBOL IMPLEMENTA A SU MANERA
    // =====================================================================

    // Inserta la tarea. Devuelve false si no se pudo (por ejemplo, si está repetida)
    public abstract boolean insertar(Tarea tarea);

    // Busca una tarea por su descripción. Devuelve null si no existe
    public abstract Tarea buscarTarea(String descripcion);

    // =====================================================================
    // OPERACIONES BÁSICAS
    // =====================================================================

    @Override
    public boolean estaVacia() {
        return raiz == null;
    }

    @Override
    public int getTamanio() {
        return tamanio;
    }

    public String getCaminoBusqueda() {
        return caminoBusqueda;
    }

    public int getPasosBusqueda() {
        return pasosBusqueda;
    }

    // Solo el AVL hace rotaciones; los demás árboles devuelven vacío
    public String getRegistroRotaciones() {
        return "";
    }

    // En un árbol NO se elige la posición: el propio árbol decide dónde va
    // cada tarea. Por eso estos 3 métodos del TAD simplemente llaman a insertar().
    @Override
    public void insertarAlInicio(Tarea tarea) {
        insertar(tarea);
    }

    @Override
    public void insertarAlFinal(Tarea tarea) {
        insertar(tarea);
    }

    @Override
    public boolean insertarEnPosicion(int posicion, Tarea tarea) {
        if (posicion < 0 || posicion > tamanio) {
            return false;
        }
        return insertar(tarea);
    }

    // El ABB y el AVL siempre están ordenados (el árbol binario general lo sobrescribe)
    @Override
    public void ordenar() {
    }

    // Devuelve la tarea según su posición en el recorrido inorden
    @Override
    public Tarea obtener(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return null;
        }
        return recorrer()[posicion];
    }

    // Busca con el algoritmo del árbol y devuelve su posición en el inorden
    @Override
    public int buscar(String descripcion) {
        Tarea encontrada = buscarTarea(descripcion);
        if (encontrada == null) {
            return -1;
        }
        Tarea[] tareas = recorrer();
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] == encontrada) {
                return i;
            }
        }
        return -1;
    }

    // Anota un nodo visitado durante la búsqueda
    protected void registrarPaso(NodoArbol nodo) {
        if (!caminoBusqueda.isEmpty()) {
            caminoBusqueda += " -> ";
        }
        caminoBusqueda += nodo.getDato().getDescripcion();
        pasosBusqueda++;
    }

    protected void reiniciarBusqueda() {
        caminoBusqueda = "";
        pasosBusqueda = 0;
    }

    // =====================================================================
    // RECORRIDOS
    //   Inorden   : Izquierdo -> Raíz -> Derecho
    //   Preorden  : Raíz -> Izquierdo -> Derecho
    //   Postorden : Izquierdo -> Derecho -> Raíz
    // =====================================================================

    private Tarea[] resultado;   // arreglo donde se van guardando las tareas
    private int indice;          // siguiente posición libre del arreglo

    // El recorrido "normal" del TAD es el inorden (en ABB y AVL sale ordenado)
    @Override
    public Tarea[] recorrer() {
        return recorrerInorden();
    }

    public Tarea[] recorrerInorden() {
        resultado = new Tarea[tamanio];
        indice = 0;
        inorden(raiz);
        return resultado;
    }

    public Tarea[] recorrerPreorden() {
        resultado = new Tarea[tamanio];
        indice = 0;
        preorden(raiz);
        return resultado;
    }

    public Tarea[] recorrerPostorden() {
        resultado = new Tarea[tamanio];
        indice = 0;
        postorden(raiz);
        return resultado;
    }

    private void inorden(NodoArbol nodo) {
        if (nodo == null) return;
        inorden(nodo.getIzquierdo());
        resultado[indice++] = nodo.getDato();
        inorden(nodo.getDerecho());
    }

    private void preorden(NodoArbol nodo) {
        if (nodo == null) return;
        resultado[indice++] = nodo.getDato();
        preorden(nodo.getIzquierdo());
        preorden(nodo.getDerecho());
    }

    private void postorden(NodoArbol nodo) {
        if (nodo == null) return;
        postorden(nodo.getIzquierdo());
        postorden(nodo.getDerecho());
        resultado[indice++] = nodo.getDato();
    }

    // =====================================================================
    // ALTURA Y FACTOR DE BALANCE
    //   altura(nodo) = 1 + máximo(altura izquierda, altura derecha)
    //   FB(nodo)     = altura(izquierdo) - altura(derecho)
    //   Un árbol está balanceado si en TODOS sus nodos: -1 <= FB <= 1
    // =====================================================================

    public int getAltura() {
        return calcularAltura(raiz);
    }

    protected int calcularAltura(NodoArbol nodo) {
        if (nodo == null) return 0;
        return 1 + Math.max(calcularAltura(nodo.getIzquierdo()),
                            calcularAltura(nodo.getDerecho()));
    }

    protected int calcularFactorBalance(NodoArbol nodo) {
        if (nodo == null) return 0;
        return calcularAltura(nodo.getIzquierdo()) - calcularAltura(nodo.getDerecho());
    }

    public boolean estaBalanceado() {
        return estaBalanceadoRec(raiz);
    }

    private boolean estaBalanceadoRec(NodoArbol nodo) {
        if (nodo == null) return true;
        int fb = calcularFactorBalance(nodo);
        if (fb < -1 || fb > 1) return false;
        return estaBalanceadoRec(nodo.getIzquierdo())
            && estaBalanceadoRec(nodo.getDerecho());
    }

    // =====================================================================
    // DIBUJO DEL ÁRBOL EN CONSOLA
    // Ejemplo:
    //   RAIZ: Estudiar  (h=3, FB=-1)
    //   |-- Izq: Comprar  (h=1, FB=0)
    //   \-- Der: Lavar  (h=2, FB=-1)
    //       |-- Izq: (vacío)
    //       \-- Der: Zzz  (h=1, FB=0)
    // =====================================================================

    public String dibujar() {
        if (raiz == null) {
            return "(árbol vacío)";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("RAIZ: ").append(infoNodo(raiz)).append("\n");
        dibujarHijos(raiz, "", sb);
        return sb.toString();
    }

    private void dibujarHijos(NodoArbol nodo, String sangria, StringBuilder sb) {
        // Si es hoja, no se dibuja nada debajo
        if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) return;
        dibujarRama(nodo.getIzquierdo(), "Izq", sangria, false, sb);
        dibujarRama(nodo.getDerecho(), "Der", sangria, true, sb);
    }

    private void dibujarRama(NodoArbol hijo, String lado, String sangria,
                             boolean esUltimo, StringBuilder sb) {
        sb.append(sangria).append(esUltimo ? "\\-- " : "|-- ").append(lado).append(": ");
        if (hijo == null) {
            sb.append("(vacío)\n");
            return;
        }
        sb.append(infoNodo(hijo)).append("\n");
        dibujarHijos(hijo, sangria + (esUltimo ? "    " : "|   "), sb);
    }

    private String infoNodo(NodoArbol nodo) {
        return nodo.getDato().getDescripcion()
                + "  (h=" + calcularAltura(nodo)
                + ", FB=" + calcularFactorBalance(nodo) + ")";
    }
}
