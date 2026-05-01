package Grafo_Conocimiento;
/**
 * Extensión especializada de Lista para gestionar colecciones de Arcos.
 * Permite realizar búsquedas semánticas basadas en el predicado de la relación.
 * * @param <T> Tipo de dato de los vértices asociados a los arcos.
 */
public class ListaArcos<T> extends Lista<Arco<T>> {

    /**
     * Busca una relación específica dentro de la lista utilizando su nombre/predicado.
     * @param predicado Texto que identifica la relación (ej: "nacido_en").
     * @return El primer Arco que coincida con el predicado, o null si no se encuentra.
     */
    public Arco<T> buscarPorPredicado(String predicado) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getPredicado().equals(predicado)) {
                return this.get(i);
            }
        }
        return null;
    }
}