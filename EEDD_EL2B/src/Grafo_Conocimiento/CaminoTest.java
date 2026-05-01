package Grafo_Conocimiento;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CaminoTest {
    @Test
    void testCosteYDatos() {
        Lista<Vertice<String>> listaNodos = new Lista<>();
        listaNodos.add(new Vertice<>("Inicio"));
        listaNodos.add(new Vertice<>("Fin"));

        Camino<String> ruta = new Camino<>(listaNodos, 25.0);

        assertEquals(25.0, ruta.getCoste());
        // Verificamos que el toString() funcione (usa internamente get(i).data)
        assertFalse(ruta.toString().isEmpty());
    }
}
