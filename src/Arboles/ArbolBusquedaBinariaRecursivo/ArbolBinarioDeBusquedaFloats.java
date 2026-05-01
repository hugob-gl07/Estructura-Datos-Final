package Arboles.ArbolBusquedaBinariaRecursivo;

/**
 * Árbol Binario de Búsqueda especializado en almacenar valores de tipo {@link Float}
 * (números en coma flotante de precisión simple).
 *
 * <p><b>Jerarquía:</b><br>
 * {@code InterfazArbolBinarioDeBusqueda<Float>}
 *   ← {@code ArbolBinarioBusquedaRecursivo<Float>}  (clase abstracta con la lógica recursiva)
 *     ← {@code ArbolBinarioDeBusquedaFloats}  (esta clase)</p>
 *
 * <p><b>Responsabilidades de esta clase:</b>
 * <ul>
 *   <li>Implementar el método abstracto {@code getSuma()}, acumulando los valores
 *       flotantes y devolviendo el resultado truncado a {@code int} (para cumplir el
 *       contrato de la clase padre).</li>
 *   <li>Sobreescribir {@code add(Float)} para añadir <b>validaciones de negocio</b>:
 *       no se admiten {@code null} ni valores negativos.</li>
 *   <li>Sobreescribir {@code getSubArbolIzquierda()} y {@code getSubArbolDerecha()}
 *       para devolver instancias concretas del tipo {@code ArbolBinarioDeBusquedaFloats}.</li>
 * </ul>
 * </p>
 *
 * <p><b>Comparación de floats y propiedad BST:</b><br>
 * {@link Float} implementa {@link Comparable}, por lo que {@code compareTo()} se usa
 * para decidir si un nuevo valor va a la izquierda (menor) o a la derecha (mayor/igual)
 * de la raíz. La comparación es exacta a nivel de bits IEEE 754; hay que tener en cuenta
 * que {@code Float.NaN} da resultados no intuitivos, pero dado que la validación en
 * {@code add()} rechaza negativos, se minimiza el riesgo de valores problemáticos.</p>
 */
public class ArbolBinarioDeBusquedaFloats extends ArbolBinarioBusquedaRecursivo<Float> {

    /**
     * Calcula la suma de todos los valores flotantes almacenados en el árbol,
     * truncándola a un entero al devolver el resultado.
     *
     * <p><b>¿Por qué devuelve {@code int}?</b><br>
     * El contrato abstracto de {@code ArbolBinarioBusquedaRecursivo#getSuma()} exige
     * retornar un {@code int}. Esto es una decisión de diseño de la clase padre.
     * El cast {@code (int) suma} trunca la parte decimal (no redondea); por ejemplo,
     * una suma de {@code 9.9f} devuelve {@code 9}.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se declara {@code float suma = 0} para acumular con precisión de coma flotante
     *       durante el recorrido (si usásemos {@code int} estaríamos descartando decimales
     *       en cada paso, no solo al final).</li>
     *   <li>Se llama a {@code getListaOrdenCentral()} para obtener todos los nodos en orden
     *       ascendente dentro de nuestra clase interna {@code Lista}.</li>
     *   <li>Se recorre la lista con índice {@code i}; se verifica que cada elemento no sea
     *       {@code null} y se suma su valor.</li>
     *   <li>Se hace el cast {@code (int) suma} solo al momento de retornar, conservando
     *       la mayor precisión posible durante la acumulación.</li>
     * </ol>
     * </p>
     *
     * <p><b>Complejidad:</b> O(n) tiempo, O(n) espacio auxiliar (por la lista).</p>
     *
     * @return Suma total de los valores flotantes del árbol, truncada a entero.
     *         Devuelve {@code 0} si el árbol está vacío.
     */
    @Override
    public int getSuma() {
        float suma = 0;
        // Obtenemos todos los valores del árbol en orden ascendente usando la clase
        // interna Lista<Float>; cualquier recorrido valdría para sumar, elegimos In-Orden
        Lista<Float> datos = this.getListaOrdenCentral();

        for (int i = 0; i < datos.size(); i++) {
            Float valor = datos.get(i);
            // Comprobación defensiva extra: no debería haber nulos si add() valida,
            // pero la protegemos igualmente
            if (valor != null) {
                suma += valor;
            }
        }
        // Cast a int solo al devolver: se pierde la parte decimal (truncado, no redondeo)
        return (int) suma;
    }

    /**
     * Devuelve una <b>copia profunda e independiente</b> del subárbol izquierdo
     * como nueva instancia de {@code ArbolBinarioDeBusquedaFloats}.
     *
     * <p><b>¿Por qué sobrescribir?</b><br>
     * La clase padre devuelve un objeto anónimo cuya raíz apunta a los nodos
     * <em>originales</em> del árbol. Esta implementación crea un árbol nuevo
     * reinsertando todos los valores, garantizando independencia total.</p>
     *
     * <p><b>Contenido del subárbol izquierdo:</b> Por la propiedad BST, contiene
     * todos los floats <b>menores</b> que la raíz del árbol original.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se crea un {@code ArbolBinarioDeBusquedaFloats} nuevo y vacío.</li>
     *   <li>Se solicita al padre los datos del subárbol izquierdo mediante
     *       {@code super.getSubArbolIzquierda().getListaOrdenCentral()}.</li>
     *   <li>Se llama a {@code subArbol.add()} por cada valor, lo que aplica la
     *       validación de negocio (no nulo, no negativo) antes de insertar.</li>
     *   <li>Se devuelve el nuevo árbol.</li>
     * </ol>
     * </p>
     *
     * @return Nuevo {@code ArbolBinarioDeBusquedaFloats} con los elementos del
     *         subárbol izquierdo. Árbol vacío si la raíz no tiene hijo izquierdo.
     */
    @Override
    public ArbolBinarioDeBusquedaFloats getSubArbolIzquierda() {
        ArbolBinarioDeBusquedaFloats subArbol = new ArbolBinarioDeBusquedaFloats();
        Lista<Float> datos = super.getSubArbolIzquierda().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Devuelve una <b>copia profunda e independiente</b> del subárbol derecho
     * como nueva instancia de {@code ArbolBinarioDeBusquedaFloats}.
     *
     * <p><b>¿Por qué sobrescribir?</b><br>
     * Misma razón que en {@link #getSubArbolIzquierda()}: independencia de nodos
     * y devolución del tipo concreto sin necesidad de cast externo.</p>
     *
     * <p><b>Contenido del subárbol derecho:</b> Por la propiedad BST, contiene
     * todos los floats <b>mayores o iguales</b> que la raíz del árbol original.</p>
     *
     * <p><b>Paso a paso:</b>
     * <ol>
     *   <li>Se crea un {@code ArbolBinarioDeBusquedaFloats} nuevo y vacío.</li>
     *   <li>Se solicita al padre los datos del subárbol derecho mediante
     *       {@code super.getSubArbolDerecha().getListaOrdenCentral()}.</li>
     *   <li>Se insertan todos los valores en el nuevo árbol aplicando las validaciones.</li>
     *   <li>Se devuelve el nuevo árbol.</li>
     * </ol>
     * </p>
     *
     * @return Nuevo {@code ArbolBinarioDeBusquedaFloats} con los elementos del
     *         subárbol derecho. Árbol vacío si la raíz no tiene hijo derecho.
     */
    @Override
    public ArbolBinarioDeBusquedaFloats getSubArbolDerecha() {
        ArbolBinarioDeBusquedaFloats subArbol = new ArbolBinarioDeBusquedaFloats();
        Lista<Float> datos = super.getSubArbolDerecha().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Inserta un valor flotante en el árbol tras validar que cumple las reglas de negocio.
     *
     * <p><b>Validaciones aplicadas (en orden):</b>
     * <ol>
     *   <li><b>Nulo:</b> Si {@code elemento == null}, lanza {@link IllegalArgumentException}.
     *       El árbol llama a {@code compareTo()} internamente en cada nodo visitado;
     *       un {@code null} provocaría un {@link NullPointerException} sin este control.</li>
     *   <li><b>Negativo:</b> Si {@code elemento < 0f}, lanza {@link IllegalArgumentException}.
     *       Regla de negocio: este árbol solo gestiona floats positivos, al igual que
     *       {@code ArbolBinarioDeBusquedaEnteros} con enteros.</li>
     * </ol>
     * </p>
     *
     * <p><b>Delegación al padre:</b> Superadas las validaciones, se invoca
     * {@code super.add(elemento)}, que ejecuta la inserción recursiva BST
     * implementada en {@code ArbolBinarioBusquedaRecursivo}.</p>
     *
     * <p><b>Nota sobre la comparación de floats:</b> La condición {@code elemento < 0}
     * usa la comparación primitiva de Java sobre el valor unboxed del {@code Float}.
     * {@code Float.NaN < 0} evalúa a {@code false} en Java, por lo que un NaN
     * pasaría esta validación y podría entrar al árbol; si se quiere evitar,
     * habría que añadir {@code Float.isNaN(elemento)}.</p>
     *
     * @param elemento Valor flotante a insertar. Debe ser no {@code null} y >= {@code 0f}.
     * @throws IllegalArgumentException Si {@code elemento} es {@code null} o negativo.
     */
    @Override
    public void add(Float elemento) {
        // Validación 1: rechazo explícito de nulos para evitar NullPointerException
        // dentro de la lógica recursiva del padre
        if (elemento == null) {
            throw new IllegalArgumentException("Error: No se permite insertar valores nulos.");
        }
        // Validación 2: regla de negocio — solo floats >= 0
        if (elemento < 0) {
            throw new IllegalArgumentException("Error: El árbol de floats solo acepta valores positivos.");
        }
        // Delegamos la inserción BST al método de la clase padre
        super.add(elemento);
    }
}
