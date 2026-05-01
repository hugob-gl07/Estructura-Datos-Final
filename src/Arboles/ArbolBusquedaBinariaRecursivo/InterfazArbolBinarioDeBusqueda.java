package Arboles.ArbolBusquedaBinariaRecursivo;

/**
 * Contrato (interfaz) que define todas las operaciones disponibles para un
 * Árbol Binario de Búsqueda (BST) genérico y recursivo.
 *
 * <p><b>¿Qué es un BST?</b><br>
 * Un Árbol Binario de Búsqueda es una estructura en la que, para cada nodo N:
 * <ul>
 *   <li>Todos los valores del <b>subárbol izquierdo</b> son <b>menores</b> que N.</li>
 *   <li>Todos los valores del <b>subárbol derecho</b> son <b>mayores o iguales</b> que N.</li>
 * </ul>
 * Esto garantiza búsquedas, inserciones y eliminaciones en O(log n) para árboles balanceados.</p>
 *
 * <p><b>¿Por qué interfaz?</b><br>
 * Al separar el contrato (interfaz) de la implementación (clase abstracta), podemos
 * cambiar o extender la implementación interna sin romper el código que usa el árbol.</p>
 *
 * <p><b>Restricción de tipo:</b><br>
 * {@code T extends Comparable<T>} obliga a que los elementos sean comparables entre sí,
 * condición imprescindible para mantener el orden BST en cada inserción.</p>
 *
 * @param <T> Tipo de dato almacenado. Debe implementar {@link Comparable} para poder
 *            determinar si un elemento va a la izquierda o a la derecha en el árbol.
 */
public interface InterfazArbolBinarioDeBusqueda<T extends Comparable<T>> {

    /**
     * Inserta un nuevo elemento en el árbol respetando la propiedad BST.
     *
     * <p><b>Algoritmo:</b>
     * <ol>
     *   <li>Si el árbol está vacío, el nuevo elemento se convierte en la raíz.</li>
     *   <li>Si el elemento es <b>menor</b> que el nodo actual → se inserta recursivamente
     *       en el <b>subárbol izquierdo</b>.</li>
     *   <li>Si el elemento es <b>mayor o igual</b> que el nodo actual → se inserta
     *       recursivamente en el <b>subárbol derecho</b>.</li>
     *   <li>La recursión termina cuando se encuentra un enlace {@code null} (posición libre).</li>
     * </ol>
     * </p>
     *
     * @param elemento Valor a insertar. No debe ser {@code null} (las subclases pueden
     *                 lanzar {@link IllegalArgumentException} si lo es).
     */
    void add(T elemento);

    /**
     * Calcula el grado máximo del árbol, es decir, el mayor número de hijos
     * que tiene cualquier nodo individual de la estructura.
     *
     * <p><b>Valores posibles:</b>
     * <ul>
     *   <li>0 → árbol vacío o con un único nodo (hoja sin hijos).</li>
     *   <li>1 → ningún nodo tiene más de un hijo (árbol degenerado o con pocos nodos).</li>
     *   <li>2 → al menos un nodo tiene dos hijos (caso más frecuente en BST).</li>
     * </ul>
     * </p>
     *
     * @return Número entero entre 0 y 2 representando el grado máximo del árbol.
     */
    int getGrado();

    /**
     * Calcula la altura del árbol, definida como el número de aristas en el
     * camino más largo desde la raíz hasta cualquier hoja.
     *
     * <p><b>Convenio de altura:</b>
     * <ul>
     *   <li>Árbol vacío (raíz {@code null}) → altura {@code -1}.</li>
     *   <li>Árbol con solo la raíz (hoja) → altura {@code 0}.</li>
     *   <li>Cada nivel adicional suma 1 a la altura.</li>
     * </ul>
     * Este convenio permite que la fórmula recursiva
     * {@code 1 + max(alturaIzq, alturaDer)} funcione correctamente incluso
     * cuando un subárbol es nulo.</p>
     *
     * @return Altura del árbol. {@code -1} si el árbol está vacío, {@code 0} si
     *         solo existe la raíz.
     */
    int getAltura();

    /**
     * Determina si el árbol es <b>homogéneo</b> (también llamado árbol lleno o
     * árbol 2-árbol).
     *
     * <p><b>Definición:</b> Un árbol es homogéneo si y solo si <b>cada nodo</b>
     * tiene exactamente <b>0 o 2 hijos</b>; nunca exactamente 1 hijo.</p>
     *
     * <p><b>Ejemplos:</b>
     * <pre>
     *     Homogéneo:        No homogéneo:
     *         5                  5
     *        / \                /
     *       3   7              3
     *      / \
     *     1   4
     * </pre>
     * </p>
     *
     * @return {@code true} si todos los nodos tienen 0 o 2 hijos; {@code false}
     *         si algún nodo tiene exactamente 1 hijo.
     */
    boolean isArbolHomogeneo();

    /**
     * Determina si el árbol es <b>completo</b> (también llamado árbol perfecto).
     *
     * <p><b>Definición:</b> Un árbol es completo si <b>todos</b> sus niveles están
     * totalmente llenos. Para una altura {@code h}, el número exacto de nodos debe
     * ser {@code 2^(h+1) - 1}.</p>
     *
     * <p><b>Ejemplos:</b>
     * <pre>
     *   Completo (h=2, 7 nodos):    No completo (h=2, 5 nodos):
     *          5                           5
     *        /   \                        / \
     *       3     7                      3   7
     *      / \   / \                    / \
     *     1   4 6   9                  1   4
     * </pre>
     * </p>
     *
     * @return {@code true} si el árbol es perfecto (todos los niveles llenos);
     *         {@code false} en caso contrario.
     */
    boolean isArbolCompleto();

    /**
     * Determina si el árbol es <b>casi completo</b> (también llamado árbol
     * cuasi-completo o heap-complete).
     *
     * <p><b>Definición:</b> Un árbol es casi completo si:
     * <ol>
     *   <li>Todos los niveles excepto el último están totalmente llenos.</li>
     *   <li>El último nivel se llena de <b>izquierda a derecha</b> sin huecos.</li>
     * </ol>
     * Esta propiedad es la que exige la estructura interna de un montículo (heap).</p>
     *
     * <p><b>Algoritmo de detección:</b> Se simula la numeración de nodos como si
     * fueran un array (raíz=0, hijo_izq=2i+1, hijo_der=2i+2). Si algún índice
     * supera el total de nodos, hay un hueco y el árbol no es casi completo.</p>
     *
     * @return {@code true} si el árbol es casi completo; {@code false} si hay
     *         algún hueco en el último nivel o si los niveles intermedios no están llenos.
     */
    boolean isArbolCasiCompleto();

    /**
     * Genera una lista con los elementos del árbol en recorrido <b>Pre-Orden</b>
     * (Raíz → Izquierda → Derecha).
     *
     * <p><b>Orden de visita:</b> Se procesa primero la raíz, luego recursivamente
     * todo el subárbol izquierdo y, por último, todo el subárbol derecho.</p>
     *
     * <p><b>Uso típico:</b> Serializar o clonar la estructura del árbol, ya que
     * insertar los elementos en el orden Pre-Orden en un nuevo árbol reproduce
     * exactamente la misma forma.</p>
     *
     * @return Lista con los elementos en orden Raíz-Izq-Der. La lista está vacía
     *         si el árbol no contiene ningún nodo.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaPreOrden();

    /**
     * Genera una lista con los elementos del árbol en recorrido <b>Post-Orden</b>
     * (Izquierda → Derecha → Raíz).
     *
     * <p><b>Orden de visita:</b> Se procesan primero los subárboles izquierdo y
     * derecho (en ese orden) y, por último, la raíz del nivel actual.</p>
     *
     * <p><b>Uso típico:</b> Liberar memoria (eliminar nodos hijos antes que el padre),
     * evaluar expresiones matemáticas en notación postfija, o calcular tamaños de
     * subárboles de abajo hacia arriba.</p>
     *
     * @return Lista con los elementos en orden Izq-Der-Raíz. La lista está vacía
     *         si el árbol no contiene ningún nodo.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaPostOrden();

    /**
     * Genera una lista con los elementos del árbol en recorrido <b>In-Orden</b>
     * (Izquierda → Raíz → Derecha), también llamado Orden Central.
     *
     * <p><b>Propiedad fundamental del BST:</b> Gracias a la propiedad de orden del
     * árbol binario de búsqueda, este recorrido siempre devuelve los elementos
     * <b>en orden ascendente</b>, sin necesidad de ordenarlos explícitamente.</p>
     *
     * <p><b>Uso típico:</b> Obtener todos los elementos ordenados, verificar que el
     * árbol mantiene la propiedad BST, o mostrar los datos al usuario.</p>
     *
     * @return Lista con todos los elementos del árbol ordenados de menor a mayor.
     *         La lista está vacía si el árbol no contiene ningún nodo.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaOrdenCentral();

    /**
     * Recupera todos los elementos que se encuentran en un nivel (profundidad)
     * específico del árbol.
     *
     * <p><b>Definición de nivel:</b> La raíz está en el nivel 0. Sus hijos están
     * en el nivel 1, los nietos en el nivel 2, y así sucesivamente.</p>
     *
     * <p><b>Algoritmo:</b> Se desciende recursivamente restando 1 al nivel en cada
     * llamada. Cuando {@code nivel == 0} se alcanza la profundidad buscada y se
     * añade el nodo actual a la lista de resultados.</p>
     *
     * @param nivel Profundidad del árbol cuyos nodos se desean obtener.
     *              {@code 0} devuelve únicamente la raíz; valores negativos
     *              producirán una lista vacía.
     * @return Lista con todos los elementos situados exactamente en esa profundidad.
     *         La lista estará vacía si el nivel supera la altura del árbol.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaDatosNivel(int nivel);

    /**
     * Traza el camino desde la raíz hasta el nodo que contiene el valor {@code destino}.
     *
     * <p><b>Algoritmo (backtracking):</b>
     * <ol>
     *   <li>Se añade el nodo actual a la lista de camino.</li>
     *   <li>Si el nodo actual <b>es</b> el destino, se devuelve {@code true} (éxito).</li>
     *   <li>Se intenta encontrar el destino recursivamente en el subárbol izquierdo.</li>
     *   <li>Si no se encontró, se intenta en el subárbol derecho.</li>
     *   <li>Si tampoco se encontró en ninguno de los dos, se <b>elimina</b> el nodo actual
     *       de la lista (retroceso / backtracking) y se devuelve {@code false}.</li>
     * </ol>
     * El resultado final es la secuencia exacta de nodos visitados desde la raíz
     * hasta el objetivo, sin nodos "muertos".</p>
     *
     * @param destino Valor del nodo que se desea alcanzar. Si no existe en el árbol,
     *                el método devuelve una lista vacía.
     * @return Lista con los valores de los nodos en el camino raíz→destino (inclusive).
     *         Lista vacía si el árbol está vacío o si el destino no existe.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getCamino(T destino);

    /**
     * Devuelve una representación funcional del subárbol izquierdo de la raíz.
     *
     * <p><b>Contenido:</b> El subárbol izquierdo contiene todos los valores que son
     * <b>menores</b> que la raíz del árbol original (propiedad BST).</p>
     *
     * <p><b>Advertencia:</b> En la implementación base ({@code ArbolBinarioBusquedaRecursivo}),
     * el objeto devuelto comparte los mismos nodos que el árbol original; no es
     * una copia profunda. Las subclases concretas sí realizan copia profunda
     * reinsertando todos los elementos en un nuevo árbol.</p>
     *
     * @return Árbol que representa la rama izquierda de la raíz actual.
     *         Si la raíz no tiene hijo izquierdo, devuelve un árbol vacío.
     */
    InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda();

    /**
     * Devuelve una representación funcional del subárbol derecho de la raíz.
     *
     * <p><b>Contenido:</b> El subárbol derecho contiene todos los valores que son
     * <b>mayores o iguales</b> que la raíz del árbol original (propiedad BST).</p>
     *
     * <p><b>Advertencia:</b> En la implementación base ({@code ArbolBinarioBusquedaRecursivo}),
     * el objeto devuelto comparte los mismos nodos que el árbol original; no es
     * una copia profunda. Las subclases concretas sí realizan copia profunda
     * reinsertando todos los elementos en un nuevo árbol.</p>
     *
     * @return Árbol que representa la rama derecha de la raíz actual.
     *         Si la raíz no tiene hijo derecho, devuelve un árbol vacío.
     */
    InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha();

    /**
     * Elimina el nodo que contiene el valor {@code elemento} del árbol,
     * reestructurando los enlaces para mantener la propiedad BST.
     *
     * <p><b>Tres casos de eliminación:</b>
     * <ol>
     *   <li><b>Nodo hoja</b> (sin hijos): se elimina directamente poniendo el enlace
     *       del padre a {@code null}.</li>
     *   <li><b>Un solo hijo</b> (izquierdo o derecho): el padre del nodo eliminado
     *       adopta directamente al único hijo.</li>
     *   <li><b>Dos hijos</b>: se busca el <b>sucesor en orden</b> (el mínimo del
     *       subárbol derecho), se copia su valor al nodo a eliminar y luego se
     *       elimina ese sucesor (que siempre cae en el caso 1 o 2).</li>
     * </ol>
     * </p>
     *
     * @param elemento Valor del nodo que se desea eliminar. Si el elemento no existe
     *                 en el árbol, la operación no produce ningún cambio visible.
     */
    void remove(T elemento);

    /**
     * Vacía completamente el árbol, eliminando todos sus nodos.
     *
     * <p><b>Implementación:</b> Basta con poner la referencia a la raíz a {@code null};
     * el recolector de basura de Java se encarga de liberar la memoria de todos los
     * nodos que ya no son alcanzables.</p>
     *
     * <p>Tras invocar este método, {@link #getAltura()} devolverá {@code -1} y
     * cualquier recorrido ({@link #getListaOrdenCentral()}, etc.) devolverá
     * una lista vacía.</p>
     */
    void clear();
}
