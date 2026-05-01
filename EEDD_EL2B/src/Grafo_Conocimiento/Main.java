package Grafo_Conocimiento;

public class Main {
    public static void main(String[] args) {
        Grafo<String> g = new Grafo<>();

        System.out.println("=====================================================");
        System.out.println("   SISTEMA DE GESTIÓN DE CONOCIMIENTO RDF V2.0");
        System.out.println("=====================================================\n");

        // --- 1. CREACIÓN DE ENTIDADES (Vértices) ---
        Vertice<String> einstein = new Vertice<>("Albert Einstein");
        Vertice<String> curie = new Vertice<>("Marie Curie");
        Vertice<String> nobel = new Vertice<>("Premio Nobel");
        Vertice<String> fisica = new Vertice<>("Física");
        Vertice<String> quimica = new Vertice<>("Química");
        Vertice<String> ulm = new Vertice<>("Ulm (Alemania)");
        Vertice<String> varsovia = new Vertice<>("Varsovia (Polonia)");
        Vertice<String> sorbona = new Vertice<>("Universidad de la Sorbona");
        Vertice<String> praga = new Vertice<>("Universidad de Praga");

        // Añadimos vértices a la estructura maestra
        g.addVertice(einstein);
        g.addVertice(curie);
        g.addVertice(nobel);
        g.addVertice(fisica);
        g.addVertice(quimica);
        g.addVertice(ulm);
        g.addVertice(varsovia);
        g.addVertice(sorbona);
        g.addVertice(praga);

        // Prueba de integridad: Intentar añadir un duplicado
        System.out.println("\n[TEST INTEGRIDAD] Añadiendo duplicado:");
        g.addVertice(new Vertice<>("Albert Einstein"));

        // --- 2. CREACIÓN DE RELACIONES (Arcos con Coste/Peso) ---
        // Relaciones Biográficas y Académicas
        g.conectar(einstein, ulm, "nace_en", 5.0);
        g.conectar(curie, varsovia, "nace_en", 5.0);
        g.conectar(einstein, fisica, "estudia", 2.0);
        g.conectar(curie, fisica, "estudia", 2.0);
        g.conectar(curie, quimica, "estudia", 2.0);

        // Relaciones de Premios y Logros (Coste bajo = alta relevancia)
        g.conectar(einstein, nobel, "gana", 1.0);
        g.conectar(curie, nobel, "gana", 0.5); // Curie ganó dos, mayor relevancia

        // Relaciones Institucionales
        g.conectar(einstein, praga, "trabaja_en", 3.0);
        g.conectar(curie, sorbona, "trabaja_en", 1.0);

        // Prueba de integridad: Intentar añadir relación duplicada
        System.out.println("[TEST INTEGRIDAD] Añadiendo arco duplicado:");
        g.conectar(einstein, ulm, "nace_en", 5.0);

        // --- 3. VOLCADO DE CONOCIMIENTO ---
        g.imprimirBaseConocimiento();

        // --- 4. ANÁLISIS DE TOPOLOGÍA Y CONEXIÓN ---
        System.out.println("\n--- ANÁLISIS DE RED ---");
        System.out.println("¿Es el grafo conexo?: " + (g.esConexo() ? "SÍ" : "NO"));

        System.out.println("Grado de relevancia (Entrada) de 'Premio Nobel': " + g.getGradoEntrada(nobel));
        System.out.println("Grado de actividad (Salida) de 'Marie Curie': " + g.getGradoSalida(curie));

        // --- 5. ALGORITMO DE DIJKSTRA (Camino más corto) ---
        System.out.println("\n--- EJECUTANDO DIJKSTRA: De Curie a Ulm ---");
        // Escenario: Buscamos la conexión mínima entre Curie y el lugar de nacimiento de Einstein
        g.ejecutarDijkstra(curie);

        if (ulm.distancia != Double.MAX_VALUE) {
            System.out.println("Coste de conexión mínima Curie -> Ulm: " + ulm.distancia);
            System.out.print("Ruta lógica detectada: ");
            mostrarCamino(ulm);
        } else {
            System.out.println("No existe camino directo entre estos puntos.");
        }

        // --- 6. ALGORITMO DE KRUSKAL (Simplificación de la Red / MST) ---
        System.out.println("\n\n--- EJECUTANDO KRUSKAL (Árbol de Recubrimiento Mínimo) ---");
        System.out.println("Simplificando la red de conocimiento para evitar redundancias...");
        Lista<Arco<String>> mst = g.ejecutarKruskal();

        double costeMST = 0;
        for (int i = 0; i < mst.size(); i++) {
            Arco<String> a = mst.get(i);
            System.out.println("  [Mantener] " + a.getOrigen().data + " --(" + a.getPredicado() + ")--> " + a.getDestino().data + " [coste: " + a.getCoste() + "]");
            costeMST += a.getCoste();
        }
        System.out.println("Coste total de la infraestructura mínima: " + costeMST);

        // --- 7. PRUEBA DE ISLAS (Desconexión) ---
        System.out.println("\n--- TEST DE ISLAS DESCONECTADAS ---");
        Vertice<String> marte = new Vertice<>("Planeta Marte");
        g.addVertice(marte);
        System.out.println("Añadido 'Marte' sin conexiones...");
        System.out.println("¿Es el grafo conexo ahora?: " + (g.esConexo() ? "SÍ" : "NO"));

        System.out.println("\n=====================================================");
        System.out.println("          FIN DEL TEST DE ESTRUCTURAS");
        System.out.println("=====================================================");
    }

    /**
     * Método auxiliar para mostrar el camino de Dijkstra de forma elegante.
     */
    private static void mostrarCamino(Vertice<String> v) {
        if (v.anterior != null) {
            mostrarCamino(v.anterior);
            System.out.print(" -> ");
        }
        System.out.print("[" + v.data + "]");
    }
}