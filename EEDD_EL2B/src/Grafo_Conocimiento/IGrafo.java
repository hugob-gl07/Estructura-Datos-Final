package Grafo_Conocimiento;

/**
 * Interfaz que define el contrato de operaciones fundamentales para un Grafo de Conocimiento.
 * Proporciona los métodos necesarios para la gestión de la topología (vértices y arcos),
 * la ejecución de algoritmos de optimización y el análisis de la estructura.
 * * @param <T> Tipo de dato genérico que almacenarán los vértices del grafo.
 */
public interface IGrafo<T> {
    /**
     * Registra un nuevo nodo o entidad en la estructura maestra del grafo.
     * @param v Instancia de Vertice que se desea integrar en la lista de vértices.
     */
    void addVertice(Vertice<T> v);
    /**
     * Establece una relación dirigida (arco) entre dos entidades.
     * Representa una tripleta RDF donde: origen (sujeto), predicado (verbo) y destino (objeto).
     * * @param origen Vértice del que parte la relación.
     * @param destino Vértice al que se dirige la relación.
     * @param predicado Descripción textual del tipo de conexión (ej: "es_hijo_de").
     * @param coste Valor numérico que representa el peso, distancia o importancia de la unión.
     */
    void conectar(Vertice<T> origen, Vertice<T> destino, String predicado, double coste);
    /**
     * Localiza un vértice específico dentro del grafo basándose en su contenido.
     * @param info El dato de tipo T que se busca encontrar.
     * @return El Vertice que contiene dicha información, o null si no existe en el sistema.
     */
    Vertice<T> buscarVertice(T info);

    /** --- ALGORITMOS DE GRAFOS --- */

    /**
     * Ejecuta el algoritmo de Dijkstra para hallar los caminos mínimos desde un nodo fuente.
     * Calcula la distancia más corta y reconstruye la trayectoria hacia todos los demás nodos alcanzables.
     * @param origen Vértice inicial desde el cual se calculan las rutas.
     */
    void ejecutarDijkstra(Vertice<T> origen);
    /**
     * Aplica el algoritmo de Kruskal para encontrar el Árbol de Expansión Mínima (MST).
     * Selecciona el conjunto de arcos que conecta todos los vértices con el menor coste total posible sin formar ciclos.
     * @return Una Lista que contiene los arcos óptimos que componen el MST.
     */
    Lista<Arco<T>> ejecutarKruskal();

    /** --- MÉTODOS DE INTEGRIDAD Y ANÁLISIS --- */

    /**
     * Evalúa si el grafo es conexo (o débilmente conexo en grafos dirigidos).
     * Determina si existe un camino entre cualquier par de nodos de la estructura.
     * @return true si todos los nodos están integrados en una única red, false si hay "islas".
     */
    boolean esConexo();
    /**
     * Restablece los atributos de control de todos los vértices (visitado, distancia, anterior).
     * Esencial para limpiar el estado del grafo antes de ejecutar un nuevo algoritmo de búsqueda o recorrido.
     */
    void resetEstados();
    /**
     * Realiza un volcado completo de la información almacenada en el grafo por consola.
     * Muestra de forma legible todas las tripletas (Sujeto -> Predicado -> Objeto) registradas.
     */
    void imprimirBaseConocimiento();
    /**
     * Calcula el grado de entrada de un vértice específico.
     * @param v El vértice a analizar.
     * @return Número de arcos que tienen a este vértice como destino.
     */
    int getGradoEntrada(Vertice<T> v);
    /**
     * Calcula el grado de salida de un vértice específico.
     * @param v El vértice a analizar.
     * @return Número de arcos que nacen en este vértice hacia otros nodos.
     */
    int getGradoSalida(Vertice<T> v);
}
