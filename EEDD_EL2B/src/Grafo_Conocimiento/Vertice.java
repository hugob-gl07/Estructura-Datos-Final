// Vertice.java
package Grafo_Conocimiento;
/**
 * Representa un nodo dentro del Grafo de Conocimiento.
 * Contiene el dato principal y gestiona las listas de adyacencia (entrada y salida).
 * * @param <T> Tipo de información que almacena el vértice.
 */
class Vertice<T> {
    protected T data;
    protected Lista<Arco<T>> arcosSalida;
    protected Lista<Arco<T>> arcosEntrada;

    /** Atributos de control para algoritmos de búsqueda y rutas mínimas */
    protected double distancia;
    protected boolean visitado;
    protected Vertice<T> anterior; // Para reconstruir el camino

    /**
     * Constructor de vértice. Inicializa las listas de relaciones y estados por defecto.
     * @param data Valor o entidad que representa este nodo.
     */
    public Vertice(T data) {
        this.data = data;
        this.arcosSalida = new Lista<>();
        this.arcosEntrada = new Lista<>(); // Inicializamos la lista de entrada
        this.distancia = Double.MAX_VALUE;
        this.visitado = false;
        this.anterior = null;
    }
}