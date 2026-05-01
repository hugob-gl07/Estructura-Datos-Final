package BST_Recursivo.Test;

//Verificación de las propiedades de forma y altura definidas en la clase base (ArbolBinarioDeBusquedaRecursivo).
import static org.junit.jupiter.api.Assertions.*;

import BST_Recursivo.ArbolBinarioDeBusquedaEnteros;
import org.junit.jupiter.api.Test;

class ArbolEstructuraTest {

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

    @Test
    void testMetodoClear() {
        ArbolBinarioDeBusquedaEnteros arbol = new ArbolBinarioDeBusquedaEnteros();
        arbol.add(10);
        arbol.clear();
        assertEquals(-1, arbol.getAltura());
        assertTrue(arbol.getListaOrdenCentral().isEmpty());
    }
}
