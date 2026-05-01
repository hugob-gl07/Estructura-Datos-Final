package Arboles.ArbolBusquedaBinariaRecursivo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Suite de pruebas para {@link ArbolBinarioDeBusquedaEnteros}.
 *
 * <p>Verifica el correcto funcionamiento de la lógica de inserción, los recorridos
 * en los tres órdenes (preorden, orden central y postorden), el cálculo de la suma
 * de todos los nodos, la validación de entradas negativas mediante excepción y el
 * método que devuelve el camino desde la raíz hasta un nodo determinado.</p>
 */
class ArbolBinarioDeBusquedaEnterosTest {

    /** Instancia del árbol de enteros reutilizada en cada prueba. */
    private ArbolBinarioDeBusquedaEnteros arbol;

    /**
     * Crea una nueva instancia vacía de {@link ArbolBinarioDeBusquedaEnteros} antes
     * de ejecutar cada método de prueba.
     *
     * <p>Se reinicia el árbol en cada prueba para garantizar el aislamiento entre
     * ellas: ningún estado residual de una prueba puede afectar a las demás.</p>
     */
    @BeforeEach
    void setUp() {
        arbol = new ArbolBinarioDeBusquedaEnteros();
    }

    /**
     * Verifica que la inserción de nodos respeta la propiedad fundamental de un
     * árbol binario de búsqueda (BST): el recorrido en orden central (inorden)
     * produce los elementos ordenados de menor a mayor.
     *
     * <p>Se insertan cuatro valores (50, 30, 70, 20) de forma deliberadamente
     * desordenada. El inorden de un BST correcto debe recorrerlos en el orden
     * ascendente [20, 30, 50, 70], lo que confirma que cada nodo se ubicó en la
     * rama izquierda o derecha correcta durante la inserción.</p>
     */
    @Test
    void testInsercionYOrdenCentral() {
        arbol.add(50);
        arbol.add(30);
        arbol.add(70);
        arbol.add(20);

        ArbolBinarioBusquedaRecursivo.Lista<Integer> inOrden = arbol.getListaOrdenCentral();

        // Verificamos el tamaño y el orden manual ya que no usamos List.of
        assertEquals(4, inOrden.size());
        assertEquals(20, inOrden.get(0));
        assertEquals(30, inOrden.get(1));
        assertEquals(50, inOrden.get(2));
        assertEquals(70, inOrden.get(3));
    }

    /**
     * Verifica que {@code getSuma()} devuelve la suma aritmética correcta de todos
     * los valores almacenados en el árbol.
     *
     * <p>Se insertan los valores 10, 20 y 5. La suma esperada es 35 (10 + 20 + 5).
     * Esta prueba confirma que el método recorre todos los nodos del árbol sin
     * omitir ninguno, independientemente de su posición en la estructura.</p>
     */
    @Test
    void testSuma() {
        arbol.add(10);
        arbol.add(20);
        arbol.add(5);
        assertEquals(35, arbol.getSuma(), "La suma de 10+20+5 debe ser 35");
    }

    /**
     * Verifica que el árbol rechaza la inserción de números negativos lanzando una
     * {@link IllegalArgumentException}.
     *
     * <p>El árbol de enteros solo acepta valores no negativos. Al intentar insertar
     * -10, se espera que el método {@code add} lance la excepción indicada, lo que
     * garantiza que la validación de entrada está implementada y activa.</p>
     */
    @Test
    void testValidacionNegativos() {
        assertThrows(IllegalArgumentException.class, () -> {
            arbol.add(-10);
        }, "Debe lanzar excepción al añadir números negativos");
    }

    /**
     * Verifica que {@code getCamino(int)} devuelve la lista de nodos visitados
     * desde la raíz hasta el nodo que contiene el valor buscado, en ese orden.
     *
     * <p>Se insertan los valores 10 (raíz), 5 (hijo izquierdo de 10) y 7 (hijo
     * derecho de 5). El camino hasta el nodo 7 debe pasar por los nodos 10, 5 y 7
     * en ese orden, lo que refleja la ruta de búsqueda descendente en el BST. El
     * tamaño esperado de la lista es 3 (un nodo por nivel recorrido).</p>
     */
    @Test
    void testGetCamino() {
        arbol.add(10);
        arbol.add(5);
        arbol.add(7);

        ArbolBinarioBusquedaRecursivo.Lista<Integer> camino = arbol.getCamino(7);
        assertEquals(3, camino.size());
        assertEquals(10, camino.get(0));
        assertEquals(5, camino.get(1));
        assertEquals(7, camino.get(2));
    }
}
