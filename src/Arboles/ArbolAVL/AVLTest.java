package Arboles.ArbolAVL;

import Estructuras.EstructurasReutilizadas.LSE.Iterador;
import Estructuras.EstructurasReutilizadas.LSE.ListaSimplementeEnlazada;

/**
 * Suite de tests manuales para Arboles.ArbolAVL.
 * No requiere JUnit. Ejecutar con el botón ▶️ de IntelliJ.
 *
 * Propiedad clave AVL: |altura_izq - altura_der| <= 1 en cada nodo.
 * Inserción en orden ascendente no genera árbol degenerado (a diferencia del BST).
 */
public class AVLTest {

    private static int totalTests  = 0;
    private static int totalPassed = 0;
    private static int totalFailed = 0;

    /**
     * Punto de entrada principal. Ejecuta todos los grupos de tests en orden,
     * separados por cabeceras descriptivas, y al finalizar imprime el resumen
     * global de resultados.
     *
     * @param args argumentos de línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {

        printHeader("ÁRBOL VACÍO");
        test_avl_vacio_altura0();
        test_avl_vacio_inorden_vacio();

        printHeader("INSERCIÓN Y EQUILIBRIO — caso LL (rotación derecha)");
        test_avl_LL_insercion_ascendente_equilibrado();
        test_avl_LL_altura_menor_que_BST();

        printHeader("INSERCIÓN Y EQUILIBRIO — caso RR (rotación izquierda)");
        test_avl_RR_insercion_descendente_equilibrado();
        test_avl_RR_altura_menor_que_BST();

        printHeader("INSERCIÓN Y EQUILIBRIO — caso LR (rotación doble izq-der)");
        test_avl_LR_equilibrado();

        printHeader("INSERCIÓN Y EQUILIBRIO — caso RL (rotación doble der-izq)");
        test_avl_RL_equilibrado();

        printHeader("INORDEN SIEMPRE ORDENADO");
        test_avl_inorden_ordenado_insercionAscendente();
        test_avl_inorden_ordenado_insercionDescendente();
        test_avl_inorden_ordenado_insercionAleatoria();

        printHeader("RECORRIDOS — suma consistente");
        test_avl_suma_inorden_preorden_postorden_igual();

        printHeader("ALTURA AVL vs BST");
        test_avl_alturaLogaritmica_insercionAscendente();
        test_avl_alturaLogaritmica_insercionDescendente();

        printHeader("PROPIEDADES ESTRUCTURALES");
        test_avl_grado_arbolBalanceado();
        test_avl_subarboles_suma_correcta();

        printHeader("VOLUMEN — 0 al 128 en orden ascendente");
        test_avl_volumen_ascendente_suma();
        test_avl_volumen_ascendente_altura_logaritmica();
        test_avl_volumen_ascendente_inorden_size();
        test_avl_volumen_ascendente_inordenOrdenado();

        printHeader("VOLUMEN — 0 al 128 en orden descendente");
        test_avl_volumen_descendente_suma();
        test_avl_volumen_descendente_altura_logaritmica();

        printResumen();
    }

    // ==================================================================
    // ÁRBOL VACÍO
    // ==================================================================

    /**
     * Verifica que un árbol AVL recién creado, sin ningún elemento insertado,
     * reporta altura 0. El valor esperado es 0 porque la altura de un árbol
     * vacío se define convencionalmente como 0 (sin nodos, no hay niveles).
     * Concepto clave: estado inicial coherente del árbol.
     */
    static void test_avl_vacio_altura0() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        assertEqual("AVL vacío: altura es 0", 0, avl.getAltura());
    }

    /**
     * Verifica que el recorrido inorden de un árbol AVL vacío produce una lista
     * de tamaño 0. El valor esperado es 0 porque no se ha insertado ningún nodo,
     * por lo que la lista resultante del recorrido debe estar vacía.
     * Concepto clave: comportamiento correcto del recorrido sobre estructura vacía.
     */
    static void test_avl_vacio_inorden_vacio() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        assertEqual("AVL vacío: inorden size 0", 0, avl.getListaOrdenadaCentral().getSize());
    }

    // ==================================================================
    // CASO LL — rotación simple derecha
    // ==================================================================

    /**
     * Verifica que al insertar los valores 1, 2 y 3 en orden ascendente, el árbol
     * AVL aplica una rotación simple a la derecha (caso LL) y resulta en altura 2.
     * En un BST sin equilibrado, esta secuencia produciría un árbol degenerado
     * de altura 3 (cadena lineal). El AVL detecta el desequilibrio tras insertar 3
     * y rota para balancear, dejando 2 como raíz con 1 y 3 como hijos.
     * Concepto clave: rotación simple derecha (LL) como mecanismo de reequilibrado.
     */
    static void test_avl_LL_insercion_ascendente_equilibrado() {
        // Insertar 1, 2, 3 en BST daría árbol degenerado (altura 3)
        // En AVL se reequilibra → altura 2
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        avl.add(1); avl.add(2); avl.add(3);
        assertEqual("LL: altura tras insertar 1,2,3 → 2 (reequilibrado)", 2, avl.getAltura());
    }

    /**
     * Verifica que al insertar los valores del 1 al 7 en orden ascendente, la
     * altura resultante del árbol AVL es menor que 7. Un BST sin equilibrado
     * con esta secuencia degeneraría a una lista enlazada de altura 7. El AVL
     * aplica rotaciones sucesivas para mantener la propiedad de balance,
     * consiguiendo una altura logarítmica.
     * Concepto clave: las rotaciones LL evitan la degradación lineal del árbol.
     */
    static void test_avl_LL_altura_menor_que_BST() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 1; i <= 7; i++) avl.add(i);
        assertIsTrue("LL: altura AVL < 7 (BST daría 7)", avl.getAltura() < 7);
    }

    // ==================================================================
    // CASO RR — rotación simple izquierda
    // ==================================================================

    /**
     * Verifica que al insertar los valores 3, 2 y 1 en orden descendente, el árbol
     * AVL aplica una rotación simple a la izquierda (caso RR) y resulta en altura 2.
     * La secuencia 3→2→1 produce desequilibrio hacia la izquierda; el AVL rota
     * para dejar 2 como raíz con 3 y 1 como hijos, restaurando el balance.
     * Concepto clave: rotación simple izquierda (RR) como mecanismo de reequilibrado.
     */
    static void test_avl_RR_insercion_descendente_equilibrado() {
        // Insertar 3, 2, 1 → rotación RR
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        avl.add(3); avl.add(2); avl.add(1);
        assertEqual("RR: altura tras insertar 3,2,1 → 2 (reequilibrado)", 2, avl.getAltura());
    }

    /**
     * Verifica que al insertar los valores del 7 al 1 en orden descendente, la
     * altura resultante del árbol AVL es menor que 7. Un BST con esta secuencia
     * degeneraría a una cadena lineal de altura 7. El AVL aplica rotaciones RR
     * para mantener el árbol compacto y balanceado.
     * Concepto clave: las rotaciones RR previenen la degradación ante inserciones descendentes.
     */
    static void test_avl_RR_altura_menor_que_BST() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 7; i >= 1; i--) avl.add(i);
        assertIsTrue("RR: altura AVL < 7 (BST daría 7)", avl.getAltura() < 7);
    }

    // ==================================================================
    // CASO LR — rotación doble izquierda-derecha
    // ==================================================================

    /**
     * Verifica que al insertar los valores 3, 1 y 2 el árbol AVL aplica una
     * rotación doble izquierda-derecha (caso LR) y queda con altura 2.
     * La secuencia provoca un desequilibrio de tipo LR: el subárbol izquierdo
     * crece hacia la derecha. El AVL resuelve esto con dos rotaciones: primero
     * una rotación izquierda sobre el hijo izquierdo y luego una rotación derecha
     * sobre la raíz. Adicionalmente se verifica que el inorden produce [1, 2, 3],
     * confirmando que las rotaciones no alteran el orden lógico de los elementos.
     * Concepto clave: rotación doble LR y conservación del orden BST tras las rotaciones.
     */
    static void test_avl_LR_equilibrado() {
        // Insertar 3, 1, 2 provoca caso LR
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        avl.add(3); avl.add(1); avl.add(2);
        assertEqual("LR: altura tras insertar 3,1,2 → 2 (reequilibrado)", 2, avl.getAltura());
        // Verificar inorden correcto tras rotación doble
        ListaSimplementeEnlazada<Integer> lista = avl.getListaOrdenadaCentral();
        assertIsTrue("LR: inorden correcto [1,2,3]", listaOrdenada(lista));
    }

    // ==================================================================
    // CASO RL — rotación doble derecha-izquierda
    // ==================================================================

    /**
     * Verifica que al insertar los valores 1, 3 y 2 el árbol AVL aplica una
     * rotación doble derecha-izquierda (caso RL) y queda con altura 2.
     * La secuencia provoca un desequilibrio de tipo RL: el subárbol derecho
     * crece hacia la izquierda. El AVL resuelve esto con dos rotaciones: primero
     * una rotación derecha sobre el hijo derecho y luego una rotación izquierda
     * sobre la raíz. Se verifica también que el inorden sigue siendo [1, 2, 3],
     * garantizando la integridad del orden BSP tras las rotaciones.
     * Concepto clave: rotación doble RL y conservación de la propiedad de búsqueda.
     */
    static void test_avl_RL_equilibrado() {
        // Insertar 1, 3, 2 provoca caso RL
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        avl.add(1); avl.add(3); avl.add(2);
        assertEqual("RL: altura tras insertar 1,3,2 → 2 (reequilibrado)", 2, avl.getAltura());
        assertIsTrue("RL: inorden correcto [1,2,3]", listaOrdenada(avl.getListaOrdenadaCentral()));
    }

    // ==================================================================
    // INORDEN SIEMPRE ORDENADO
    // ==================================================================

    /**
     * Verifica que el recorrido inorden de un AVL con 15 nodos insertados en
     * orden ascendente (1 al 15) produce una lista estrictamente ordenada de
     * menor a mayor. A pesar de que las rotaciones reorganizan la estructura
     * interna del árbol, el recorrido inorden siempre visita los nodos en el
     * orden definido por la relación de comparación del BSP subyacente.
     * Concepto clave: invariante inorden del BSP se preserva tras cualquier rotación AVL.
     */
    static void test_avl_inorden_ordenado_insercionAscendente() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 1; i <= 15; i++) avl.add(i);
        assertIsTrue("Inorden ascendente: siempre ordenado", listaOrdenada(avl.getListaOrdenadaCentral()));
    }

    /**
     * Verifica que el recorrido inorden de un AVL con 15 nodos insertados en
     * orden descendente (15 al 1) produce una lista ordenada de menor a mayor.
     * Este caso ejercita intensamente las rotaciones RR, que reorganizan la
     * estructura interna del árbol; sin embargo, el inorden debe seguir siendo
     * monótonamente creciente, demostrando que las rotaciones solo cambian la
     * forma estructural y no el orden lógico de los datos.
     * Concepto clave: las rotaciones no alteran el orden inorden del árbol.
     */
    static void test_avl_inorden_ordenado_insercionDescendente() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 15; i >= 1; i--) avl.add(i);
        assertIsTrue("Inorden descendente: siempre ordenado", listaOrdenada(avl.getListaOrdenadaCentral()));
    }

    /**
     * Verifica que el recorrido inorden de un AVL con 9 nodos insertados en
     * un orden arbitrario ({8, 3, 10, 1, 6, 14, 4, 7, 13}) produce una lista
     * ordenada de menor a mayor. La inserción desordenada puede provocar
     * combinaciones de rotaciones LL, RR, LR y RL; en todos los casos el
     * inorden debe reflejar el orden numérico ascendente de los valores.
     * Concepto clave: el inorden es una propiedad robusta del árbol BSP,
     * independiente del orden de inserción y del tipo de rotaciones aplicadas.
     */
    static void test_avl_inorden_ordenado_insercionAleatoria() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        int[] vals = {8, 3, 10, 1, 6, 14, 4, 7, 13};
        for (int v : vals) avl.add(v);
        assertIsTrue("Inorden aleatorio: siempre ordenado", listaOrdenada(avl.getListaOrdenadaCentral()));
    }

    // ==================================================================
    // SUMA CONSISTENTE EN LOS 3 RECORRIDOS
    // ==================================================================

    /**
     * Verifica que la suma de los valores obtenidos por los recorridos inorden,
     * preorden y postorden es idéntica para el mismo árbol. Se insertan los
     * valores {5, 3, 7, 1, 4, 6, 8} y se suman las tres listas resultantes.
     * Las tres sumas deben coincidir porque los tres recorridos visitan exactamente
     * los mismos nodos, solo en distinto orden; por tanto, la suma aritmética de
     * los valores es invariante al tipo de recorrido.
     * Concepto clave: los recorridos inorden, preorden y postorden son permutaciones
     * de los mismos nodos; la suma es una invariante de conjunto, no de orden.
     */
    static void test_avl_suma_inorden_preorden_postorden_igual() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        int[] vals = {5, 3, 7, 1, 4, 6, 8};
        for (int v : vals) avl.add(v);
        int sumaIn   = sumarLista(avl.getListaOrdenadaCentral());
        int sumaPre  = sumarLista(avl.getListaPreOrden());
        int sumaPost = sumarLista(avl.getListaPostOrden());
        assertIsTrue("AVL: suma inorden == preorden == postorden",
                sumaIn == sumaPre && sumaPre == sumaPost);
    }

    // ==================================================================
    // ALTURA AVL vs BST
    // ==================================================================

    /**
     * Verifica que al insertar 15 nodos en orden ascendente (1 al 15), la altura
     * del árbol AVL resultante es como máximo 5. Un BST sin equilibrado con esta
     * secuencia produciría un árbol degenerado de altura 15. La altura máxima
     * teórica de un AVL con n nodos es aproximadamente 1.44 * log2(n); para 15
     * nodos eso equivale a ≈ 5.7, por lo que la cota de 5 es ajustada y válida.
     * Concepto clave: la altura de un AVL crece de forma logarítmica con respecto
     * al número de nodos, garantizando operaciones O(log n).
     */
    static void test_avl_alturaLogaritmica_insercionAscendente() {
        // Con 15 nodos en orden ascendente, BST daría altura 15, AVL debe dar <= 5
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 1; i <= 15; i++) avl.add(i);
        assertIsTrue("AVL altura logarítmica ascendente: <= 5 para 15 nodos", avl.getAltura() <= 5);
    }

    /**
     * Verifica que al insertar 15 nodos en orden descendente (15 al 1), la altura
     * del árbol AVL resultante es como máximo 5. Al igual que con la inserción
     * ascendente, la inserción descendente provoca el mayor número posible de
     * rotaciones, pero el resultado final debe igualmente ser un árbol de altura
     * logarítmica, demostrando la simetría del mecanismo de equilibrado del AVL.
     * Concepto clave: el equilibrado AVL es simétrico; funciona igual de bien
     * para secuencias ascendentes y descendentes.
     */
    static void test_avl_alturaLogaritmica_insercionDescendente() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 15; i >= 1; i--) avl.add(i);
        assertIsTrue("AVL altura logarítmica descendente: <= 5 para 15 nodos", avl.getAltura() <= 5);
    }

    // ==================================================================
    // PROPIEDADES ESTRUCTURALES
    // ==================================================================

    /**
     * Verifica que un árbol AVL construido con los valores {4, 2, 6, 1, 3, 5, 7}
     * —que forman un árbol binario completo y perfecto— tiene grado 2. El grado
     * de un árbol se define como el número máximo de hijos de cualquier nodo;
     * en un árbol binario perfecto todos los nodos internos tienen exactamente
     * 2 hijos, por lo que el grado es 2. Esta secuencia de inserción produce
     * directamente el árbol equilibrado sin necesidad de rotaciones.
     * Concepto clave: grado máximo de un árbol binario es 2; un árbol binario
     * perfecto lo alcanza en todos sus nodos internos.
     */
    static void test_avl_grado_arbolBalanceado() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        avl.add(4); avl.add(2); avl.add(6); avl.add(1); avl.add(3); avl.add(5); avl.add(7);
        assertEqual("AVL grado: árbol perfecto → grado 2", 2, avl.getGrado());
    }

    /**
     * Verifica que la suma de todos los valores almacenados en un AVL con los
     * enteros del 1 al 7 es 28. El valor 28 = 1+2+3+4+5+6+7 = 7*(7+1)/2 se
     * obtiene por la fórmula de la suma de los primeros n naturales. Este test
     * confirma que el árbol almacena todos los elementos insertados sin pérdidas
     * ni duplicados, independientemente de las rotaciones aplicadas.
     * Concepto clave: las rotaciones AVL conservan todos los nodos; ningún
     * elemento se pierde ni se duplica durante el reequilibrado.
     */
    static void test_avl_subarboles_suma_correcta() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 1; i <= 7; i++) avl.add(i);
        int total = sumarLista(avl.getListaOrdenadaCentral());
        assertEqual("AVL subárboles: suma total 1..7 → 28", 28, total);
    }

    // ==================================================================
    // VOLUMEN 0..128 ASCENDENTE
    // ==================================================================

    /**
     * Verifica que al insertar los 129 enteros del 0 al 128 en orden ascendente,
     * la suma de todos los valores almacenados es 8256. El valor esperado se
     * calcula como la suma de la progresión aritmética: 128*(128+1)/2 = 8256.
     * Este test de volumen comprueba que el árbol mantiene la integridad de los
     * datos tras un elevado número de rotaciones consecutivas.
     * Concepto clave: integridad de datos a gran escala; las rotaciones AVL
     * no eliminan ni alteran los valores almacenados.
     */
    static void test_avl_volumen_ascendente_suma() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 0; i <= 128; i++) avl.add(i);
        assertEqual("AVL volumen ascendente: suma es 8256", 8256, sumarLista(avl.getListaOrdenadaCentral()));
    }

    /**
     * Verifica que al insertar los 129 enteros del 0 al 128 en orden ascendente,
     * la altura del árbol resultante es como máximo 15. Un BST sin equilibrado
     * con esta secuencia alcanzaría altura 129. La cota de 15 es generosa
     * respecto al mínimo teórico (log2(129) ≈ 7), pero garantiza que el árbol
     * no degenera. Adicionalmente imprime la altura real para inspección visual.
     * Concepto clave: escalabilidad del AVL; mantiene altura O(log n) incluso
     * con secuencias de inserción perfectamente ordenadas.
     */
    static void test_avl_volumen_ascendente_altura_logaritmica() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 0; i <= 128; i++) avl.add(i);
        // BST daría 129, AVL debe dar aproximadamente log2(129) ≈ 7-8
        assertIsTrue("AVL volumen ascendente: altura << 129 (logarítmica)", avl.getAltura() <= 15);
        System.out.println("    → Altura AVL con 129 nodos en orden ascendente: " + avl.getAltura());
    }

    /**
     * Verifica que al insertar los 129 enteros del 0 al 128 en orden ascendente,
     * el recorrido inorden produce exactamente 129 elementos. El tamaño esperado
     * es 129 porque se insertan los enteros 0, 1, 2, ..., 128, que son 129 valores
     * distintos. Este test confirma que ningún nodo se pierde durante las
     * rotaciones de volumen.
     * Concepto clave: cardinalidad del árbol; cada elemento insertado ocupa
     * exactamente un nodo, preservado a lo largo de todas las rotaciones.
     */
    static void test_avl_volumen_ascendente_inorden_size() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 0; i <= 128; i++) avl.add(i);
        assertEqual("AVL volumen ascendente: inorden size 129", 129, avl.getListaOrdenadaCentral().getSize());
    }

    /**
     * Verifica que al insertar los 129 enteros del 0 al 128 en orden ascendente,
     * el recorrido inorden produce una lista ordenada de menor a mayor. Con este
     * volumen de datos el AVL realiza múltiples rotaciones en cascada; este test
     * comprueba que ninguna de ellas rompe la propiedad de orden del recorrido
     * inorden.
     * Concepto clave: robustez del invariante inorden bajo alta carga de rotaciones.
     */
    static void test_avl_volumen_ascendente_inordenOrdenado() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 0; i <= 128; i++) avl.add(i);
        assertIsTrue("AVL volumen ascendente: inorden ordenado", listaOrdenada(avl.getListaOrdenadaCentral()));
    }

    // ==================================================================
    // VOLUMEN 0..128 DESCENDENTE
    // ==================================================================

    /**
     * Verifica que al insertar los 129 enteros del 128 al 0 en orden descendente,
     * la suma de todos los valores almacenados es 8256. El valor esperado es
     * idéntico al caso ascendente (128*(128+1)/2 = 8256) porque el conjunto de
     * valores es el mismo. La inserción descendente maximiza las rotaciones RR;
     * este test comprueba que tampoco en ese caso se pierden elementos.
     * Concepto clave: la suma total es invariante al orden de inserción;
     * solo depende del conjunto de elementos insertados.
     */
    static void test_avl_volumen_descendente_suma() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 128; i >= 0; i--) avl.add(i);
        assertEqual("AVL volumen descendente: suma es 8256", 8256, sumarLista(avl.getListaOrdenadaCentral()));
    }

    /**
     * Verifica que al insertar los 129 enteros del 128 al 0 en orden descendente,
     * la altura del árbol resultante es como máximo 15. La inserción descendente
     * es el peor caso para un BST (degeneraría a altura 129), pero el AVL debe
     * mantener una altura logarítmica equivalente a la del caso ascendente,
     * demostrando la robustez simétrica del mecanismo de equilibrado.
     * Adicionalmente imprime la altura real para inspección visual.
     * Concepto clave: el AVL garantiza O(log n) independientemente de si la
     * secuencia es ascendente o descendente.
     */
    static void test_avl_volumen_descendente_altura_logaritmica() {
        ArbolAVL<Integer> avl = new ArbolAVL<Integer>();
        for (int i = 128; i >= 0; i--) avl.add(i);
        assertIsTrue("AVL volumen descendente: altura logarítmica", avl.getAltura() <= 15);
        System.out.println("    → Altura AVL con 129 nodos en orden descendente: " + avl.getAltura());
    }

    // ==================================================================
    // UTILIDADES
    // ==================================================================

    /**
     * Calcula la suma aritmética de todos los enteros contenidos en una lista
     * simplemente enlazada. Recorre la lista de principio a fin mediante su
     * iterador, acumulando cada elemento en una variable inicializada a 0.
     *
     * @param lista la lista de enteros cuyos valores se desean sumar; puede estar vacía.
     * @return la suma de todos los elementos de la lista; 0 si la lista está vacía.
     */
    static int sumarLista(ListaSimplementeEnlazada<Integer> lista) {
        Iterador<Integer> it = lista.getIterador();
        int suma = 0;
        while (it.hasNext()) suma += it.next();
        return suma;
    }

    /**
     * Determina si los enteros de una lista simplemente enlazada están ordenados
     * de forma no decreciente (es decir, cada elemento es mayor o igual que el
     * anterior). El algoritmo recorre la lista una sola vez manteniendo el valor
     * del elemento anterior; si en algún momento el elemento actual es estrictamente
     * menor que el anterior, devuelve {@code false} inmediatamente. Una lista vacía
     * o de un solo elemento se considera ordenada.
     *
     * @param lista la lista de enteros a verificar; puede estar vacía.
     * @return {@code true} si la lista está ordenada de forma no decreciente;
     *         {@code false} en caso contrario.
     */
    static boolean listaOrdenada(ListaSimplementeEnlazada<Integer> lista) {
        Iterador<Integer> it = lista.getIterador();
        int anterior = Integer.MIN_VALUE;
        while (it.hasNext()) {
            int actual = it.next();
            if (actual < anterior) return false;
            anterior = actual;
        }
        return true;
    }

    // ==================================================================
    // MOTOR DE ASERCIONES
    // ==================================================================

    /**
     * Verifica que el valor entero {@code actual} es igual al valor entero
     * {@code esperado}. Incrementa el contador global de tests y, según el
     * resultado, delega en {@link #registrarOk(String)} o en
     * {@link #registrarFallo(String)} para actualizar los contadores de
     * tests pasados y fallidos e imprimir el resultado en consola.
     *
     * @param nombre   nombre descriptivo del test; se incluye en el mensaje de salida.
     * @param esperado el valor entero que se espera obtener.
     * @param actual   el valor entero producido por el código bajo prueba.
     */
    static void assertEqual(String nombre, int esperado, int actual) {
        totalTests++;
        if (esperado == actual) registrarOk(nombre);
        else registrarFallo(nombre + " → esperado: " + esperado + ", obtenido: " + actual);
    }

    /**
     * Verifica que la condición booleana {@code c} es {@code true}. Incrementa el
     * contador global de tests y, según el resultado, delega en
     * {@link #registrarOk(String)} o en {@link #registrarFallo(String)} para
     * actualizar los contadores e imprimir el resultado en consola. Se usa cuando
     * la propiedad bajo prueba no puede expresarse directamente como igualdad de
     * enteros, por ejemplo comparaciones de orden o verificaciones sobre listas.
     *
     * @param nombre nombre descriptivo del test; se incluye en el mensaje de salida.
     * @param c      la condición que debe ser {@code true} para que el test pase.
     */
    static void assertIsTrue(String nombre, boolean c) {
        totalTests++;
        if (c) registrarOk(nombre);
        else registrarFallo(nombre + " → esperado: true, obtenido: false");
    }

    /**
     * Verifica que la condición booleana {@code c} es {@code false}. Incrementa el
     * contador global de tests y, según el resultado, delega en
     * {@link #registrarOk(String)} o en {@link #registrarFallo(String)} para
     * actualizar los contadores e imprimir el resultado en consola. Es el
     * complemento lógico de {@link #assertIsTrue(String, boolean)} y se usa cuando
     * se desea expresar explícitamente que algo NO debe ocurrir.
     *
     * @param nombre nombre descriptivo del test; se incluye en el mensaje de salida.
     * @param c      la condición que debe ser {@code false} para que el test pase.
     */
    static void assertIsFalse(String nombre, boolean c) {
        totalTests++;
        if (!c) registrarOk(nombre);
        else registrarFallo(nombre + " → esperado: false, obtenido: true");
    }

    /**
     * Registra un test como superado: incrementa {@code totalPassed} e imprime
     * la etiqueta {@code [OK]} seguida del nombre del test en la salida estándar.
     *
     * @param n nombre descriptivo del test que ha pasado.
     */
    static void registrarOk(String n)    { totalPassed++; System.out.println("  [OK]   " + n); }

    /**
     * Registra un test como fallido: incrementa {@code totalFailed} e imprime
     * la etiqueta {@code [FAIL]} seguida del nombre del test (que incluye los
     * valores esperado y obtenido) en la salida estándar.
     *
     * @param n nombre descriptivo del test fallido, incluyendo detalle del error.
     */
    static void registrarFallo(String n) { totalFailed++; System.out.println("  [FAIL] " + n); }

    /**
     * Imprime en la salida estándar una cabecera visual delimitada que indica el
     * inicio de un nuevo grupo de tests. El formato es:
     * <pre>
     * ══════════════════════════════════════════
     *   {titulo}
     * ══════════════════════════════════════════
     * </pre>
     * Sirve para organizar visualmente la salida de la suite por categorías
     * temáticas (árbol vacío, casos LL/RR/LR/RL, volumen, etc.).
     *
     * @param titulo texto descriptivo del grupo de tests que comienza a continuación.
     */
    static void printHeader(String titulo) {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  " + titulo);
        System.out.println("══════════════════════════════════════════");
    }

    /**
     * Imprime en la salida estándar el resumen final de la ejecución de la suite
     * completa. El formato muestra el total de tests ejecutados, el número de
     * tests pasados y el número de tests fallidos. Al final incluye un mensaje
     * de éxito si todos los tests pasaron, o una indicación de revisión si alguno
     * falló. Ejemplo de salida:
     * <pre>
     * ══════════════════════════════════════════
     *   RESUMEN FINAL
     * ══════════════════════════════════════════
     *   Total  : 22
     *   Passed : 22
     *   Failed : 0false
     * ══════════════════════════════════════════
     * ¡Todos los tests han pasado!
     * ══════════════════════════════════════════
     * </pre>
     */
    static void printResumen() {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  RESUMEN FINAL");
        System.out.println("══════════════════════════════════════════");
        System.out.println("  Total  : " + totalTests);
        System.out.println("  Passed : " + totalPassed );
        System.out.println("  Failed : " + totalFailed + (totalFailed > 0 ));
        System.out.println("══════════════════════════════════════════");
        if (totalFailed == 0) System.out.println("¡Todos los tests han pasado!");
        else                  System.out.println(" Revisa los tests marcados [FAIL].");
        System.out.println("══════════════════════════════════════════\n");
    }
}
