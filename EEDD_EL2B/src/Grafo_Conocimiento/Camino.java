package Grafo_Conocimiento;

/**
 * Encapsula la información de una ruta encontrada entre dos vértices.
 * Almacena tanto la secuencia de nodos visitados como el coste acumulado total.
 * * @param <T> Tipo de dato de los vértices que componen el camino.
 */
public class Camino<T> {
    private Lista<Vertice<T>> camino;
    private double coste;

    /**
     * Constructor para inicializar un resultado de ruta.
     * @param camino Lista de vértices en orden de visita.
     * @param coste Suma de los pesos de los arcos atravesados.
     */
    public Camino(Lista<Vertice<T>> camino, double coste) {
        this.camino = camino;
        this.coste = coste;
    }

    /** @return La lista vinculada con los vértices de la ruta. */
    public Lista<Vertice<T>> getCamino() {
        return camino;
    }

    /** @return El valor total del camino (distancia total). */
    public double getCoste() {
        return coste;
    }

    /**
     * Genera un reporte detallado del camino en formato String.
     * Muestra el origen, el destino y la secuencia completa de datos.
     */
    @Override
    public String toString() {
        if (camino == null || camino.isEmpty()) {
            return "Camino vacío o inexistente.";
        }

        StringBuilder salida = new StringBuilder();

        // Obtenemos el primero y el último usando los índices de nuestra Lista
        T datoInicio = camino.get(0).data;
        T datoFin = camino.get(camino.size() - 1).data;

        salida.append("======= Volcado del camino desde [").append(datoInicio)
                .append("] hasta [").append(datoFin).append("]: ======\n");

        salida.append("Lista de datos en vértices: [");

        for (int i = 0; i < camino.size(); i++) {
            salida.append(camino.get(i).data);
            if (i < camino.size() - 1) {
                salida.append(" (->)");
            }
        }

        salida.append("] - Coste total: ").append(this.getCoste()).append(" ");

        return salida.toString();
    }
}
