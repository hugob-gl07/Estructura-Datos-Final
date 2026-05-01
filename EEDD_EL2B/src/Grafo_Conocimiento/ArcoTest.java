package Grafo_Conocimiento;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ArcoTest {
    @Test
    void testCreacionArco() {
        Vertice<String> v1 = new Vertice<>("Origen");
        Vertice<String> v2 = new Vertice<>("Destino");
        Arco<String> arco = new Arco<>(v1, v2, "relacion", 5.5);

        assertEquals(5.5, arco.getCoste());
        assertEquals("relacion", arco.getPredicado());
        assertEquals(v1, arco.getOrigen());
    }

    @Test
    void testComparacion() {
        Vertice<String> v = new Vertice<>("V");
        Arco<String> a1 = new Arco<>(v, v, "p1", 10.0);
        Arco<String> a2 = new Arco<>(v, v, "p2", 20.0);

        assertTrue(a1.compareTo(a2) < 0, "El arco de 10 debe ser menor que el de 20");
    }
}
