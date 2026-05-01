package BST_Recursivo.Test;

import static org.junit.jupiter.api.Assertions.*;
import BST_Recursivo.ArbolBinarioDeBusquedaFloats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//Este test se asegura de que la precisión decimal se mantenga y se valide el comportamiento de la suma.
class ArbolBinarioDeBusquedaFloatsTest {

    private ArbolBinarioDeBusquedaFloats arbol;

    @BeforeEach
    void setUp() {
        arbol = new ArbolBinarioDeBusquedaFloats();
    }

    @Test
    void testSumaConDecimales() {
        arbol.add(10.5f);
        arbol.add(5.2f);
        arbol.add(4.3f);
        // 10.5 + 5.2 + 4.3 = 20.0
        assertEquals(20, arbol.getSuma(), "La suma float truncada a int debe ser 20");
    }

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
