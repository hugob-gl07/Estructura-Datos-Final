package BST_Recursivo.Test;

import static org.junit.jupiter.api.Assertions.*;

import BST_Recursivo.ArbolBinarioBusquedaRecursivo;
import BST_Recursivo.ArbolBinarioDeBusquedaEnteros;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//Este test verifica la lógica de inserción, los recorridos y la suma de enteros.
class ArbolBinarioDeBusquedaEnterosTest {

    private ArbolBinarioDeBusquedaEnteros arbol;

    @BeforeEach
    void setUp() {
        arbol = new ArbolBinarioDeBusquedaEnteros();
    }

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

    @Test
    void testSuma() {
        arbol.add(10);
        arbol.add(20);
        arbol.add(5);
        assertEquals(35, arbol.getSuma(), "La suma de 10+20+5 debe ser 35");
    }

    @Test
    void testValidacionNegativos() {
        assertThrows(IllegalArgumentException.class, () -> {
            arbol.add(-10);
        }, "Debe lanzar excepción al añadir números negativos");
    }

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
