// Arco.java
package Grafo_Conocimiento;
/**
 * Representa una relación dirigida entre dos entidades (vértices) en el grafo de conocimiento.
 * Implementa Comparable para permitir la ordenación basada en el peso o coste del arco.
 * * @param <T> Tipo de dato que contienen los vértices vinculados.
 */
class Arco<T> implements Comparable<Arco<T>> {
    protected Vertice<T> origen;
    protected Vertice<T> destino;
    protected double coste;
    protected String predicado;

    /**
     * Constructor para crear una nueva relación (tripleta RDF: Sujeto, Predicado, Objeto).
     * @param origen Vértice de salida (Sujeto).
     * @param destino Vértice de llegada (Objeto).
     * @param predicado Descripción de la relación.
     * @param coste Peso numérico de la conexión.
     */
    public Arco(Vertice<T> origen, Vertice<T> destino, String predicado, double coste) {
        this.origen = origen;
        this.destino = destino;
        this.predicado = predicado;
        this.coste = coste;
    }
    /**Getters y Setters:*/

    /** @return El vértice donde nace la relación. */
    public Vertice<T> getOrigen() { return origen; }
    /** @return El vértice hacia donde apunta la relación. */
    public Vertice<T> getDestino() { return destino; }
    /** @return El peso o valor asociado a esta conexión. */
    public double getCoste() { return coste; }
    /** @return La etiqueta textual de la relación (ej: "es_autor_de"). */
    public String getPredicado() { return predicado; }

    /** @param coste Nuevo peso para el arco. */
    public void setCoste(double coste) { this.coste = coste; }
    /** @param predicado Nueva etiqueta para la relación. */
    public void setPredicado(String predicado) { this.predicado = predicado; }

    /**
     * Compara este arco con otro basándose en su coste.
     * Fundamental para el correcto funcionamiento de algoritmos como Kruskal.
     */
    @Override
    public int compareTo(Arco<T> otro) {
        return Double.compare(this.coste, otro.coste);
    }
}

