package BST_Recursivo;

/**
 * Subclase específica para trabajar con Floats.
 * Basada en la estructura integrada (todo en uno).
 */
public class ArbolBinarioDeBusquedaFloats extends ArbolBinarioBusquedaRecursivo<Float> {

    /**
     * Acumula el valor de todos los nodos de tipo punto flotante del árbol.
     * Realiza un cast final a entero para cumplir con el contrato definido en la clase padre.
     */
    @Override
    public int getSuma() {
        float suma = 0;
        // Obtenemos la lista propia (clase interna Lista)
        Lista<Float> datos = this.getListaOrdenCentral();

        for (int i = 0; i < datos.size(); i++) {
            Float valor = datos.get(i);
            if (valor != null) {
                suma += valor;
            }
        }
        // Retornamos como int para cumplir con la firma de la clase abstracta
        return (int) suma;
    }

    /**
     * Proporciona una representación independiente de la jerarquía izquierda del árbol.
     * Útil para análisis de rangos superiores dentro de la estructura de búsqueda de floats.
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
     * Proporciona una representación independiente de la jerarquía derecha del árbol.
     * Útil para análisis de rangos superiores dentro de la estructura de búsqueda de floats.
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
     * Validación: No permite nulos y, por lógica de negocio similar a la de enteros,
     * solo acepta valores positivos.
     */
    @Override
    public void add(Float elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Error: No se permite insertar valores nulos.");
        }
        if (elemento < 0) {
            throw new IllegalArgumentException("Error: El árbol de floats solo acepta valores positivos.");
        }
        super.add(elemento);
    }
}