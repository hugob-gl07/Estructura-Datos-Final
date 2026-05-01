package Arboles.ArbolBusquedaBinariaRecursivo;

/**
 * Suite de pruebas para las propiedades de forma y altura definidas en la clase
 * base {@link ArbolBinarioBusquedaRecursivo}.
 *
 * <p>Estas pruebas no validan la lógica de inserción ni los recorridos, sino
 * exclusivamente las propiedades estructurales del árbol: si es completo, si es
 * homogéneo, su altura y su grado. También se verifica que el método {@code clear()}
 * restablece completamente el árbol a su estado vacío inicial.</p>
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ArbolEstructuraTest {

    /**
     * Verifica que un árbol perfectamente equilibrado de tres nodos (raíz más dos
     * hojas) reporta correctamente todas sus propiedades de forma.
     *
     * <p>Se inserta la raíz 20 con el hijo izquierdo 10 y el hijo derecho 30,
     * formando un árbol de altura 1 con todos sus niveles completos. Se espera:</p>
     * <ul>
     *   <li>{@code isArbolCompleto() == true}: todos los niveles están llenos.</li>
     *   <li>{@code isArbolHomogeneo() == true}: todos los nodos hoja se encuentran
     *       en el mismo nivel (nivel 1).</li>
     *   <li>{@code getAltura() == 1}: hay exactamente un nivel por debajo de la
     *       raíz.</li>
     *   <li>{@code getGrado() == 2}: el nodo con más hijos directos (la raíz) tiene
     *       exactamente dos hijos.</li>
     * </ul>
     */
    @Test
    void testPropiedadesDeForma() {
        ArbolBinarioDeBusquedaEnteros arbol = new ArbolBinarioDeBusquedaEnteros();
        // Árbol perfectamente balanceado (Completo)
        arbol.add(20);
        arbol.add(10);
        arbol.add(30);

        assertTrue(arbol.isArbolCompleto());
        assertTrue(arbol.isArbolHomogeneo());
        assertEquals(1, arbol.getAltura());
        assertEquals(2, arbol.getGrado());
    }

    /**
     * Verifica que el método {@code clear()} vacía completamente el árbol y lo deja
     * en su estado inicial equivalente a un árbol recién creado.
     *
     * <p>Tras insertar el valor 10 y llamar a {@code clear()}, se espera:</p>
     * <ul>
     *   <li>{@code getAltura() == -1}: convención que indica árbol vacío (sin
     *       ningún nodo, ni siquiera la raíz).</li>
     *   <li>{@code getListaOrdenCentral().isEmpty() == true}: el recorrido inorden
     *       no devuelve ningún elemento, confirmando que no queda ningún nodo en
     *       la estructura.</li>
     * </ul>
     */
    @Test
    void testMetodoClear() {
        ArbolBinarioDeBusquedaEnteros arbol = new ArbolBinarioDeBusquedaEnteros();
        arbol.add(10);
        arbol.clear();
        assertEquals(-1, arbol.getAltura());
        assertTrue(arbol.getListaOrdenCentral().isEmpty());
    }
}
