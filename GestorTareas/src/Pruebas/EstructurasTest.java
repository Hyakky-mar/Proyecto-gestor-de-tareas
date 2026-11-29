package Pruebas;

import modelo.Tarea;
import operaciones.OperacionesTareas;
import org.junit.jupiter.api.Test;

import Estructuras.ArbolAVL;
import Estructuras.ArbolBinario;
import Estructuras.ArbolBinarioBusqueda;
import Estructuras.ListaCircularDoble;
import Estructuras.ListaCircularSimple;
import Estructuras.ListaDoblementeEnlazada;
import Estructuras.ListaEnlazadaSimple;
import Estructuras.ListaTareas;

import static org.junit.jupiter.api.Assertions.*;

public class EstructurasTest {

    // MÓDULO 1: PRUEBAS DE LISTAS (Simple, Doble, Circular Simple y Circular Doble)

    private void validarOperacionesLista(ListaTareas lista) {
        // Edge / Boundary tests: verifica el estado inicial en una estructura vacía
        assertTrue(lista.estaVacia());
        assertEquals(0, lista.getTamanio());

        // Unit / Functional tests: valida inserciones al inicio, al final y consulta por índice
        lista.insertarAlFinal(new Tarea("Tarea B"));
        lista.insertarAlInicio(new Tarea("Tarea A"));
        lista.insertarAlFinal(new Tarea("Tarea D"));
        assertEquals(3, lista.getTamanio());
        assertEquals("Tarea A", lista.obtener(0).getDescripcion());
        assertEquals("Tarea D", lista.obtener(2).getDescripcion());

        // Edge / Boundary tests: prueba inserción intermedia y rechaza índices fuera de rango
        assertTrue(lista.insertarEnPosicion(2, new Tarea("Tarea C")));
        assertFalse(lista.insertarEnPosicion(-1, new Tarea("Inválida")));
        assertFalse(lista.insertarEnPosicion(10, new Tarea("Inválida")));
        assertEquals("Tarea C", lista.obtener(2).getDescripcion());
        assertEquals(4, lista.getTamanio());

        // Unit / Functional tests: comprueba búsqueda sin distinguir mayúsculas/minúsculas
        assertEquals(2, lista.buscar("tarea c"));
        assertEquals(-1, lista.buscar("No existe"));

        // Unit / Functional tests: verifica el ordenamiento alfabético de todos los nodos
        lista.insertarAlInicio(new Tarea("Zeta"));
        lista.ordenar();
        Tarea[] ordenadas = lista.recorrer();
        assertEquals("Tarea A", ordenadas[0].getDescripcion());
        assertEquals("Tarea B", ordenadas[1].getDescripcion());
        assertEquals("Tarea C", ordenadas[2].getDescripcion());
        assertEquals("Tarea D", ordenadas[3].getDescripcion());
        assertEquals("Zeta", ordenadas[4].getDescripcion());

        // Edge / Boundary tests: evalúa eliminación en extremos, medio e índices inválidos
        assertTrue(lista.eliminar(0));
        assertTrue(lista.eliminar(lista.getTamanio() - 1));
        assertTrue(lista.eliminar(1));
        assertFalse(lista.eliminar(99));
        assertNull(lista.obtener(-1));
        assertNull(lista.obtener(99));

        assertEquals(2, lista.getTamanio());
        assertEquals("Tarea B", lista.obtener(0).getDescripcion());
        assertEquals("Tarea D", lista.obtener(1).getDescripcion());
    }

    // Unit / Functional tests: ejecuta la batería de pruebas sobre las 4 implementaciones de listas
    @Test
    public void testModuloListas() {
        validarOperacionesLista(new ListaEnlazadaSimple());
        validarOperacionesLista(new ListaDoblementeEnlazada());
        validarOperacionesLista(new ListaCircularSimple());
        validarOperacionesLista(new ListaCircularDoble());
    }


    // MÓDULO 2: PRUEBAS DE ÁRBOLES (Binario General, ABB y AVL)

    // Edge / Boundary tests: prueba inserción, ordenamiento, eliminación de nodos y rotaciones AVL
    @Test
    public void testModuloArboles() {
        // --- Árbol Binario General ---
        ListaTareas arbol = new ArbolBinario();
        assertTrue(arbol.estaVacia());
        arbol.insertarAlFinal(new Tarea("Tarea 2"));
        arbol.insertarAlFinal(new Tarea("Tarea 3"));
        arbol.insertarAlFinal(new Tarea("Tarea 1"));
        assertEquals(3, arbol.getTamanio());
        assertNotEquals(-1, arbol.buscar("tarea 3"));

        arbol.ordenar();
        assertEquals("Tarea 1", arbol.obtener(0).getDescripcion());
        assertTrue(arbol.eliminar(1));
        assertFalse(arbol.eliminar(10));

        // --- Árbol Binario de Búsqueda (ABB) ---
        ListaTareas abb = new ArbolBinarioBusqueda();
        abb.insertarAlFinal(new Tarea("Estudiar Java"));
        abb.insertarAlFinal(new Tarea("Comprar pan"));
        abb.insertarAlFinal(new Tarea("Zzz dormir"));
        abb.insertarAlFinal(new Tarea("Hacer ejercicio"));

        Tarea[] ordenadasAbb = abb.recorrer();
        assertEquals("Comprar pan", ordenadasAbb[0].getDescripcion());
        assertEquals("Estudiar Java", ordenadasAbb[1].getDescripcion());
        assertEquals("Hacer ejercicio", ordenadasAbb[2].getDescripcion());
        assertEquals("Zzz dormir", ordenadasAbb[3].getDescripcion());

        assertTrue(abb.eliminar(1)); // Elimina nodo interno con dos hijos ("Estudiar Java")
        assertEquals("Hacer ejercicio", abb.obtener(1).getDescripcion());

        // --- Árbol AVL (inserción ascendente forzada para comprobar balanceo) ---
        ListaTareas avl = new ArbolAVL();
        avl.insertarAlFinal(new Tarea("A - Uno"));
        avl.insertarAlFinal(new Tarea("B - Dos"));
        avl.insertarAlFinal(new Tarea("C - Tres"));
        avl.insertarAlFinal(new Tarea("D - Cuatro"));
        avl.insertarAlFinal(new Tarea("E - Cinco"));

        Tarea[] ordenadasAvl = avl.recorrer();
        assertEquals("A - Uno", ordenadasAvl[0].getDescripcion());
        assertEquals("C - Tres", ordenadasAvl[2].getDescripcion());
        assertEquals("E - Cinco", ordenadasAvl[4].getDescripcion());

        assertTrue(avl.eliminar(2)); // Elimina nodo central y verifica reequilibrio
        assertEquals(4, avl.getTamanio());
        assertEquals("D - Cuatro", avl.obtener(2).getDescripcion());
    }


    // Unit / Functional tests: búsqueda en árbol, duplicados, recorridos y balanceo AVL
    @Test
    public void testFuncionesArboles() {
        ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();
        ArbolAVL avl = new ArbolAVL();

        // Inserción en orden alfabético: el ABB se degenera, el AVL se balancea
        String[] tareas = {"A", "B", "C", "D", "E", "F", "G"};
        for (String t : tareas) {
            abb.insertar(new Tarea(t));
            avl.insertar(new Tarea(t));
        }
        assertEquals(7, abb.getAltura());   // ABB queda como una lista
        assertFalse(abb.estaBalanceado());
        assertEquals(3, avl.getAltura());   // AVL queda perfectamente balanceado
        assertTrue(avl.estaBalanceado());

        // No se permiten tareas repetidas
        assertFalse(avl.insertar(new Tarea("d")));
        assertEquals(7, avl.getTamanio());

        // Búsqueda en árbol: el AVL visita pocos nodos
        assertNotNull(avl.buscarTarea("G"));
        assertEquals(3, avl.getPasosBusqueda());
        assertNull(avl.buscarTarea("No existe"));

        // Recorridos del AVL (raíz D)
        assertEquals("D", avl.recorrerPreorden()[0].getDescripcion());
        assertEquals("D", avl.recorrerPostorden()[6].getDescripcion());
        assertEquals("A", avl.recorrerInorden()[0].getDescripcion());

        // Al eliminar, el AVL sigue balanceado
        avl.eliminar(0);
        avl.eliminar(0);
        avl.eliminar(0);
        assertTrue(avl.estaBalanceado());
        assertEquals(4, avl.getTamanio());
    }


    // MÓDULO 3: PRUEBAS DE INTEGRACIÓN (OperacionesTareas y Modelo Tarea)

    // Integration tests: valida la comunicación entre OperacionesTareas, Tarea y la estructura
    @Test
    public void testModuloOperacionesTareas() {
        OperacionesTareas gestor = new OperacionesTareas(new ListaDoblementeEnlazada());
        gestor.agregar(new Tarea("Entregar proyecto"));

        assertFalse(gestor.obtener(0).isCompletada());
        assertTrue(gestor.completar(0));
        assertTrue(gestor.obtener(0).isCompletada());
        assertFalse(gestor.completar(5));
    }
}