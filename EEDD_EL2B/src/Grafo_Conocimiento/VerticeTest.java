package Grafo_Conocimiento; // Mismo paquete para ver clases no públicas

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VerticeTest {
    private Vertice<String> v1;

    @BeforeEach
    void setUp() {
        v1 = new Vertice<>("Entidad_A");
    }

    @Test
    void testValoresPorDefecto() {
        // Accedemos a atributos protected directamente
        assertEquals("Entidad_A", v1.data);
        assertEquals(Double.MAX_VALUE, v1.distancia);
        assertFalse(v1.visitado);
        assertNotNull(v1.arcosSalida);
        assertNotNull(v1.arcosEntrada);
    }
}