package Grafo_Conocimiento;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ListaTest {
    @Test
    void testFuncionesLista() {
        Lista<String> lista = new Lista<>();
        lista.add("Hola");
        lista.add("Mundo");

        assertEquals(2, lista.size());
        assertEquals("Hola", lista.get(0));

        lista.remove(0);
        assertEquals("Mundo", lista.get(0));
    }

    @Test
    void testListaArcosEspecializada() {
        ListaArcos<String> listaA = new ListaArcos<>();
        Vertice<String> v = new Vertice<>("X");
        listaA.add(new Arco<>(v, v, "nace_en", 1.0));

        assertNotNull(listaA.buscarPorPredicado("nace_en"));
        assertNull(listaA.buscarPorPredicado("muere_en"));
    }
}
