package BST_Recursivo;

/**
 * Interfaz para el TAD Arbol Binario de Busqueda (BST).
 * @param <T> El tipo de datos debe ser comparable para mantener el orden.
 */
public interface InterfazArbolBinarioDeBusqueda<T extends Comparable<T>> {
    /**
     * Inserta un nuevo elemento en el árbol de forma recursiva.
     * Mantiene la propiedad del BST: menores a la izquierda y mayores a la derecha.
     */
    void add(T elemento);

    /**
     * Calcula el grado máximo del árbol basándose en sus nodos.
     * Determina el número máximo de hijos que posee cualquier nodo presente en la estructura.
     */
    int getGrado();

    /**
     * Determina la altura total del árbol desde la raíz hasta la hoja más profunda.
     * Representa la longitud del camino crítico o nivel máximo alcanzado por la estructura.
     */
    int getAltura();

    /**
     * Verifica si el árbol cumple la condición de homogeneidad.
     * Devuelve true si cada nodo interno tiene exactamente dos hijos o es un nodo hoja.
     */
    boolean isArbolHomogeneo();

    /**
     * Evalúa si el árbol es una estructura perfecta o completa.
     * Comprueba si todos los niveles del árbol contienen el máximo número posible de nodos.
     */
    boolean isArbolCompleto();

    /**
     * Valida si el árbol es casi completo según la definición de montículo.
     * Verifica que todos los niveles estén llenos excepto el último, el cual debe llenarse de izquierda a derecha.
     */
    boolean isArbolCasiCompleto();

    /**
     * Genera una lista con los elementos siguiendo el recorrido Pre-Orden (Raíz-Izq-Der).
     * Útil para crear una copia exacta de la estructura jerárquica del árbol original.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaPreOrden();

    /**
     * Genera una lista con los elementos siguiendo el recorrido Post-Orden (Izq-Der-Raíz).
     * Comúnmente utilizado para operaciones de liberación de memoria o borrado de estructuras.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaPostOrden();

    /**
     * Genera una lista con los elementos siguiendo el recorrido Orden Central o In-Orden.
     * Debido a las propiedades del BST, este método devuelve los elementos en orden ascendente.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaOrdenCentral();

    /**
     * Recupera todos los elementos situados en una profundidad específica.
     * Permite inspeccionar la amplitud del árbol nivel por nivel, empezando por el nivel 0 para la raíz.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getListaDatosNivel(int nivel);

    /**
     * Traza la ruta lógica desde el nodo raíz hasta un valor de destino específico.
     * Devuelve una lista secuencial de los nodos visitados durante la búsqueda del elemento.
     */
    ArbolBinarioBusquedaRecursivo.Lista<T> getCamino(T destino);

    /**
     * Obtiene una referencia funcional al subárbol derivado del hijo izquierdo de la raíz.
     * Permite realizar operaciones aisladas sobre la partición menor del árbol binario.
     */
    InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda();

    /**
     * Obtiene una referencia funcional al subárbol derivado del hijo derecho de la raíz.
     * Permite realizar operaciones aisladas sobre la partición mayor del árbol binario.
     */
    InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha();

    /**
     * Elimina un elemento específico del árbol reestructurando los nodos si es necesario.
     * Gestiona los casos de eliminación de hojas, nodos con un hijo o nodos con dos hijos (sucesor).
     */
    void remove(T elemento);

    /**
     * Realiza un borrado lógico y físico de todos los nodos del árbol.
     * Reinicia la raíz a null, dejando la estructura lista para nuevas inserciones.
     */
    void clear();
}
