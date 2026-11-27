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
 * TAD ListaTareas
 *
 * ESPECIFICACIÓN INFORMAL
 * Colección ordenada de tareas. Permite insertar al inicio, al final o en una
 * posición, eliminar por posición, buscar por descripción, recorrer todos los
 * elementos y ordenarlos alfabéticamente. Las posiciones empiezan en 0.
 *
 * ESPECIFICACIÓN FORMAL
 * Signatura:
 *   insertarAlInicio    : ListaTareas x Tarea            -> ListaTareas
 *   insertarAlFinal     : ListaTareas x Tarea            -> ListaTareas
 *   insertarEnPosicion  : ListaTareas x int x Tarea      -> boolean
 *   eliminar            : ListaTareas x int              -> boolean
 *   obtener             : ListaTareas x int              -> Tarea (o null)
 *   buscar              : ListaTareas x String           -> int (-1 si no existe)
 *   recorrer            : ListaTareas                    -> Tarea[]
 *   ordenar             : ListaTareas                    -> ListaTareas
 *   estaVacia           : ListaTareas                    -> boolean
 *   getTamanio          : ListaTareas                    -> int
 *
 * Axiomas (L = lista, t = tarea, n = tamaño de L):
 *   1. Después de insertarAlInicio(L, t): tamaño = n + 1 y obtener(L, 0) = t
 *   2. Después de insertarAlFinal(L, t):  tamaño = n + 1 y obtener(L, n) = t
 *   3. insertarEnPosicion(L, p, t) es verdadero si y solo si 0 <= p <= n
 *   4. eliminar(L, p) es verdadero si y solo si 0 <= p < n; si lo es, tamaño = n - 1
 *   5. estaVacia(L) es verdadero si y solo si getTamanio(L) = 0
 *   6. obtener(L, p) = null si p < 0 o p >= n
 *   7. Después de ordenar(L), para todo i: descripcion(i) <= descripcion(i + 1)
 *   8. buscar(L, d) = -1 si ninguna tarea tiene la descripción d
 */
public interface ListaTareas {

    void insertarAlInicio(Tarea tarea);

    void insertarAlFinal(Tarea tarea);

    boolean insertarEnPosicion(int posicion, Tarea tarea);

    boolean eliminar(int posicion);

    Tarea obtener(int posicion);

    int buscar(String descripcion);

    Tarea[] recorrer();

    void ordenar();

    boolean estaVacia();

    int getTamanio();

    String getNombre();
}