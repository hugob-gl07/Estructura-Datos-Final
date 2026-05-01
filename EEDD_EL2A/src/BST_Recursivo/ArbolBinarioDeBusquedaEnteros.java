package BST_Recursivo;

/**
 * Subclase específica para trabajar con Integers.
 * Utiliza la clase interna Lista propia y gestiona excepciones de negocio.
 */
public class ArbolBinarioDeBusquedaEnteros extends ArbolBinarioBusquedaRecursivo<Integer> {

    /**
     * Calcula la suma de todos los elementos del árbol.
     * Adaptado para recorrer nuestra propia clase Lista.
     */
    @Override
    public int getSuma() {
        int suma = 0;
        // Obtenemos nuestra Lista propia
        Lista<Integer> datos = this.getListaOrdenCentral();

        // Recorremos la lista usando el método get(i) que programamos
        for (int i = 0; i < datos.size(); i++) {
            Integer valor = datos.get(i);
            if (valor != null) {
                suma += valor;
            }
        }
        return suma;
    }

    /**
     * Genera una nueva instancia de árbol que contiene la rama izquierda del actual.
     * Realiza una copia profunda de los elementos para mantener la independencia entre árboles.
     */
    @Override
    public ArbolBinarioDeBusquedaEnteros getSubArbolIzquierda() {
        ArbolBinarioDeBusquedaEnteros subArbol = new ArbolBinarioDeBusquedaEnteros();
        // Obtenemos los datos del subárbol izquierdo y los insertamos en el nuevo
        Lista<Integer> datos = super.getSubArbolIzquierda().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Genera una nueva instancia de árbol que contiene la rama derecha del actual.
     * Realiza una copia profunda de los elementos para mantener la independencia entre árboles.
     */
    @Override
    public ArbolBinarioDeBusquedaEnteros getSubArbolDerecha() {
        ArbolBinarioDeBusquedaEnteros subArbol = new ArbolBinarioDeBusquedaEnteros();
        // Obtenemos los datos del subárbol derecho y los insertamos en el nuevo
        Lista<Integer> datos = super.getSubArbolDerecha().getListaOrdenCentral();
        for (int i = 0; i < datos.size(); i++) {
            subArbol.add(datos.get(i));
        }
        return subArbol;
    }

    /**
     * Inserta un elemento validando que cumpla las restricciones de la aplicación.
     * Lanza excepciones si se intenta insertar un valor nulo o un número negativo.
     */
    @Override
    public void add(Integer elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Error: No se permite insertar valores nulos.");
        }
        if (elemento < 0) {
            throw new IllegalArgumentException("Error: El árbol de enteros solo acepta valores positivos.");
        }
        // Llama a la lógica de inserción de la clase padre
        super.add(elemento);
    }
}
