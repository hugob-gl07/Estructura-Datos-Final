package Grafos;
import Estructuras.EstructurasReutilizadas.LSE.ListaSimplementeEnlazada;

/**
 * Suite de pruebas unitarias para la clase {@link Grafo}.
 * <p>
 * Ejecuta diez grupos de pruebas en orden:
 * <ol>
 *   <li><b>AGREGAR NODO</b> – verifica la inserción de nodos nuevos y el rechazo de duplicados.</li>
 *   <li><b>BUSCAR ENTRADA</b> – verifica la búsqueda de entradas de adyacencia por nombre de nodo.</li>
 *   <li><b>AGREGAR ARISTA</b> – verifica la creación de aristas dirigidas (triplete origen, destino, etiqueta).</li>
 *   <li><b>CAMINO MINIMO — casos normales</b> – verifica el algoritmo BFS sobre grafos con camino válido.</li>
 *   <li><b>CAMINO MINIMO — casos especiales</b> – verifica el comportamiento ante origen igual al destino,
 *       componentes desconectadas y nodos inexistentes.</li>
 *   <li><b>ES DISJUNTO</b> – verifica la detección de grafos con más de una componente conexa.</li>
 *   <li><b>GET VALOR</b> – verifica la obtención del nombre del nodo destino dado un nodo origen y etiqueta.</li>
 *   <li><b>BUSCAR POR RELACION Y VALOR</b> – verifica la búsqueda de todos los sujetos que comparten
 *       un predicado y un objeto dados.</li>
 *   <li><b>LISTAR VALORES POR RELACION</b> – verifica la recolección de todos los objetos para un
 *       predicado dado.</li>
 *   <li><b>GET TIPOS DE NODOS</b> – verifica la extracción de prefijos únicos a partir de los nombres
 *       de los nodos.</li>
 * </ol>
 * Al finalizar, {@link #printResumen()} imprime el conteo total de pruebas, aprobadas y fallidas.
 */
public class GrafoTest {

    private static int totalTests  = 0;
    private static int totalPassed = 0;
    private static int totalFailed = 0;

    /**
     * Punto de entrada de la suite de pruebas.
     * <p>
     * Ejecuta los diez grupos de pruebas en el siguiente orden:
     * AGREGAR NODO, BUSCAR ENTRADA, AGREGAR ARISTA, CAMINO MINIMO (casos normales),
     * CAMINO MINIMO (casos especiales), ES DISJUNTO, GET VALOR,
     * BUSCAR POR RELACION Y VALOR, LISTAR VALORES POR RELACION y GET TIPOS DE NODOS.
     * Cada grupo está precedido por una cabecera impresa con {@link #printHeader(String)}.
     * Al final se imprime el resumen global con {@link #printResumen()}.
     *
     * @param args argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {

        printHeader("AGREGAR NODO");
        test_agregarNodo_nuevo();
        test_agregarNodo_noDuplicados();
        test_agregarNodo_variosNodos();
        test_agregarNodo_contadorIncrementa();

        printHeader("BUSCAR ENTRADA");
        test_buscarEntrada_existente();
        test_buscarEntrada_inexistente();
        test_buscarEntrada_nombreCorrecto();

        printHeader("AGREGAR ARISTA");
        test_agregarArista_creaArista();
        test_agregarArista_creaNodosAutomaticamente();
        test_agregarArista_variosDestinos();
        test_agregarArista_origenYDestinoCorrectos();
        test_agregarArista_etiquetaCorrecta();
        test_agregarArista_destinoNoTieneAristaSaliente();
        test_agregarArista_nodosYaExistentes();

        printHeader("CAMINO MINIMO — casos normales");
        test_caminoMinimo_caminoDirecto();
        test_caminoMinimo_caminoConIntermedios();
        test_caminoMinimo_caminoMasCorto();

        printHeader("CAMINO MINIMO — casos especiales");
        test_caminoMinimo_origenIgualDestino();
        test_caminoMinimo_sinCamino();
        test_caminoMinimo_nodoOrigenInexistente();
        test_caminoMinimo_nodoDestinoInexistente();

        printHeader("ES DISJUNTO");
        test_esDisjunto_grafoVacio();
        test_esDisjunto_unSoloNodo();
        test_esDisjunto_grafoConexo();
        test_esDisjunto_grafoDisjunto();
        test_esDisjunto_conexoPorAristasEntrantes();

        printHeader("GET VALOR");
        test_getValor_relacionExistente();
        test_getValor_relacionInexistente();
        test_getValor_nodoInexistente();
        test_getValor_variosVecinos();

        printHeader("BUSCAR POR RELACION Y VALOR");
        test_buscarPorRelacionYValor_unResultado();
        test_buscarPorRelacionYValor_variosResultados();
        test_buscarPorRelacionYValor_sinResultados();
        test_buscarPorRelacionYValor_relacionInexistente();

        printHeader("LISTAR VALORES POR RELACION");
        test_listarValoresPorRelacion_unValor();
        test_listarValoresPorRelacion_variosValores();
        test_listarValoresPorRelacion_relacionInexistente();

        printHeader("GET TIPOS DE NODOS");
        test_getTiposDeNodos_unTipo();
        test_getTiposDeNodos_variosTipos();
        test_getTiposDeNodos_sinDuplicados();
        test_getTiposDeNodos_nodoSinPrefijo();

        printResumen();
    }

    // ==================================================================
    // AGREGAR NODO
    // ==================================================================

    /**
     * Verifica que un nodo recién insertado puede encontrarse mediante {@code buscarEntrada}.
     * <p>
     * Se espera un resultado no nulo porque {@code agregarNodo} debe registrar el nodo
     * en la lista de adyacencia del grafo y {@code buscarEntrada} debe ser capaz de localizarlo
     * por su nombre. Concepto verificado: inserción básica de nodos.
     */
    static void test_agregarNodo_nuevo() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        assertIsTrue("agregarNodo: el nodo puede encontrarse tras añadirlo",
                g.buscarEntrada("persona:Einstein") != null);
    }

    /**
     * Verifica que insertar un nodo con un nombre ya existente no crea un duplicado
     * ni altera el identificador original del nodo.
     * <p>
     * El identificador debe permanecer igual tras el segundo {@code agregarNodo} porque
     * el grafo debe ignorar la inserción cuando el nodo ya existe. Concepto verificado:
     * idempotencia de la inserción de nodos.
     */
    static void test_agregarNodo_noDuplicados() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        int idOriginal = g.buscarEntrada("persona:Einstein").getNodo().getId();
        g.agregarNodo("persona:Einstein");
        int idDespues = g.buscarEntrada("persona:Einstein").getNodo().getId();
        assertEqual("agregarNodo: nodo duplicado no cambia su id", idOriginal, idDespues);
    }

    /**
     * Verifica que al insertar varios nodos con nombres distintos todos quedan
     * registrados en el grafo y son localizables de forma independiente.
     * <p>
     * Se insertan tres nodos de tipos diferentes y se comprueba que ninguno interfiere
     * con los demás. Concepto verificado: coexistencia de múltiples nodos en la lista
     * de adyacencia.
     */
    static void test_agregarNodo_variosNodos() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        g.agregarNodo("persona:Curie");
        g.agregarNodo("lugar:Ulm");
        assertIsTrue("agregarNodo varios: Einstein encontrado", g.buscarEntrada("persona:Einstein") != null);
        assertIsTrue("agregarNodo varios: Curie encontrado",    g.buscarEntrada("persona:Curie")    != null);
        assertIsTrue("agregarNodo varios: Ulm encontrado",      g.buscarEntrada("lugar:Ulm")        != null);
    }

    /**
     * Verifica que el contador interno de identificadores se incrementa correctamente
     * asignando ids 0, 1 y 2 a los tres primeros nodos insertados en ese orden.
     * <p>
     * Los ids deben ser consecutivos a partir de 0 porque el grafo utiliza un contador
     * autoincremental para asignar identificadores únicos a cada nodo. Concepto
     * verificado: asignación secuencial de identificadores de nodos.
     */
    static void test_agregarNodo_contadorIncrementa() {
        Grafo g = new Grafo(0);
        g.agregarNodo("A");
        g.agregarNodo("B");
        g.agregarNodo("C");
        assertEqual("agregarNodo: id de A es 0", 0, g.buscarEntrada("A").getNodo().getId());
        assertEqual("agregarNodo: id de B es 1", 1, g.buscarEntrada("B").getNodo().getId());
        assertEqual("agregarNodo: id de C es 2", 2, g.buscarEntrada("C").getNodo().getId());
    }

    // ==================================================================
    // BUSCAR ENTRADA
    // ==================================================================

    /**
     * Verifica que {@code buscarEntrada} devuelve una entrada no nula cuando el nodo
     * buscado existe en el grafo.
     * <p>
     * El resultado no nulo confirma que la búsqueda recorre correctamente la lista de
     * adyacencia y localiza la entrada por nombre. Concepto verificado: búsqueda exitosa
     * en la lista de adyacencia.
     */
    static void test_buscarEntrada_existente() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        assertIsTrue("buscarEntrada: devuelve entrada no nula",
                g.buscarEntrada("persona:Einstein") != null);
    }

    /**
     * Verifica que {@code buscarEntrada} devuelve {@code null} cuando el nodo buscado
     * no existe en el grafo.
     * <p>
     * El retorno de {@code null} indica que la búsqueda agotó la lista sin encontrar
     * coincidencia. Concepto verificado: manejo del caso de ausencia en la búsqueda.
     */
    static void test_buscarEntrada_inexistente() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        assertIsTrue("buscarEntrada: nombre inexistente devuelve null",
                g.buscarEntrada("persona:Curie") == null);
    }

    /**
     * Verifica que la entrada devuelta por {@code buscarEntrada} contiene el nodo
     * con exactamente el nombre solicitado.
     * <p>
     * Esta comprobación garantiza que la búsqueda no devuelve una entrada incorrecta
     * por error de comparación o referencia. Concepto verificado: integridad del dato
     * devuelto por la búsqueda.
     */
    static void test_buscarEntrada_nombreCorrecto() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        EntradaAdyacencia e = g.buscarEntrada("persona:Einstein");
        assertEqualString("buscarEntrada: el nodo tiene el nombre correcto",
                "persona:Einstein", e.getNodo().getNombre());
    }

    // ==================================================================
    // AGREGAR ARISTA
    // ==================================================================

    /**
     * Verifica que tras llamar a {@code agregarArista} el nodo origen tiene exactamente
     * una arista saliente en su lista de aristas.
     * <p>
     * La lista de aristas del origen debe crecer en una unidad por cada arista añadida.
     * Concepto verificado: creación básica de aristas dirigidas.
     */
    static void test_agregarArista_creaArista() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertEqual("agregarArista: el origen tiene 1 arista saliente", 1,
                g.buscarEntrada("persona:Einstein").getAristas().getSize());
    }

    /**
     * Verifica que {@code agregarArista} crea automáticamente los nodos origen y destino
     * cuando éstos aún no existen en el grafo.
     * <p>
     * Ambos nodos deben poder encontrarse tras la llamada a {@code agregarArista} incluso
     * sin haberlos insertado previamente con {@code agregarNodo}. Concepto verificado:
     * creación implícita de nodos al añadir aristas.
     */
    static void test_agregarArista_creaNodosAutomaticamente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertIsTrue("agregarArista: crea nodo origen automaticamente",  g.buscarEntrada("persona:Einstein") != null);
        assertIsTrue("agregarArista: crea nodo destino automaticamente", g.buscarEntrada("lugar:Ulm")        != null);
    }

    /**
     * Verifica que un mismo nodo origen puede tener varias aristas salientes hacia
     * distintos destinos.
     * <p>
     * Tras añadir tres aristas desde el mismo origen, la lista de aristas de ese nodo
     * debe contener exactamente tres elementos. Concepto verificado: soporte de múltiples
     * aristas salientes por nodo.
     */
    static void test_agregarArista_variosDestinos() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm",    "nace_en");
        g.agregarArista("persona:Einstein", "premio:Nobel", "gana");
        g.agregarArista("persona:Einstein", "campo:Fisica", "trabaja_en");
        assertEqual("agregarArista: Einstein tiene 3 aristas salientes", 3,
                g.buscarEntrada("persona:Einstein").getAristas().getSize());
    }

    /**
     * Verifica que la arista creada almacena correctamente los nodos de origen y destino.
     * <p>
     * Los nombres de ambos extremos deben coincidir exactamente con los pasados a
     * {@code agregarArista}. Concepto verificado: almacenamiento correcto de los
     * extremos de una arista.
     */
    static void test_agregarArista_origenYDestinoCorrectos() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        Arista a = g.buscarEntrada("persona:Einstein").getAristas().getAt(0);
        assertEqualString("agregarArista: origen correcto",  "persona:Einstein", a.getOrigen().getNombre());
        assertEqualString("agregarArista: destino correcto", "lugar:Ulm",        a.getDestino().getNombre());
    }

    /**
     * Verifica que la arista creada almacena correctamente la etiqueta (predicado)
     * que representa el tipo de relación entre los dos nodos.
     * <p>
     * La etiqueta debe ser idéntica a la cadena pasada como tercer argumento a
     * {@code agregarArista}. Concepto verificado: almacenamiento de la etiqueta semántica
     * de la arista.
     */
    static void test_agregarArista_etiquetaCorrecta() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        Arista a = g.buscarEntrada("persona:Einstein").getAristas().getAt(0);
        assertEqualString("agregarArista: etiqueta correcta", "nace_en", a.getEtiqueta());
    }

    /**
     * Verifica que el nodo destino de una arista no adquiere aristas salientes
     * como efecto secundario de la llamada a {@code agregarArista}.
     * <p>
     * La arista es dirigida: solo el nodo origen obtiene una arista saliente; el nodo
     * destino debe quedar con cero aristas salientes. Concepto verificado: direccionalidad
     * de las aristas en el grafo dirigido.
     */
    static void test_agregarArista_destinoNoTieneAristaSaliente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertEqual("agregarArista: destino no tiene aristas salientes", 0,
                g.buscarEntrada("lugar:Ulm").getAristas().getSize());
    }

    /**
     * Verifica que cuando los nodos origen y destino ya existen antes de llamar a
     * {@code agregarArista}, sus identificadores no se modifican.
     * <p>
     * El grafo debe reutilizar los nodos existentes en lugar de crear nuevos, lo que
     * garantiza la coherencia de los ids a lo largo de la vida del grafo. Concepto
     * verificado: reutilización de nodos preexistentes al añadir aristas.
     */
    static void test_agregarArista_nodosYaExistentes() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        g.agregarNodo("lugar:Ulm");
        int idEinstein = g.buscarEntrada("persona:Einstein").getNodo().getId();
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertEqual("agregarArista: nodos preexistentes conservan su id", idEinstein,
                g.buscarEntrada("persona:Einstein").getNodo().getId());
    }

    // ==================================================================
    // CAMINO MINIMO — casos normales
    // ==================================================================

    /**
     * Verifica que {@code caminoMínimo} encuentra el camino directo entre dos nodos
     * adyacentes (A → B).
     * <p>
     * El camino debe contener exactamente dos nodos: el origen A y el destino B,
     * en ese orden. Concepto verificado: BFS con un solo salto.
     */
    static void test_caminoMinimo_caminoDirecto() {
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "B");
        assertIsTrue("caminoMinimo directo: devuelve camino no nulo", camino != null);
        assertEqual("caminoMinimo directo: tiene 2 nodos", 2, camino.getSize());
        assertEqualString("caminoMinimo directo: primer nodo es A", "A", camino.getAt(0).getNombre());
        assertEqualString("caminoMinimo directo: segundo nodo es B", "B", camino.getAt(1).getNombre());
    }

    /**
     * Verifica que {@code caminoMínimo} encuentra un camino con nodos intermedios
     * a lo largo de una cadena lineal A → B → C → D.
     * <p>
     * El camino debe tener cuatro nodos, comenzar en A y terminar en D.
     * Concepto verificado: BFS con múltiples saltos en ruta lineal.
     */
    static void test_caminoMinimo_caminoConIntermedios() {
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("B", "C", "r2");
        g.agregarArista("C", "D", "r3");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "D");
        assertIsTrue("caminoMinimo intermedios: devuelve camino no nulo", camino != null);
        assertEqual("caminoMinimo intermedios: tiene 4 nodos", 4, camino.getSize());
        assertEqualString("caminoMinimo intermedios: empieza en A", "A", camino.getAt(0).getNombre());
        assertEqualString("caminoMinimo intermedios: termina en D", "D", camino.getAt(3).getNombre());
    }

    /**
     * Verifica que {@code caminoMínimo} elige el camino de menor número de saltos
     * cuando existen varias rutas posibles hacia el destino.
     * <p>
     * En el grafo con aristas A→B, A→C, B→D, C→D y B→C, tanto A→B→D como A→C→D
     * tienen dos saltos, mientras que A→B→C→D tiene tres. El BFS debe devolver un
     * camino de tres nodos (dos saltos). Concepto verificado: optimalidad del BFS
     * para grafos no ponderados.
     */
    static void test_caminoMinimo_caminoMasCorto() {
        // A->B->D (2 saltos) y A->C->D (2 saltos) son mas cortos que A->B->C->D (3 saltos)
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("A", "C", "r2");
        g.agregarArista("B", "D", "r3");
        g.agregarArista("C", "D", "r4");
        g.agregarArista("B", "C", "r5");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "D");
        assertIsTrue("caminoMinimo mas corto: devuelve camino no nulo", camino != null);
        assertEqual("caminoMinimo mas corto: tiene 3 nodos (2 saltos)", 3, camino.getSize());
        assertEqualString("caminoMinimo mas corto: empieza en A", "A", camino.getAt(0).getNombre());
        assertEqualString("caminoMinimo mas corto: termina en D", "D", camino.getAt(2).getNombre());
    }

    // ==================================================================
    // CAMINO MINIMO — casos especiales
    // ==================================================================

    /**
     * Verifica que cuando el nodo origen y el nodo destino son el mismo,
     * {@code caminoMínimo} devuelve una lista con un único nodo.
     * <p>
     * El camino trivial de un nodo a sí mismo tiene longitud cero y consiste
     * exclusivamente en ese nodo. Concepto verificado: caso base del BFS con
     * origen igual al destino.
     */
    static void test_caminoMinimo_origenIgualDestino() {
        // Origen = destino: debe devolver una lista con un solo nodo
        Grafo g = new Grafo(0);
        g.agregarNodo("A");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "A");
        assertIsTrue("caminoMinimo origen=destino: devuelve camino no nulo", camino != null);
        assertEqual("caminoMinimo origen=destino: tiene 1 nodo", 1, camino.getSize());
        assertEqualString("caminoMinimo origen=destino: el nodo es A", "A", camino.getAt(0).getNombre());
    }

    /**
     * Verifica que {@code caminoMínimo} devuelve {@code null} cuando no existe ningún
     * camino dirigido entre el origen y el destino (componentes desconectadas).
     * <p>
     * Con dos pares A→B y C→D sin aristas entre ambos grupos, A no puede alcanzar D
     * siguiendo aristas dirigidas. Concepto verificado: detección de ausencia de camino
     * en grafos con múltiples componentes.
     */
    static void test_caminoMinimo_sinCamino() {
        // A->B y C->D son dos componentes separadas: no hay camino de A a D
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("C", "D", "r2");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "D");
        assertIsTrue("caminoMinimo sin camino: devuelve null", camino == null);
    }

    /**
     * Verifica que {@code caminoMínimo} devuelve {@code null} cuando el nodo origen
     * no existe en el grafo.
     * <p>
     * Sin nodo de partida no puede iniciarse el BFS, por lo que el resultado debe ser
     * nulo. Concepto verificado: robustez ante nodos origen inexistentes.
     */
    static void test_caminoMinimo_nodoOrigenInexistente() {
        Grafo g = new Grafo(0);
        g.agregarNodo("B");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "B");
        assertIsTrue("caminoMinimo: origen inexistente devuelve null", camino == null);
    }

    /**
     * Verifica que {@code caminoMínimo} devuelve {@code null} cuando el nodo destino
     * no existe en el grafo.
     * <p>
     * Si el destino no existe, el BFS nunca puede alcanzarlo, por lo que el resultado
     * debe ser nulo. Concepto verificado: robustez ante nodos destino inexistentes.
     */
    static void test_caminoMinimo_nodoDestinoInexistente() {
        Grafo g = new Grafo(0);
        g.agregarNodo("A");
        ListaSimplementeEnlazada<Nodo> camino = g.caminoMínimo("A", "B");
        assertIsTrue("caminoMinimo: destino inexistente devuelve null", camino == null);
    }

    // ==================================================================
    // ES DISJUNTO
    // ==================================================================

    /**
     * Verifica que un grafo vacío (sin nodos) no se considera disjunto.
     * <p>
     * Un grafo sin nodos no tiene componentes separadas que detectar, por lo que
     * {@code esDisjunto} debe devolver {@code false}. Concepto verificado:
     * manejo del grafo vacío en la comprobación de conectividad.
     */
    static void test_esDisjunto_grafoVacio() {
        Grafo g = new Grafo(0);
        assertIsTrue("esDisjunto: grafo vacio devuelve false", !g.esDisjunto());
    }

    /**
     * Verifica que un grafo con un único nodo no se considera disjunto.
     * <p>
     * Un solo nodo no puede estar separado de ningún otro nodo, por lo que no hay
     * disjunción posible. Concepto verificado: caso base de un único nodo.
     */
    static void test_esDisjunto_unSoloNodo() {
        Grafo g = new Grafo(0);
        g.agregarNodo("A");
        assertIsTrue("esDisjunto: un solo nodo no es disjunto", !g.esDisjunto());
    }

    /**
     * Verifica que un grafo donde todos los nodos están conectados en cadena
     * no se considera disjunto.
     * <p>
     * La cadena A→B→C→D forma una única componente conexa, por lo que
     * {@code esDisjunto} debe devolver {@code false}. Concepto verificado:
     * detección de grafo totalmente conexo.
     */
    static void test_esDisjunto_grafoConexo() {
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("B", "C", "r2");
        g.agregarArista("C", "D", "r3");
        assertIsTrue("esDisjunto: grafo totalmente conexo devuelve false", !g.esDisjunto());
    }

    /**
     * Verifica que un grafo con dos componentes completamente separadas se considera
     * disjunto.
     * <p>
     * Los pares A→B y C→D no tienen ninguna arista entre sí, formando dos componentes
     * independientes. Concepto verificado: detección de múltiples componentes conexas.
     */
    static void test_esDisjunto_grafoDisjunto() {
        // A->B y C->D son dos componentes separadas
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("C", "D", "r2");
        assertIsTrue("esDisjunto: grafo con dos componentes devuelve true", g.esDisjunto());
    }

    /**
     * Verifica que un grafo donde todos los nodos son alcanzables por aristas entrantes
     * desde un nodo común no se considera disjunto.
     * <p>
     * En el grafo A→B y C→B, aunque C no es alcanzable desde A siguiendo aristas salientes,
     * ambos convergen en B. Si el algoritmo usa BFS bidireccional o considera aristas
     * entrantes, el grafo se trata como conexo. Concepto verificado: conectividad mediante
     * aristas entrantes compartidas.
     */
    static void test_esDisjunto_conexoPorAristasEntrantes() {
        // A->B y C->B: sin BFS bidireccional C no seria alcanzable desde A
        Grafo g = new Grafo(0);
        g.agregarArista("A", "B", "r1");
        g.agregarArista("C", "B", "r2");
        assertIsTrue("esDisjunto: conexo por aristas entrantes devuelve false", !g.esDisjunto());
    }

    // ==================================================================
    // GET VALOR
    // ==================================================================

    /**
     * Verifica que {@code getValor} devuelve el nombre del nodo destino correcto
     * cuando existe una arista con la etiqueta buscada.
     * <p>
     * El nombre del destino debe coincidir exactamente con el registrado en la arista.
     * Concepto verificado: recuperación del objeto de una relación semántica.
     */
    static void test_getValor_relacionExistente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertEqualString("getValor: devuelve el nodo destino correcto",
                "lugar:Ulm", g.getValor("persona:Einstein", "nace_en"));
    }

    /**
     * Verifica que {@code getValor} devuelve {@code null} cuando ninguna arista
     * del nodo origen tiene la etiqueta buscada.
     * <p>
     * La ausencia de la relación debe traducirse en un retorno nulo en lugar de
     * lanzar una excepción. Concepto verificado: manejo de relaciones inexistentes.
     */
    static void test_getValor_relacionInexistente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        assertIsTrue("getValor: relacion inexistente devuelve null",
                g.getValor("persona:Einstein", "trabaja_en") == null);
    }

    /**
     * Verifica que {@code getValor} devuelve {@code null} cuando el nodo sujeto
     * no existe en el grafo.
     * <p>
     * Si el nodo no existe no hay entrada de adyacencia que recorrer, por lo que
     * el resultado debe ser nulo. Concepto verificado: robustez ante nodos inexistentes.
     */
    static void test_getValor_nodoInexistente() {
        Grafo g = new Grafo(0);
        assertIsTrue("getValor: nodo inexistente devuelve null",
                g.getValor("persona:Curie", "nace_en") == null);
    }

    /**
     * Verifica que {@code getValor} devuelve el destino correcto para cada etiqueta
     * cuando un nodo tiene varias aristas salientes con distintas relaciones.
     * <p>
     * La búsqueda debe discriminar por etiqueta y devolver únicamente el destino
     * asociado a la relación solicitada. Concepto verificado: selección correcta entre
     * múltiples aristas salientes.
     */
    static void test_getValor_variosVecinos() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm",    "nace_en");
        g.agregarArista("persona:Einstein", "premio:Nobel", "gana");
        assertEqualString("getValor: con varios vecinos devuelve nace_en correcto",
                "lugar:Ulm", g.getValor("persona:Einstein", "nace_en"));
        assertEqualString("getValor: con varios vecinos devuelve gana correcto",
                "premio:Nobel", g.getValor("persona:Einstein", "gana"));
    }

    // ==================================================================
    // BUSCAR POR RELACION Y VALOR
    // ==================================================================

    /**
     * Verifica que {@code buscarPorRelacionYValor} devuelve una lista con un único
     * sujeto cuando solo un nodo tiene la combinación predicado–objeto indicada.
     * <p>
     * La lista debe contener exactamente el nombre del nodo sujeto que apunta al
     * objeto dado mediante la relación dada. Concepto verificado: consulta de sujetos
     * por predicado y objeto en el grafo semántico.
     */
    static void test_buscarPorRelacionYValor_unResultado() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.buscarPorRelacionYValor("nace_en", "lugar:Ulm");
        assertEqual("buscarPorRelacionYValor: devuelve 1 resultado", 1, resultado.getSize());
        assertEqualString("buscarPorRelacionYValor: el resultado es Einstein",
                "persona:Einstein", resultado.getAt(0));
    }

    /**
     * Verifica que {@code buscarPorRelacionYValor} devuelve todos los sujetos que
     * comparten la misma combinación predicado–objeto, sin omitir ninguno.
     * <p>
     * Cuando Einstein y Lorentz nacen en Ulm y Curie nace en Varsovia, la consulta
     * {@code nace_en / lugar:Ulm} debe devolver exactamente dos resultados.
     * Concepto verificado: recuperación de múltiples sujetos con la misma relación.
     */
    static void test_buscarPorRelacionYValor_variosResultados() {
        // Einstein y Lorentz nacen en Ulm: los dos deben aparecer
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm",      "nace_en");
        g.agregarArista("persona:Lorentz",  "lugar:Ulm",      "nace_en");
        g.agregarArista("persona:Curie",    "lugar:Varsovia",  "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.buscarPorRelacionYValor("nace_en", "lugar:Ulm");
        assertEqual("buscarPorRelacionYValor varios: devuelve 2 resultados", 2, resultado.getSize());
    }

    /**
     * Verifica que {@code buscarPorRelacionYValor} devuelve una lista vacía cuando
     * ningún nodo tiene el objeto especificado para la relación dada.
     * <p>
     * Si nadie tiene {@code nace_en lugar:Paris}, la lista de resultados debe estar
     * vacía, no ser nula. Concepto verificado: ausencia de resultados devuelve
     * lista vacía en lugar de nulo.
     */
    static void test_buscarPorRelacionYValor_sinResultados() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.buscarPorRelacionYValor("nace_en", "lugar:Paris");
        assertEqual("buscarPorRelacionYValor: sin resultados devuelve lista vacia", 0, resultado.getSize());
    }

    /**
     * Verifica que {@code buscarPorRelacionYValor} devuelve una lista vacía cuando
     * la relación (predicado) no existe en ninguna arista del grafo.
     * <p>
     * Si ninguna arista tiene la etiqueta buscada, la lista de sujetos debe estar
     * vacía. Concepto verificado: consulta con predicado inexistente.
     */
    static void test_buscarPorRelacionYValor_relacionInexistente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.buscarPorRelacionYValor("trabaja_en", "lugar:Ulm");
        assertEqual("buscarPorRelacionYValor: relacion inexistente devuelve lista vacia", 0, resultado.getSize());
    }

    // ==================================================================
    // LISTAR VALORES POR RELACION
    // ==================================================================

    /**
     * Verifica que {@code listarValoresPorRelación} devuelve una lista con un único
     * objeto cuando solo existe una arista con la relación dada.
     * <p>
     * La lista debe contener el nombre del nodo destino de esa arista.
     * Concepto verificado: listado de objetos para una relación con un solo valor.
     */
    static void test_listarValoresPorRelacion_unValor() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.listarValoresPorRelación("nace_en");
        assertEqual("listarValoresPorRelacion: devuelve 1 valor", 1, resultado.getSize());
        assertEqualString("listarValoresPorRelacion: el valor es Ulm", "lugar:Ulm", resultado.getAt(0));
    }

    /**
     * Verifica que {@code listarValoresPorRelación} devuelve todos los objetos distintos
     * que aparecen como destino en aristas con la relación dada, sin importar el sujeto.
     * <p>
     * Con tres personas que nacen en lugares diferentes, la lista para {@code nace_en}
     * debe contener tres valores. Concepto verificado: enumeración completa de objetos
     * para un predicado dado.
     */
    static void test_listarValoresPorRelacion_variosValores() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm",         "nace_en");
        g.agregarArista("persona:Curie",    "lugar:Varsovia",    "nace_en");
        g.agregarArista("persona:Newton",   "lugar:Woolsthorpe", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.listarValoresPorRelación("nace_en");
        assertEqual("listarValoresPorRelacion: devuelve 3 valores", 3, resultado.getSize());
    }

    /**
     * Verifica que {@code listarValoresPorRelación} devuelve una lista vacía cuando
     * ninguna arista del grafo tiene la relación buscada.
     * <p>
     * La ausencia de aristas con esa etiqueta debe producir una lista vacía, no nula.
     * Concepto verificado: manejo del predicado inexistente devolviendo lista vacía.
     */
    static void test_listarValoresPorRelacion_relacionInexistente() {
        Grafo g = new Grafo(0);
        g.agregarArista("persona:Einstein", "lugar:Ulm", "nace_en");
        ListaSimplementeEnlazada<String> resultado = g.listarValoresPorRelación("trabaja_en");
        assertEqual("listarValoresPorRelacion: relacion inexistente devuelve lista vacia", 0, resultado.getSize());
    }

    // ==================================================================
    // GET TIPOS DE NODOS
    // ==================================================================

    /**
     * Verifica que {@code getTiposdeNodos} devuelve una lista con un único tipo
     * cuando todos los nodos del grafo comparten el mismo prefijo.
     * <p>
     * El prefijo se extrae como la subcadena anterior al carácter {@code :}.
     * Con dos nodos de tipo {@code persona}, la lista debe contener una sola entrada.
     * Concepto verificado: extracción y deduplicación de prefijos de tipo.
     */
    static void test_getTiposDeNodos_unTipo() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        g.agregarNodo("persona:Curie");
        ListaSimplementeEnlazada<String> tipos = g.getTiposdeNodos();
        assertEqual("getTiposdeNodos: un solo tipo devuelve 1", 1, tipos.getSize());
        assertEqualString("getTiposdeNodos: el tipo es persona", "persona", tipos.getAt(0));
    }

    /**
     * Verifica que {@code getTiposdeNodos} devuelve una entrada por cada prefijo
     * distinto presente en los nombres de los nodos.
     * <p>
     * Con nodos de tipos {@code persona}, {@code lugar} y {@code premio}, la lista
     * debe contener tres elementos distintos. Concepto verificado: enumeración de
     * todos los tipos diferentes presentes en el grafo.
     */
    static void test_getTiposDeNodos_variosTipos() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        g.agregarNodo("lugar:Ulm");
        g.agregarNodo("premio:Nobel");
        ListaSimplementeEnlazada<String> tipos = g.getTiposdeNodos();
        assertEqual("getTiposdeNodos: tres tipos distintos", 3, tipos.getSize());
    }

    /**
     * Verifica que {@code getTiposdeNodos} no incluye duplicados aunque haya varios
     * nodos con el mismo prefijo de tipo.
     * <p>
     * Tres nodos de tipo {@code persona} y uno de tipo {@code lugar} deben producir
     * exactamente dos entradas en la lista de tipos. Concepto verificado: eliminación
     * de duplicados en la lista de tipos.
     */
    static void test_getTiposDeNodos_sinDuplicados() {
        Grafo g = new Grafo(0);
        g.agregarNodo("persona:Einstein");
        g.agregarNodo("persona:Curie");
        g.agregarNodo("persona:Newton");
        g.agregarNodo("lugar:Ulm");
        ListaSimplementeEnlazada<String> tipos = g.getTiposdeNodos();
        assertEqual("getTiposdeNodos: sin duplicados de tipo", 2, tipos.getSize());
    }

    /**
     * Verifica que {@code getTiposdeNodos} maneja correctamente los nodos cuyo nombre
     * no contiene el separador {@code :}, usando el nombre completo como prefijo.
     * <p>
     * Un nodo llamado {@code Einstein} sin prefijo debe aparecer en la lista de tipos
     * con su nombre completo como identificador de tipo. Concepto verificado: manejo
     * de nodos sin prefijo de tipo explícito.
     */
    static void test_getTiposDeNodos_nodoSinPrefijo() {
        // Un nodo sin : devuelve su nombre completo como prefijo
        Grafo g = new Grafo(0);
        g.agregarNodo("Einstein");
        ListaSimplementeEnlazada<String> tipos = g.getTiposdeNodos();
        assertEqual("getTiposdeNodos: nodo sin prefijo cuenta como tipo", 1, tipos.getSize());
        assertEqualString("getTiposdeNodos: nodo sin prefijo devuelve nombre completo",
                "Einstein", tipos.getAt(0));
    }

    // ==================================================================
    // MOTOR DE ASERCIONES (sin JUnit)
    // ==================================================================

    /**
     * Comprueba que dos valores enteros son iguales e imprime el resultado del test.
     * <p>
     * Incrementa {@code totalTests} en uno. Si {@code esperado == actual} registra
     * el test como aprobado mediante {@link #registrarOk(String)}; en caso contrario
     * lo marca como fallido mediante {@link #registrarFallo(String)}, incluyendo en
     * el mensaje los valores esperado y obtenido para facilitar el diagnóstico.
     *
     * @param nombre   descripción del test que se mostrará en la consola.
     * @param esperado valor entero que se espera obtener.
     * @param actual   valor entero que realmente produjo el código bajo prueba.
     */
    static void assertEqual(String nombre, int esperado, int actual) {
        totalTests++;
        if(esperado == actual) registrarOk(nombre);
        else registrarFallo(nombre + " -> esperado: " + esperado + ", obtenido: " + actual);
    }

    /**
     * Comprueba que dos cadenas de texto son iguales e imprime el resultado del test.
     * <p>
     * Incrementa {@code totalTests} en uno. Si {@code esperado.equals(actual)} registra
     * el test como aprobado; en caso contrario lo marca como fallido mostrando ambas
     * cadenas entre comillas simples para identificar diferencias de espaciado o
     * mayúsculas.
     *
     * @param nombre   descripción del test que se mostrará en la consola.
     * @param esperado cadena de texto que se espera obtener.
     * @param actual   cadena de texto que realmente produjo el código bajo prueba.
     */
    static void assertEqualString(String nombre, String esperado, String actual) {
        totalTests++;
        if(esperado.equals(actual)) registrarOk(nombre);
        else registrarFallo(nombre + " -> esperado: '" + esperado + "', obtenido: '" + actual + "'");
    }

    /**
     * Comprueba que una condición booleana es verdadera e imprime el resultado del test.
     * <p>
     * Incrementa {@code totalTests} en uno. Si {@code condicion} es {@code true}
     * registra el test como aprobado; si es {@code false} lo marca como fallido
     * indicando que se esperaba {@code true} y se obtuvo {@code false}.
     *
     * @param nombre    descripción del test que se mostrará en la consola.
     * @param condicion expresión booleana que debe ser {@code true} para que el test pase.
     */
    static void assertIsTrue(String nombre, boolean condicion) {
        totalTests++;
        if(condicion) registrarOk(nombre);
        else          registrarFallo(nombre + " -> esperado: true, obtenido: false");
    }

    /**
     * Registra un test como aprobado, incrementa el contador de aprobados y lo imprime
     * por consola con el prefijo {@code [OK]}.
     *
     * @param n descripción del test aprobado.
     */
    static void registrarOk(String n)    { totalPassed++; System.out.println("  [OK]   " + n); }

    /**
     * Registra un test como fallido, incrementa el contador de fallidos y lo imprime
     * por consola con el prefijo {@code [FAIL]}. El mensaje ya incluye los valores
     * esperado y obtenido, añadidos por el método de aserción que llama a éste.
     *
     * @param n descripción del test fallido con los valores esperado y obtenido.
     */
    static void registrarFallo(String n) { totalFailed++; System.out.println("  [FAIL] " + n); }

    /**
     * Imprime una cabecera de sección en la consola para separar visualmente
     * los grupos de pruebas.
     * <p>
     * La salida tiene el formato:
     * <pre>
     * ==========================================
     *   &lt;titulo&gt;
     * ==========================================
     * </pre>
     * Esto permite identificar fácilmente en la salida a qué grupo pertenece
     * cada resultado de test.
     *
     * @param titulo nombre del grupo de pruebas que se va a ejecutar a continuación.
     */
    static void printHeader(String titulo) {
        System.out.println("\n==========================================");
        System.out.println("  " + titulo);
        System.out.println("==========================================");
    }

    /**
     * Imprime el resumen final de la ejecución de todos los tests.
     * <p>
     * Muestra el número total de pruebas ejecutadas, cuántas aprobaron
     * ({@code OK}) y cuántas fallaron ({@code FAIL}). Si no hubo fallos,
     * informa que todos los tests han pasado; en caso contrario indica que se
     * deben revisar los tests marcados con {@code [FAIL]}.
     */
    static void printResumen() {
        System.out.println("\n==========================================");
        System.out.println("  RESUMEN FINAL");
        System.out.println("==========================================");
        System.out.println("  Total  : " + totalTests);
        System.out.println("  Passed : " + totalPassed + " OK");
        System.out.println("  Failed : " + totalFailed + (totalFailed > 0 ? " FAIL" : ""));
        System.out.println("==========================================");
        if(totalFailed == 0) System.out.println("  Todos los tests han pasado!");
        else                 System.out.println("  Revisa los tests marcados con [FAIL].");
        System.out.println("==========================================\n");
    }
}
