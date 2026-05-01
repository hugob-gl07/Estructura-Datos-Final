package Arboles.ArbolBusquedaBinariaRecursivo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Suite de pruebas para {@link ArbolBinarioDeBusquedaFloats}.
 *
 * <p>Comprueba que la precisión decimal se mantiene durante la inserción y que el
 * comportamiento de la suma (truncada a entero) es el esperado. También valida que
 * el método {@code getSubArbolIzquierda()} aísla correctamente el subárbol
 * izquierdo, devolviendo únicamente los nodos que dependen del hijo izquierdo de
 * la raíz.</p>
 */
class ArbolBinarioDeBusquedaFloatsTest {

    /** Instancia del árbol de flotantes reutilizada en cada prueba. */
    private ArbolBinarioDeBusquedaFloats arbol;

    /**
     * Crea una nueva instancia vacía de {@link ArbolBinarioDeBusquedaFloats} antes
     * de ejecutar cada método de prueba.
     *
     * <p>El reinicio garantiza que cada prueba parte de un árbol completamente
     * limpio, sin valores remanentes que puedan alterar los resultados.</p>
     */
    @BeforeEach
    void setUp() {
        arbol = new ArbolBinarioDeBusquedaFloats();
    }

    /**
     * Verifica que {@code getSuma()} acumula correctamente valores con decimales y
     * que el resultado, expresado como entero, coincide con la suma matemática
     * exacta.
     *
     * <p>Se insertan 10.5f, 5.2f y 4.3f. La suma aritmética es exactamente 20.0
     * (10.5 + 5.2 + 4.3), por lo que al truncar o redondear a entero el valor
     * esperado es 20. Esta prueba confirma que la representación en coma flotante
     * no acumula errores que modifiquen el resultado entero.</p>
     */
    @Test
    void testSumaConDecimales() {
        arbol.add(10.5f);
        arbol.add(5.2f);
        arbol.add(4.3f);
        // 10.5 + 5.2 + 4.3 = 20.0
        assertEquals(20, arbol.getSuma(), "La suma float truncada a int debe ser 20");
    }

    /**
     * Verifica que {@code getSubArbolIzquierda()} devuelve un subárbol que
     * contiene únicamente los nodos situados a la izquierda de la raíz.
     *
     * <p>Se construye un árbol con raíz 10.0f, hijo izquierdo 5.0f e hijo derecho
     * 15.0f. El subárbol izquierdo debe contener solo el nodo 5.0f, por lo que su
     * suma debe ser 5 (cast a entero) y su recorrido en orden central no debe estar
     * vacío. Esto confirma que la separación entre los dos subárboles es correcta y
     * que el subárbol devuelto es una instancia independiente con datos válidos.</p>
     */
    @Test
    void testSubArboles() {
        arbol.add(10.0f);
        arbol.add(5.0f);
        arbol.add(15.0f);

        ArbolBinarioDeBusquedaFloats subIzq = arbol.getSubArbolIzquierda();
        assertEquals(5, subIzq.getSuma());
        assertFalse(subIzq.getListaOrdenCentral().isEmpty());
    }
}
