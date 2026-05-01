package BST_Recursivo;


public abstract class ArbolBinarioBusquedaRecursivo<T extends Comparable<T>> implements InterfazArbolBinarioDeBusqueda<T> {
//Comentario 1: En este fichero está la clase nodo y la clase lista necesarias para recorrer el árbol en su interior.
//Comentario 2: La clase árbol que he creado es abstracta. Tiene sentido, si queremos implementar dicha
// estructura para un árbol que opere con una serie de nodos concretos (En este código, dos subclases con datos int y float)

    /** --- CLASE INTERNA PRIVADA NODO ---*/
    private class Nodo {
        T dato;
        Nodo izquierdo, derecho;
        /**
         * Constructor para la creación de un nuevo nodo con un dato específico.
         * Inicializa las referencias a los hijos izquierdo y derecho como nulas por defecto.
         */
        Nodo(T dato) {
            this.dato = dato;
        }
        /**
         * Recupera el valor almacenado en el nodo actual.
         * Devuelve el objeto de tipo genérico T que contiene la información del nodo.
         */
        T getDato() {
            return dato;
        }
        /**
         * Actualiza el valor almacenado en el nodo.
         * Permite la modificación del contenido manteniendo la integridad de la estructura de datos.
         */
        void setDato(T dato) {
            this.dato = dato;
        }

        /**
         * Obtiene la referencia al nodo hijo izquierdo.
         * Permite acceder a la rama de valores menores que el nodo actual en el BST.
         */
        Nodo getIzquierdo() {
            return izquierdo;
        }
        /**
         * Establece la referencia para el nodo hijo izquierdo.
         * Se declara protected para permitir la manipulación controlada dentro de la jerarquía del árbol.
         */
        protected void setIzquierdo(Nodo izquierdo) {
            this.izquierdo = izquierdo;
        }

        /**
         * Obtiene la referencia al nodo hijo derecho.
         * Permite acceder a la rama de valores mayores que el nodo actual en el BST.
         */
        Nodo getDerecho() {
            return derecho;
        }
        /**
         * Establece la referencia para el nodo hijo derecho.
         * Se utiliza durante las inserciones y reestructuraciones tras eliminaciones.
         */
        protected void setDerecho(Nodo derecho) {
            this.derecho = derecho;
        }

        /**
         * Comprueba si el nodo es un nodo terminal o "hoja".
         * Devuelve true si el nodo carece de descendencia tanto a la izquierda como a la derecha.
         */
        boolean esHoja() {
            return izquierdo == null && derecho == null;
        }

        /**
         * Calcula el grado individual del nodo actual.
         * Devuelve la cantidad de hijos directos (0, 1 o 2) que posee el nodo en la jerarquía.
         */
        public int getGradoNodo() {
            int grado = 0;
            if (this.izquierdo != null) grado++;
            if (this.derecho != null) grado++;
            return grado;
        }
    }

    /** --- CLASE INTERNA DE LISTA PARA SUSTITUIR ARRAYLIST Y LIST DE JAVA---*/
    public static class Lista<E> {

        private class NodoLista {
            E contenido;
            NodoLista siguiente;

            NodoLista(E contenido) {
                this.contenido = contenido;
            }
        }
        private NodoLista cabeza;
        private int tamano = 0;

        /**
         * Añade un nuevo elemento al final de la lista vinculada.
         * Implementa la inserción al final mediante el recorrido secuencial hasta el último nodo.
         */
        public void add(E elemento) {
            NodoLista nuevo = new NodoLista(elemento);
            if (cabeza == null) cabeza = nuevo;
            else {
                NodoLista temp = cabeza;
                while (temp.siguiente != null) temp = temp.siguiente;
                temp.siguiente = nuevo;
            }
            tamano++;
        }

        /**
         * Elimina el elemento situado en una posición específica de la lista.
         * Gestiona la reconexión de punteros para mantener la continuidad de la estructura.
         */
        public void remove(int index) {
            if (index < 0 || index >= tamano) return;
            if (index == 0) {
                cabeza = cabeza.siguiente;
            } else {
                NodoLista temp = cabeza;
                for (int i = 0; i < index - 1; i++) temp = temp.siguiente;
                temp.siguiente = temp.siguiente.siguiente;
            }
            tamano--;
        }
        /**
         * Devuelve la cantidad total de elementos almacenados en la lista.
         * Proporciona la cardinalidad de la colección en tiempo constante O(1).
         */
        public int size() {
            return tamano;
        }
        /**
         * Genera una representación textual de los elementos de la lista.
         * Concatena el contenido de los nodos secuencialmente separados por comas.
         */
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            NodoLista temp = cabeza;
            while (temp != null) {
                sb.append(temp.contenido).append(temp.siguiente != null ? ", " : "");
                temp = temp.siguiente;
            }
            return sb.append("]").toString();
        }

        /**
         * Recupera el elemento de una posición dada sin eliminarlo.
         * Realiza un recorrido lineal desde la cabeza hasta el índice solicitado.
         */
        public E get(int index) {
            NodoLista temp = cabeza;
            for (int i = 0; i < index; i++) temp = temp.siguiente;
            return temp.contenido;
        }
        /**
         * Informa si la lista carece de elementos.
         * Verifica si el tamaño actual es igual a cero para confirmar la vacuidad.
         */
        public boolean isEmpty() {
            return tamano == 0;
        }
    }

    /** --- ATRIBUTOS Y MÉTODOS DEL ÁRBOL ---*/
    protected Nodo raiz;
    /**
     * Inserta un elemento en el árbol iniciando el proceso recursivo desde la raíz.
     * Actualiza la referencia de la raíz en caso de que el árbol esté inicialmente vacío.
     */
    @Override
    public void add(T elemento) {
        this.raiz = addRecursivo(this.raiz, elemento);
    }
    /**
     * Localiza la posición de inserción correcta siguiendo las propiedades del BST.
     * Crea un nuevo nodo en el primer punto nulo encontrado que respete el ordenamiento.
     */
    private Nodo addRecursivo(Nodo actual, T elemento) {
        if (actual == null) return new Nodo(elemento);
        int comp = elemento.compareTo(actual.dato);
        if (comp < 0) actual.izquierdo = addRecursivo(actual.izquierdo, elemento);
        else if (comp > 0) actual.derecho = addRecursivo(actual.derecho, elemento);
        return actual;
    }

    /** --- Consultas de Estructura ---*/

    /**
     * Determina el grado del árbol evaluando todos sus nodos.
     * Devuelve el máximo grado encontrado entre la raíz y el resto de descendientes.
     */
    @Override
    public int getGrado() {
        return getGradoRecursivo(this.raiz);
    }
    /**
     * Función auxiliar que compara el grado del nodo actual con el de sus hijos.
     * Propaga el valor máximo hacia arriba mediante la pila de llamadas recursivas.
     */
    private int getGradoRecursivo(Nodo nodo) {
        if (nodo == null) return 0;
        int gradoActual = nodo.getGradoNodo();
        int gradoIzq = getGradoRecursivo(nodo.getIzquierdo());
        int gradoDer = getGradoRecursivo(nodo.getDerecho());
        return Math.max(gradoActual, Math.max(gradoIzq, gradoDer));
    }
    /**
     * Calcula la altura del árbol desde la raíz.
     * Delega la medición en el método recursivo de cálculo de profundidad máxima.
     */
    @Override
    public int getAltura() {
        return getAlturaRecursivo(this.raiz);
    }
    /**
     * Calcula la altura máxima del árbol de forma recursiva comparando ramas.
     * Determina la profundidad sumando 1 al máximo valor obtenido entre el subárbol izquierdo y derecho.
     */
    private int getAlturaRecursivo(Nodo nodo) {
        if (nodo == null) return -1;
        return 1 + Math.max(getAlturaRecursivo(nodo.getIzquierdo()), getAlturaRecursivo(nodo.getDerecho()));
    }
    /**
     * Evalúa si cada nodo no hoja del árbol posee exactamente dos hijos.
     * Utiliza la propiedad de homogeneidad para clasificar la estructura del árbol.
     */
    @Override
    public boolean isArbolHomogeneo() {
        return isHomogeneoRecursivo(this.raiz);
    }
    /**
     * Verifica recursivamente si un nodo y toda su descendencia cumplen la homogeneidad.
     * Un nodo es homogéneo si tiene 0 o 2 hijos, siempre que sus hijos también lo sean.
     */
    private boolean isHomogeneoRecursivo(Nodo nodo) {
        if (nodo == null) return true;
        if (nodo.esHoja()) return true;
        if (nodo.getGradoNodo() == 1) return false;
        return isHomogeneoRecursivo(nodo.getIzquierdo()) && isHomogeneoRecursivo(nodo.getDerecho());
    }

    /** --- Consultas de Datos ---*/

    /**
     * Recupera los elementos pertenecientes a un nivel específico de profundidad.
     * Permite la inspección horizontal de la estructura del árbol binario.
     */
    @Override
    public Lista<T> getListaDatosNivel(int nivel) { // Corregido: recibe int
        Lista<T> lista = new Lista<>();
        getListaNivelRecursivo(this.raiz, nivel, 0, lista);
        return lista;
    }
    /**
     * Navega hasta la profundidad objetivo para recolectar datos de los nodos.
     * Incrementa el contador de nivel actual hasta coincidir con el nivel solicitado.
     */
    private void getListaNivelRecursivo(Nodo nodo, int nivelObjetivo, int nivelActual, Lista<T> lista) {
        if (nodo == null) return;
        if (nivelActual == nivelObjetivo) {
            lista.add(nodo.getDato());
            return;
        }
        getListaNivelRecursivo(nodo.getIzquierdo(), nivelObjetivo, nivelActual + 1, lista);
        getListaNivelRecursivo(nodo.getDerecho(), nivelObjetivo, nivelActual + 1, lista);
    }
    /**
     * Obtiene la secuencia de nodos visitados desde la raíz hasta un destino.
     * Retorna una lista vacía si el elemento destino no se encuentra en el árbol.
     */
    @Override
    public Lista<T> getCamino(T destino) {
        Lista<T> camino = new Lista<>();
        getCaminoRecursivo(this.raiz, destino, camino);
        return camino;
    }
    /**
     * Busca el destino añadiendo nodos a la lista mientras desciende por el árbol.
     * Utiliza el retorno booleano para deshacer el camino en ramas que no contienen el objetivo.
     */
    private boolean getCaminoRecursivo(Nodo nodo, T destino, Lista<T> camino) {
        if (nodo == null) return false;
        camino.add(nodo.getDato());
        if (nodo.getDato().equals(destino)) return true;

        boolean encontrado = false;
        if (destino.compareTo(nodo.getDato()) < 0) {
            encontrado = getCaminoRecursivo(nodo.getIzquierdo(), destino, camino);
        } else {
            encontrado = getCaminoRecursivo(nodo.getDerecho(), destino, camino);
        }

        if (!encontrado) camino.remove(camino.size() - 1);
        return encontrado;
    }

    /** --- Recorridos ---*/

    /**
     * Inicia un recorrido In-Orden (orden central) de la estructura.
     * Debido a la naturaleza del BST, la lista resultante estará ordenada ascendentemente.
     */
    @Override
    public Lista<T> getListaOrdenCentral() {
        Lista<T> lista = new Lista<>();
        inOrden(this.raiz, lista);
        return lista;
    }
    /**
     * Implementa la secuencia recursiva: Subárbol Izquierdo -> Raíz -> Subárbol Derecho.
     * Los elementos se añaden a la lista conforme son procesados en el orden central.
     */
    private void inOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            inOrden(nodo.getIzquierdo(), lista);
            lista.add(nodo.getDato());
            inOrden(nodo.getDerecho(), lista);
        }
    }
    /**
     * Genera un recorrido Pre-Orden (Raíz -> Izquierda -> Derecha).
     * Útil para exportar la estructura del árbol manteniendo la jerarquía de inserción.
     */
    @Override
    public Lista<T> getListaPreOrden() {
        Lista<T> lista = new Lista<>();
        preOrden(this.raiz, lista);
        return lista;
    }
    /**
     * Procesa los nodos en orden descendente jerárquico.
     * La raíz actual se procesa antes de explorar recursivamente sus subárboles.
     */
    private void preOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            lista.add(nodo.getDato());
            preOrden(nodo.getIzquierdo(), lista);
            preOrden(nodo.getDerecho(), lista);
        }
    }
    /**
     * Genera un recorrido Post-Orden (Izquierda -> Derecha -> Raíz).
     * Procesa todos los descendientes de un nodo antes de procesar el nodo mismo.
     */
    @Override
    public Lista<T> getListaPostOrden() {
        Lista<T> lista = new Lista<>();
        postOrden(this.raiz, lista);
        return lista;
    }
    /**
     * Recorre el árbol desde las hojas hacia la raíz.
     * Los subárboles se procesan completamente antes de añadir la raíz de dicha rama a la lista.
     */
    private void postOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            postOrden(nodo.getIzquierdo(), lista);
            postOrden(nodo.getDerecho(), lista);
            lista.add(nodo.getDato());
        }
    }

    // --- Métodos de Subárboles ---
    /**
     * Método abstracto que obliga a las subclases a definir una operación de agregación de datos.
     * Permite implementar sumatorias personalizadas dependiendo de si el tipo es Integer, Float, etc.
     */
    public abstract int getSuma();
    /**
     * Crea un subárbol basado en la descendencia izquierda de la raíz actual.
     * El subárbol devuelto es una instancia independiente que implementa la interfaz del BST.
     */
    @Override
    public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() {
        ArbolBinarioBusquedaRecursivo<T> sub = new ArbolBinarioBusquedaRecursivo<T>() {
            @Override public int getSuma() { return 0; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() { return null; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha() { return null; }
        };
        if (this.raiz != null) sub.raiz = this.raiz.getIzquierdo();
        return sub;
    }
    /**
     * Crea un subárbol basado en la descendencia derecha de la raíz actual.
     * Proporciona una vista estructural de los valores mayores presentes en la jerarquía.
     */
    @Override
    public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha() {
        ArbolBinarioBusquedaRecursivo<T> sub = new ArbolBinarioBusquedaRecursivo<T>() {
            @Override public int getSuma() { return 0; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() { return null; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha() { return null; }
        };
        if (this.raiz != null) sub.raiz = this.raiz.getDerecho();
        return sub;
    }
    /**
     * Verifica si todos los niveles del árbol están completamente ocupados.
     * La condición se cumple si el número total de nodos es igual a (2 ^ altura) - 1.
     */
    @Override
    public boolean isArbolCompleto() {
        int numNodos = contarNodos(raiz);
        int altura = getAltura();
        return numNodos == (Math.pow(2, altura + 1) - 1);
    }
    /**
     * Valida si el árbol cumple la estructura de un árbol binario casi completo.
     * Los nodos deben estar lo más a la izquierda posible en el último nivel ocupado.
     */
    @Override
    public boolean isArbolCasiCompleto() {
        int numNodos = contarNodos(raiz);
        return esCasiCompletoRecursivo(raiz, 0, numNodos);
    }
    /**
     * Cuenta el número total de nodos presentes en la estructura.
     * Realiza un recorrido recursivo acumulando la unidad por cada nodo no nulo encontrado.
     */
    private int contarNodos(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodos(nodo.getIzquierdo()) + contarNodos(nodo.getDerecho());
    }
    /**
     * Verifica la posición de cada nodo mediante el cálculo de su índice teórico.
     * Un nodo viola la condición casi completa si su índice excede el número total de nodos.
     */
    private boolean esCasiCompletoRecursivo(Nodo nodo, int indice, int totalNodos) {
        if (nodo == null) return true;
        if (indice >= totalNodos) return false;
        return esCasiCompletoRecursivo(nodo.getIzquierdo(), 2 * indice + 1, totalNodos) &&
                esCasiCompletoRecursivo(nodo.getDerecho(), 2 * indice + 2, totalNodos);
    }

    /** --- Borrado ---*/

    /**
     * Elimina un elemento del árbol manteniendo la propiedad de ordenación.
     * Lanza el proceso de reestructuración recursiva desde la raíz del árbol.
     */
    @Override
    public void remove(T elemento) {
        this.raiz = removeRecursivo(this.raiz, elemento);
    }
    /**
     * Implementación del borrado mediante la búsqueda del mínimo en el subárbol derecho.
     * Garantiza la integridad del BST al sustituir un nodo eliminado con dos hijos por su sucesor in-orden.
     */
    private Nodo removeRecursivo(Nodo actual, T elemento) {
        if (actual == null) return null;
        int comparacion = elemento.compareTo(actual.getDato());
        if (comparacion < 0) {
            actual.setIzquierdo(removeRecursivo(actual.getIzquierdo(), elemento));
        } else if (comparacion > 0) {
            actual.setDerecho(removeRecursivo(actual.getDerecho(), elemento));
        } else {
            if (actual.getIzquierdo() == null) return actual.getDerecho();
            if (actual.getDerecho() == null) return actual.getIzquierdo();
            actual.setDato(encontrarMinimo(actual.getDerecho()));
            actual.setDerecho(removeRecursivo(actual.getDerecho(), actual.getDato()));
        }
        return actual;
    }
    /**
     * Localiza el valor más pequeño dentro de un subárbol dado.
     * Desciende por la rama izquierda del nodo hasta alcanzar el extremo inferior.
     */
    private T encontrarMinimo(Nodo nodo) {
        T min = nodo.getDato();
        while (nodo.getIzquierdo() != null) {
            min = nodo.getIzquierdo().getDato();
            nodo = nodo.getIzquierdo();
        }
        return min;
    }
    /**
     * Reinicializa el árbol eliminando la referencia a la raíz.
     * El recolector de basura de Java se encarga de liberar la memoria de los nodos desconectados.
     */
    @Override
    public void clear() {
        this.raiz = null;
    }
}