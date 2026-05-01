package Arboles.ArbolBusquedaBinariaRecursivo;

/**
 * Árbol Binario de Búsqueda especializado en almacenar valores de tipo {@link Integer}.
 *
 * <p><b>Jerarquía:</b><br>
 * {@code InterfazArbolBinarioDeBusqueda<Integer>}
 *   ← {@code ArbolBinarioBusquedaRecursivo<Integer>}  (clase abstracta con la lógica recursiva)
 *     ← {@code ArbolBinarioDeBusquedaEnteros}  (esta clase)</p>
 *
 * <p><b>Responsabilidades de esta clase:</b>
 * <ul>
 *   <li>Implementar el método abstracto {@code getSuma()}, calculando la suma de
 *       todos los enteros almacenados en el árbol.</li>
 *   <li>Sobreescribir {@code add(Integer)} para añadir <b>validaciones de negocio</b>:
 *       no se admiten {@code null} ni valores negativos.</li>
 *   <li>Sobreescribir {@code getSubArbolIzquierda()} y {@code getSubArbolDerecha()}
 *       para devolver instancias concretas del tipo {@code ArbolBinarioDeBusquedaEnteros}
 *       (en lugar del tipo genérico de la clase padre), facilitando el uso polimórfico
 *       sin necesidad de hacer cast externo.</li>
 * </ul>
 * </p>
 *
 * <p><b>Propiedad BST recordada:</b> Los valores menores que la raíz van al subárbol
 * izquierdo; los mayores o iguales van al subárbol derecho. Insertar en orden
 * ascendente degrada el árbol a lista enlazada O(n).</p>
 */
public class ArbolBinarioDeBusquedaEnteros extends ArbolBinarioBusquedaRecursivo<Integer> {

    /**
     * Calcula la suma aritmética de todos los enteros almacenados en el árbol.
     *
     * <p><b>Estrategia:</b> Se obtiene el recorrido In-Orden del árbol (que devuelve
     * los elementos en orden ascendente gracias a la propiedad BST) y se acumulan
     * todos sus valores. Se usa el recorrido In-Orden simplemente por conveniencia;
     * cualquier recorrido produciría el mismo resultado al tratar sumas.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se llama a {@code getListaOrdenCentral()} para obtener todos los nodos
     *       del árbol en orden ascendente dentro de nuestra clase interna {@code Lista}.</li>
     *   <li>Se recorre la lista con un índice {@code i} desde 0 hasta {@code size()-1}.</li>
     *   <li>Por cada elemento, se comprueba que no sea {@code null} (defensa extra)
     *       y se suma su valor a la variable acumuladora.</li>
     *   <li>Se devuelve el total acumulado.</li>
     * </ol>
     * </p>
     *
     * <p><b>Complejidad:</b> O(n) en tiempo (recorrido completo) y O(n) en espacio
     * auxiliar (se materializa la lista completa antes de recorrerla).</p>
     *
     * @return Suma de todos los enteros del árbol. Devuelve {@code 0} si el árbol
     *         está vacío (la lista estará vacía y el bucle no ejecuta ninguna iteración).
     */
    @Override
    public int getSuma() {
        int suma = 0;
        // Obtenemos la lista interna con todos los valores en orden ascendente
        Lista<Integer> datos = this.getListaOrdenCentral();

        // Recorremos la lista usando el índice (nuestra Lista no implementa Iterable,
        // así que usamos el método get(i) que accede al i-ésimo elemento)
        for (int i = 0; i < datos.size(); i++) {
            Integer valor = datos.get(i);
            // Comprobamos null como medida de seguridad adicional
            if (valor != null) {
                suma += valor;
            }
        }
        return suma;
    }

    /**
     * Devuelve una <b>copia profunda e independiente</b> del subárbol izquierdo
     * como una nueva instancia de {@code ArbolBinarioDeBusquedaEnteros}.
     *
     * <p><b>¿Por qué sobrescribir?</b><br>
     * La implementación de la clase padre ({@code ArbolBinarioBusquedaRecursivo})
     * devuelve un objeto anónimo del tipo genérico {@code InterfazArbolBinarioDeBusqueda<T>}
     * que <b>comparte los nodos</b> del árbol original. Esta implementación, en cambio,
     * crea un árbol completamente nuevo reinsertando todos los elementos, lo que garantiza
     * <b>independencia total</b>: modificar el subárbol devuelto no afecta al árbol original.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se crea un nuevo {@code ArbolBinarioDeBusquedaEnteros} vacío.</li>
     *   <li>Se pide al padre que exponga los datos del subárbol izquierdo mediante
     *       {@code super.getSubArbolIzquierda().getListaOrdenCentral()}.
     *       El orden In-Orden garantiza que los datos están ordenados, pero al
     *       reinsertarlos en el nuevo árbol se respeta la lógica BST de {@code add()}.</li>
     *   <li>Se insertan todos los valores uno a uno en el nuevo árbol.</li>
     *   <li>Se devuelve el nuevo árbol.</li>
     * </ol>
     * </p>
     *
     * <p><b>Nota sobre BST y la reinserción:</b> Insertar valores ordenados (In-Orden)
     * en un BST produce un árbol degenerado. Esto es una limitación de diseño conocida;
     * podría mitigarse usando el orden Pre-Orden en su lugar.</p>
     *
     * @return Nuevo {@code ArbolBinarioDeBusquedaEnteros} con todos los elementos del
     *         subárbol izquierdo. Si la raíz no tiene hijo izquierdo, devuelve un árbol vacío.
     */
    @Override
    public ArbolBinarioDeBusquedaEnteros getSubArbolIzquierda() {
        ArbolBinarioDeBusquedaEnteros subArbol = new ArbolBinarioDeBusquedaEnteros();
        // Pedimos al padre los datos del subárbol izquierdo (el padre devuelve un
        // árbol que apunta a los nodos reales; llamamos getListaOrdenCentral() sobre
        // ese árbol para materializar sus valores en una lista)
        Lista<Integer> datos = super.getSubArbolIzquierda().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Devuelve una <b>copia profunda e independiente</b> del subárbol derecho
     * como una nueva instancia de {@code ArbolBinarioDeBusquedaEnteros}.
     *
     * <p><b>¿Por qué sobrescribir?</b><br>
     * Misma razón que en {@link #getSubArbolIzquierda()}: se garantiza independencia
     * y se devuelve el tipo concreto {@code ArbolBinarioDeBusquedaEnteros} sin
     * necesidad de cast por parte del llamador.</p>
     *
     * <p><b>Contenido del subárbol derecho:</b> Por la propiedad BST, todos los
     * valores del subárbol derecho son <b>mayores o iguales</b> que la raíz del
     * árbol original.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se crea un nuevo {@code ArbolBinarioDeBusquedaEnteros} vacío.</li>
     *   <li>Se obtienen los datos del subárbol derecho vía
     *       {@code super.getSubArbolDerecha().getListaOrdenCentral()}.</li>
     *   <li>Se insertan todos los valores en el nuevo árbol.</li>
     *   <li>Se devuelve el nuevo árbol.</li>
     * </ol>
     * </p>
     *
     * @return Nuevo {@code ArbolBinarioDeBusquedaEnteros} con todos los elementos del
     *         subárbol derecho. Si la raíz no tiene hijo derecho, devuelve un árbol vacío.
     */
    @Override
    public ArbolBinarioDeBusquedaEnteros getSubArbolDerecha() {
        ArbolBinarioDeBusquedaEnteros subArbol = new ArbolBinarioDeBusquedaEnteros();
        Lista<Integer> datos = super.getSubArbolDerecha().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Inserta un entero en el árbol tras validar que cumple las reglas de negocio.
     *
     * <p><b>Validaciones aplicadas (en orden):</b>
     * <ol>
     *   <li><b>Nulo:</b> Si {@code elemento == null}, lanza
     *       {@link IllegalArgumentException}. El árbol BST requiere comparar valores
     *       con {@code compareTo()}, lo que provocaría un {@link NullPointerException}
     *       si se permitiesen nulos.</li>
     *   <li><b>Negativo:</b> Si {@code elemento < 0}, lanza
     *       {@link IllegalArgumentException}. Esta restricción es una <em>regla de negocio</em>
     *       específica de esta subclase (el árbol de enteros solo gestiona valores positivos).</li>
     * </ol>
     * </p>
     *
     * <p><b>Delegación al padre:</b> Una vez superadas las validaciones, se llama a
     * {@code super.add(elemento)}, que ejecuta la inserción recursiva BST definida en
     * {@code ArbolBinarioBusquedaRecursivo}. No duplicamos esa lógica aquí.</p>
     *
     * @param elemento Entero a insertar. Debe ser no nulo y mayor o igual a cero.
     * @throws IllegalArgumentException Si {@code elemento} es {@code null} o negativo,
     *         con un mensaje descriptivo indicando la causa del rechazo.
     */
    @Override
    public void add(Integer elemento) {
        // Validación 1: no se permiten valores nulos
        if (elemento == null) {
            throw new IllegalArgumentException("Error: No se permite insertar valores nulos.");
        }
        // Validación 2: restricción de negocio — solo valores positivos (>= 0)
        if (elemento < 0) {
            throw new IllegalArgumentException("Error: El árbol de enteros solo acepta valores positivos.");
        }
        // Delegamos la inserción BST real a la clase padre (ArbolBinarioBusquedaRecursivo)
        super.add(elemento);
    }
}
