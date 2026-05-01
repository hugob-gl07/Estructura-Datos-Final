package Arboles.ArbolBusquedaBinariaRecursivo;

/**
 * Clase abstracta base que implementa un Árbol Binario de Búsqueda (BST) genérico de forma recursiva.
 * <p>
 * Propiedad fundamental del BST que se mantiene en todo momento:
 * todo nodo del subárbol izquierdo es estrictamente menor que la raíz,
 * y todo nodo del subárbol derecho es mayor o igual que la raíz.
 * Gracias a esta propiedad, la búsqueda, inserción y eliminación son O(log n) en el caso promedio.
 * <p>
 * La clase es abstracta porque no puede calcular la suma de sus elementos por sí sola:
 * esa operación depende del tipo concreto (Integer, Float, …) y se delega en las subclases
 * mediante el método abstracto {@link #getSuma()}.
 * <p>
 * Este fichero contiene además dos clases internas:
 * <ul>
 *   <li>{@code Nodo} — nodo privado que guarda el dato y las referencias a los hijos.</li>
 *   <li>{@code Lista} — lista enlazada simple propia, usada para devolver recorridos sin
 *       depender de {@code ArrayList} ni de {@code java.util.List}.</li>
 * </ul>
 *
 * @param <T> tipo de dato almacenado; debe implementar {@code Comparable<T>} para poder ordenar.
 */
public abstract class ArbolBinarioBusquedaRecursivo<T extends Comparable<T>> implements InterfazArbolBinarioDeBusqueda<T> {

    // ======================================================================
    // CLASE INTERNA PRIVADA — NODO
    // Representa un único nodo del árbol. Solo es visible dentro de esta
    // clase (privada), así que el exterior nunca manipula nodos directamente.
    // ======================================================================

    /**
     * Nodo interno del árbol binario de búsqueda.
     * Almacena un dato genérico T y referencias a los dos hijos posibles.
     * Al crearse, ambos hijos son {@code null}: el nodo nace como hoja.
     */
    private class Nodo {
        T dato;                  // Valor almacenado en este nodo
        Nodo izquierdo, derecho; // Hijos: izquierdo < dato, derecho >= dato

        /**
         * Crea un nodo hoja con el dato indicado.
         * Los hijos se inicializan a {@code null} automáticamente por Java.
         *
         * @param dato valor que almacenará el nodo
         */
        Nodo(T dato) {
            this.dato = dato;
        }

        /**
         * Devuelve el valor almacenado en el nodo.
         *
         * @return dato de tipo T guardado en este nodo
         */
        T getDato() {
            return dato;
        }

        /**
         * Reemplaza el valor del nodo por uno nuevo.
         * Se usa exclusivamente durante el borrado con dos hijos: el nodo que se
         * "elimina" en realidad recibe el valor de su sucesor in-orden y se mantiene
         * en la misma posición del árbol.
         *
         * @param dato nuevo valor a almacenar
         */
        void setDato(T dato) {
            this.dato = dato;
        }

        /**
         * Devuelve el hijo izquierdo del nodo (subárbol de valores menores).
         *
         * @return nodo hijo izquierdo, o {@code null} si no existe
         */
        Nodo getIzquierdo() {
            return izquierdo;
        }

        /**
         * Asigna el hijo izquierdo del nodo.
         * Se llama durante las inserciones (cuando el nuevo valor es menor que el actual)
         * y durante los reemplazos que ocurren en el borrado.
         *
         * @param izquierdo nodo que pasará a ser el hijo izquierdo
         */
        protected void setIzquierdo(Nodo izquierdo) {
            this.izquierdo = izquierdo;
        }

        /**
         * Devuelve el hijo derecho del nodo (subárbol de valores mayores o iguales).
         *
         * @return nodo hijo derecho, o {@code null} si no existe
         */
        Nodo getDerecho() {
            return derecho;
        }

        /**
         * Asigna el hijo derecho del nodo.
         * Se llama durante las inserciones (cuando el nuevo valor es mayor que el actual)
         * y durante los reemplazos que ocurren en el borrado.
         *
         * @param derecho nodo que pasará a ser el hijo derecho
         */
        protected void setDerecho(Nodo derecho) {
            this.derecho = derecho;
        }

        /**
         * Comprueba si el nodo es una hoja, es decir, no tiene hijos.
         * Una hoja tiene grado 0 y es el caso base de casi todas las recursiones.
         *
         * @return {@code true} si ambos hijos son {@code null}
         */
        boolean esHoja() {
            return izquierdo == null && derecho == null;
        }

        /**
         * Calcula el grado de este nodo concreto: 0, 1 ó 2 según cuántos hijos tenga.
         * Se usa en {@link #getGradoRecursivo} para propagar el máximo hacia arriba.
         *
         * @return número de hijos directos del nodo (0, 1 ó 2)
         */
        public int getGradoNodo() {
            int grado = 0;
            if (this.izquierdo != null) grado++; // tiene hijo izquierdo
            if (this.derecho   != null) grado++; // tiene hijo derecho
            return grado;
        }
    }

    // ======================================================================
    // CLASE INTERNA PÚBLICA — LISTA
    // Lista enlazada simple propia para sustituir ArrayList/List de Java.
    // Es pública y estática para que el código exterior (tests, Main) pueda
    // usar el tipo Lista<T> sin instanciar el árbol.
    // ======================================================================

    /**
     * Lista enlazada simple de propósito general usada como contenedor de resultados
     * en todos los recorridos y consultas del árbol.
     * <p>
     * Al ser estática puede usarse fuera del árbol como
     * {@code ArbolBinarioBusquedaRecursivo.Lista<Integer>}.
     *
     * @param <E> tipo de elementos que almacena la lista
     */
    public static class Lista<E> {

        /**
         * Nodo interno de la lista enlazada.
         * Cada elemento de la lista está envuelto en un NodoLista que apunta al siguiente.
         */
        private class NodoLista {
            E contenido;          // Dato almacenado en este eslabón de la lista
            NodoLista siguiente;  // Referencia al siguiente eslabón (null si es el último)

            /**
             * Crea un eslabón con el contenido indicado y siguiente a {@code null}.
             *
             * @param contenido dato que almacenará este nodo de la lista
             */
            NodoLista(E contenido) {
                this.contenido = contenido;
            }
        }

        private NodoLista cabeza; // Primer eslabón de la lista; null si la lista está vacía
        private int tamano = 0;   // Contador de elementos para devolver size() en O(1)

        /**
         * Añade un elemento al final de la lista en tiempo O(n).
         * <p>
         * Algoritmo: si la lista está vacía el nuevo nodo se convierte en la cabeza.
         * Si no, recorremos la lista hasta llegar al último nodo (cuyo {@code siguiente}
         * es {@code null}) y enlazamos el nuevo nodo a continuación.
         *
         * @param elemento dato a insertar al final de la lista
         */
        public void add(E elemento) {
            NodoLista nuevo = new NodoLista(elemento);
            if (cabeza == null) {
                cabeza = nuevo; // lista vacía: el nuevo nodo es el primero y el último
            } else {
                NodoLista temp = cabeza;
                while (temp.siguiente != null) temp = temp.siguiente; // avanzar hasta el final
                temp.siguiente = nuevo; // enlazar al final
            }
            tamano++;
        }

        /**
         * Elimina el elemento situado en la posición {@code index} (base 0).
         * <p>
         * Casos:
         * <ul>
         *   <li>Si {@code index} está fuera de rango, no hace nada (sin excepción).</li>
         *   <li>Si {@code index == 0}, la cabeza pasa a ser {@code cabeza.siguiente}.</li>
         *   <li>Si {@code index > 0}, recorre hasta el nodo anterior y salta el nodo a eliminar
         *       reconectando el puntero {@code siguiente}.</li>
         * </ul>
         * Se usa en {@link #getCaminoRecursivo} para deshacer el camino cuando una rama
         * no contiene el elemento buscado (backtracking).
         *
         * @param index posición del elemento a eliminar (0 = primero)
         */
        public void remove(int index) {
            if (index < 0 || index >= tamano) return; // índice inválido: ignorar
            if (index == 0) {
                cabeza = cabeza.siguiente; // eliminar la cabeza
            } else {
                NodoLista temp = cabeza;
                for (int i = 0; i < index - 1; i++) temp = temp.siguiente; // llegar al nodo previo
                temp.siguiente = temp.siguiente.siguiente; // saltar el nodo eliminado
            }
            tamano--;
        }

        /**
         * Devuelve el número de elementos de la lista en tiempo O(1) gracias al contador.
         *
         * @return número de elementos almacenados
         */
        public int size() {
            return tamano;
        }

        /**
         * Devuelve una representación textual de la lista en formato {@code [a, b, c]}.
         * Usa {@code StringBuilder} para evitar crear múltiples objetos String en cada
         * concatenación.
         *
         * @return cadena con todos los elementos separados por comas y entre corchetes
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
         * Devuelve el elemento en la posición {@code index} sin eliminarlo.
         * Realiza un recorrido lineal O(n) desde la cabeza.
         *
         * @param index posición del elemento (0 = primero)
         * @return elemento almacenado en esa posición
         */
        public E get(int index) {
            NodoLista temp = cabeza;
            for (int i = 0; i < index; i++) temp = temp.siguiente;
            return temp.contenido;
        }

        /**
         * Indica si la lista no contiene ningún elemento.
         *
         * @return {@code true} si el tamaño es 0
         */
        public boolean isEmpty() {
            return tamano == 0;
        }
    }

    // ======================================================================
    // ATRIBUTO RAÍZ
    // ======================================================================

    /**
     * Nodo raíz del árbol. Apunta a {@code null} cuando el árbol está vacío.
     * Es {@code protected} para que las subclases puedan leer la raíz directamente
     * cuando necesitan crear subárboles (ver {@link #getSubArbolIzquierda()}).
     */
    protected Nodo raiz;

    // ======================================================================
    // INSERCIÓN
    // ======================================================================

    /**
     * Inserta un elemento en el árbol respetando la propiedad BST.
     * <p>
     * Delega en {@link #addRecursivo} y actualiza {@code raiz} con el resultado,
     * lo que permite también tratar el caso en que el árbol estaba vacío
     * (addRecursivo devuelve el nuevo nodo, que se convierte en raíz).
     *
     * @param elemento valor a insertar; no se insertan duplicados (se ignoran)
     */
    @Override
    public void add(T elemento) {
        this.raiz = addRecursivo(this.raiz, elemento);
    }

    /**
     * Método recursivo que localiza la posición correcta de inserción y crea el nodo.
     * <p>
     * Algoritmo:
     * <ol>
     *   <li>Si {@code actual} es {@code null}, hemos encontrado el hueco: devolvemos un nodo nuevo.</li>
     *   <li>Si el elemento es menor que el dato del nodo actual, bajamos por la izquierda.</li>
     *   <li>Si el elemento es mayor, bajamos por la derecha.</li>
     *   <li>Si es igual (duplicado), no hacemos nada y devolvemos el nodo sin cambios.</li>
     * </ol>
     * Al devolver siempre el nodo actual, la recursión reconstruye los punteros padre→hijo
     * automáticamente a través de la pila de llamadas.
     *
     * @param actual  nodo que se examina en esta llamada (puede ser null)
     * @param elemento valor a insertar
     * @return el nodo actual (sin cambios) o un nuevo nodo si {@code actual} era null
     */
    private Nodo addRecursivo(Nodo actual, T elemento) {
        if (actual == null) return new Nodo(elemento); // posición encontrada: crear hoja
        int comp = elemento.compareTo(actual.dato);
        if      (comp < 0) actual.izquierdo = addRecursivo(actual.izquierdo, elemento); // ir a la izquierda
        else if (comp > 0) actual.derecho   = addRecursivo(actual.derecho,   elemento); // ir a la derecha
        // comp == 0: duplicado, no se inserta
        return actual;
    }

    // ======================================================================
    // CONSULTAS DE ESTRUCTURA
    // ======================================================================

    /**
     * Devuelve el grado del árbol: el máximo número de hijos que tiene cualquier nodo.
     * <p>
     * En un árbol binario el grado máximo es 2. Si todos los nodos son hojas, el grado es 0.
     *
     * @return grado máximo del árbol (0, 1 ó 2), o 0 si el árbol está vacío
     */
    @Override
    public int getGrado() {
        return getGradoRecursivo(this.raiz);
    }

    /**
     * Recorre el árbol completo calculando el grado de cada nodo y propagando el máximo.
     * <p>
     * En cada nodo compara su propio grado con el grado máximo de sus subárboles
     * izquierdo y derecho, devolviendo el valor más alto de los tres.
     *
     * @param nodo nodo raíz del subárbol que se está evaluando
     * @return grado máximo encontrado en el subárbol (0 si {@code nodo} es null)
     */
    private int getGradoRecursivo(Nodo nodo) {
        if (nodo == null) return 0; // árbol vacío o hemos llegado al final de una rama
        int gradoActual = nodo.getGradoNodo();                  // grado de este nodo (0, 1 ó 2)
        int gradoIzq    = getGradoRecursivo(nodo.getIzquierdo()); // máximo en subárbol izquierdo
        int gradoDer    = getGradoRecursivo(nodo.getDerecho());   // máximo en subárbol derecho
        return Math.max(gradoActual, Math.max(gradoIzq, gradoDer)); // devolver el mayor
    }

    /**
     * Devuelve la altura del árbol: número de nodos en el camino más largo desde la raíz
     * hasta una hoja.
     * <p>
     * Convenio: árbol vacío → -1, árbol con un solo nodo (la raíz) → 0.
     * Este convenio hace que la fórmula {@code 1 + max(alturaIzq, alturaDer)} sea correcta
     * en el caso base: {@code 1 + (-1) = 0}.
     *
     * @return altura del árbol (-1 si está vacío, 0 si solo tiene la raíz)
     */
    @Override
    public int getAltura() {
        return getAlturaRecursivo(this.raiz);
    }

    /**
     * Calcula recursivamente la altura del subárbol cuya raíz es {@code nodo}.
     * <p>
     * Algoritmo: la altura de un nodo es 1 más la mayor altura de sus dos subárboles.
     * El caso base es {@code null} → devuelve -1, de modo que una hoja
     * ({@code izquierdo == null && derecho == null}) devuelve {@code 1 + max(-1,-1) = 0}.
     *
     * @param nodo raíz del subárbol que se mide
     * @return altura del subárbol (-1 si {@code nodo} es null)
     */
    private int getAlturaRecursivo(Nodo nodo) {
        if (nodo == null) return -1; // caso base: rama vacía aporta -1
        return 1 + Math.max(getAlturaRecursivo(nodo.getIzquierdo()),
                            getAlturaRecursivo(nodo.getDerecho()));
    }

    /**
     * Determina si el árbol es homogéneo: cada nodo interno tiene exactamente 2 hijos
     * (ningún nodo tiene un único hijo).
     * <p>
     * Un árbol vacío o formado solo por una raíz (hoja) se considera homogéneo.
     *
     * @return {@code true} si el árbol es homogéneo o está vacío
     */
    @Override
    public boolean isArbolHomogeneo() {
        return isHomogeneoRecursivo(this.raiz);
    }

    /**
     * Comprueba recursivamente la homogeneidad en el subárbol dado.
     * <p>
     * Reglas de evaluación:
     * <ul>
     *   <li>Nodo {@code null} → {@code true} (rama vacía no viola nada).</li>
     *   <li>Nodo hoja → {@code true} (0 hijos está permitido).</li>
     *   <li>Nodo con exactamente 1 hijo → {@code false} (viola la homogeneidad).</li>
     *   <li>Nodo con 2 hijos → verificar recursivamente ambos subárboles.</li>
     * </ul>
     *
     * @param nodo raíz del subárbol que se evalúa
     * @return {@code false} en cuanto se encuentra un nodo con un solo hijo
     */
    private boolean isHomogeneoRecursivo(Nodo nodo) {
        if (nodo == null)       return true;  // rama vacía: ok
        if (nodo.esHoja())      return true;  // hoja (0 hijos): ok
        if (nodo.getGradoNodo() == 1) return false; // 1 solo hijo: NO homogéneo
        // 2 hijos: comprobar recursivamente ambos subárboles
        return isHomogeneoRecursivo(nodo.getIzquierdo())
            && isHomogeneoRecursivo(nodo.getDerecho());
    }

    /**
     * Determina si el árbol es completo (perfecto): todos los niveles están completamente
     * ocupados y todas las hojas están en el mismo nivel.
     * <p>
     * Un árbol perfecto con altura {@code h} tiene exactamente {@code 2^(h+1) - 1} nodos.
     * Si el número real de nodos coincide con esa fórmula, el árbol es completo.
     *
     * @return {@code true} si el árbol es completo
     */
    @Override
    public boolean isArbolCompleto() {
        int numNodos = contarNodos(raiz);
        int altura   = getAltura();
        return numNodos == (int)(Math.pow(2, altura + 1) - 1); // 2^(h+1) - 1 nodos exactos
    }

    /**
     * Determina si el árbol es casi completo (semi-completo): todos los niveles están llenos
     * excepto posiblemente el último, que debe estar relleno de izquierda a derecha.
     * <p>
     * Algoritmo: se asigna a cada nodo un índice teórico como si el árbol fuera un array
     * (raíz → 0, hijo izquierdo de i → 2i+1, hijo derecho de i → 2i+2).
     * Si algún índice supera el número total de nodos, hay un hueco y el árbol no es casi completo.
     *
     * @return {@code true} si el árbol es casi completo
     */
    @Override
    public boolean isArbolCasiCompleto() {
        int numNodos = contarNodos(raiz);
        return esCasiCompletoRecursivo(raiz, 0, numNodos);
    }

    /**
     * Cuenta todos los nodos del subárbol cuya raíz es {@code nodo}.
     * Suma 1 por cada nodo no nulo, recorriendo recursivamente izquierda y derecha.
     *
     * @param nodo raíz del subárbol a contar
     * @return número total de nodos en el subárbol (0 si {@code nodo} es null)
     */
    private int contarNodos(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodos(nodo.getIzquierdo()) + contarNodos(nodo.getDerecho());
    }

    /**
     * Comprueba recursivamente si el subárbol es casi completo usando índices de array.
     * <p>
     * Para un árbol representado como array (sin punteros), el hijo izquierdo del nodo
     * en posición {@code i} estaría en {@code 2*i+1} y el derecho en {@code 2*i+2}.
     * Si algún índice alcanza o supera {@code totalNodos}, significa que existe una posición
     * vacía antes de ese nodo en el array, es decir, un hueco en la parte izquierda → no
     * es casi completo.
     *
     * @param nodo       raíz del subárbol evaluado
     * @param indice     índice teórico de este nodo en un array imaginario
     * @param totalNodos número total de nodos del árbol (para comparar contra el índice)
     * @return {@code true} si no hay huecos hasta el índice {@code totalNodos - 1}
     */
    private boolean esCasiCompletoRecursivo(Nodo nodo, int indice, int totalNodos) {
        if (nodo == null)        return true;  // rama vacía: no viola nada
        if (indice >= totalNodos) return false; // índice fuera de rango: hay un hueco
        return esCasiCompletoRecursivo(nodo.getIzquierdo(), 2 * indice + 1, totalNodos)
            && esCasiCompletoRecursivo(nodo.getDerecho(),   2 * indice + 2, totalNodos);
    }

    // ======================================================================
    // CONSULTAS DE DATOS — NIVEL Y CAMINO
    // ======================================================================

    /**
     * Devuelve una lista con todos los datos almacenados en el nivel {@code nivel} del árbol.
     * La raíz es el nivel 0, sus hijos el nivel 1, etc.
     *
     * @param nivel profundidad de los nodos que se quieren recuperar (0 = raíz)
     * @return lista con los datos de ese nivel; vacía si el nivel no existe
     */
    @Override
    public Lista<T> getListaDatosNivel(int nivel) {
        Lista<T> lista = new Lista<>();
        getListaNivelRecursivo(this.raiz, nivel, 0, lista);
        return lista;
    }

    /**
     * Recorre el árbol en profundidad incrementando un contador de nivel.
     * Cuando {@code nivelActual == nivelObjetivo} añade el dato del nodo a la lista
     * y retorna (no sigue bajando porque los descendientes están en niveles más profundos).
     *
     * @param nodo          nodo que se procesa en esta llamada
     * @param nivelObjetivo nivel cuyos datos se quieren recolectar
     * @param nivelActual   nivel en el que se encuentra {@code nodo}
     * @param lista         lista acumuladora donde se añaden los datos encontrados
     */
    private void getListaNivelRecursivo(Nodo nodo, int nivelObjetivo, int nivelActual, Lista<T> lista) {
        if (nodo == null) return; // rama vacía: no hay datos
        if (nivelActual == nivelObjetivo) {
            lista.add(nodo.getDato()); // nivel alcanzado: añadir dato
            return;                    // no bajar más: los hijos están en el nivel siguiente
        }
        // Bajar un nivel en ambas ramas
        getListaNivelRecursivo(nodo.getIzquierdo(), nivelObjetivo, nivelActual + 1, lista);
        getListaNivelRecursivo(nodo.getDerecho(),   nivelObjetivo, nivelActual + 1, lista);
    }

    /**
     * Devuelve la secuencia de valores desde la raíz hasta el nodo que contiene {@code destino}.
     * <p>
     * Si {@code destino} no existe en el árbol, devuelve una lista vacía.
     * Aprovecha la propiedad BST para descartar ramas enteras en cada paso.
     *
     * @param destino valor a buscar y hasta el que se quiere trazar el camino
     * @return lista con los valores del camino raíz → destino; vacía si no se encuentra
     */
    @Override
    public Lista<T> getCamino(T destino) {
        Lista<T> camino = new Lista<>();
        getCaminoRecursivo(this.raiz, destino, camino);
        return camino;
    }

    /**
     * Busca {@code destino} añadiendo cada nodo visitado al camino (backtracking).
     * <p>
     * Algoritmo:
     * <ol>
     *   <li>Si el nodo es {@code null}, rama sin salida → devuelve {@code false}.</li>
     *   <li>Añadir el dato del nodo actual al camino (prueba ese nodo).</li>
     *   <li>Si el dato coincide con {@code destino} → encontrado, devuelve {@code true}.</li>
     *   <li>Usar la propiedad BST para bajar solo por la rama correcta.</li>
     *   <li>Si la llamada recursiva devuelve {@code false}, el destino no está en esa rama:
     *       se elimina el nodo recién añadido del camino (deshacemos el paso) y se devuelve
     *       {@code false} para que el padre también pueda deshacer si es necesario.</li>
     * </ol>
     *
     * @param nodo    nodo que se visita en esta llamada
     * @param destino valor que se busca
     * @param camino  lista que acumula el camino actual
     * @return {@code true} si el destino se encuentra en el subárbol de {@code nodo}
     */
    private boolean getCaminoRecursivo(Nodo nodo, T destino, Lista<T> camino) {
        if (nodo == null) return false;       // rama vacía: no está aquí
        camino.add(nodo.getDato());           // añadir nodo actual al camino (tentativa)
        if (nodo.getDato().equals(destino)) return true; // ¡encontrado!

        boolean encontrado;
        if (destino.compareTo(nodo.getDato()) < 0) {
            encontrado = getCaminoRecursivo(nodo.getIzquierdo(), destino, camino); // ir a la izquierda
        } else {
            encontrado = getCaminoRecursivo(nodo.getDerecho(), destino, camino);   // ir a la derecha
        }

        if (!encontrado) camino.remove(camino.size() - 1); // backtracking: quitar el nodo fallido
        return encontrado;
    }

    // ======================================================================
    // RECORRIDOS
    // ======================================================================

    /**
     * Devuelve todos los elementos del árbol en orden central (in-orden): izquierda → raíz → derecha.
     * <p>
     * Gracias a la propiedad BST, este recorrido siempre produce los elementos ordenados
     * de menor a mayor. Es el recorrido más útil para verificar la corrección del árbol.
     *
     * @return lista con todos los elementos en orden ascendente
     */
    @Override
    public Lista<T> getListaOrdenCentral() {
        Lista<T> lista = new Lista<>();
        inOrden(this.raiz, lista);
        return lista;
    }

    /**
     * Recorre el subárbol en in-orden: primero el subárbol izquierdo, luego la raíz y
     * por último el subárbol derecho. Al respetar esa secuencia y la propiedad BST,
     * los elementos se añaden de menor a mayor.
     *
     * @param nodo  raíz del subárbol que se recorre
     * @param lista lista donde se acumulan los elementos en orden
     */
    private void inOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            inOrden(nodo.getIzquierdo(), lista); // visitar subárbol izquierdo (valores menores)
            lista.add(nodo.getDato());           // visitar la raíz
            inOrden(nodo.getDerecho(), lista);   // visitar subárbol derecho (valores mayores)
        }
    }

    /**
     * Devuelve todos los elementos en pre-orden: raíz → izquierda → derecha.
     * <p>
     * El primer elemento de la lista siempre es la raíz del árbol.
     * Este recorrido es útil para exportar la estructura jerárquica: si se inserta
     * la lista resultante en un nuevo árbol en ese mismo orden, se obtiene un árbol
     * con la misma estructura.
     *
     * @return lista con todos los elementos en pre-orden
     */
    @Override
    public Lista<T> getListaPreOrden() {
        Lista<T> lista = new Lista<>();
        preOrden(this.raiz, lista);
        return lista;
    }

    /**
     * Recorre el subárbol en pre-orden: primero la raíz, luego el subárbol izquierdo
     * y por último el subárbol derecho. La raíz siempre se procesa antes que sus hijos.
     *
     * @param nodo  raíz del subárbol que se recorre
     * @param lista lista donde se acumulan los elementos
     */
    private void preOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            lista.add(nodo.getDato());         // visitar la raíz primero
            preOrden(nodo.getIzquierdo(), lista); // luego subárbol izquierdo
            preOrden(nodo.getDerecho(), lista);   // y por último subárbol derecho
        }
    }

    /**
     * Devuelve todos los elementos en post-orden: izquierda → derecha → raíz.
     * <p>
     * El último elemento de la lista siempre es la raíz del árbol.
     * Este recorrido es útil para liberar recursos: se procesan todos los hijos
     * antes de procesar el padre.
     *
     * @return lista con todos los elementos en post-orden
     */
    @Override
    public Lista<T> getListaPostOrden() {
        Lista<T> lista = new Lista<>();
        postOrden(this.raiz, lista);
        return lista;
    }

    /**
     * Recorre el subárbol en post-orden: primero el subárbol izquierdo, luego el derecho
     * y finalmente la raíz. La raíz se procesa siempre después de todos sus descendientes.
     *
     * @param nodo  raíz del subárbol que se recorre
     * @param lista lista donde se acumulan los elementos
     */
    private void postOrden(Nodo nodo, Lista<T> lista) {
        if (nodo != null) {
            postOrden(nodo.getIzquierdo(), lista); // subárbol izquierdo primero
            postOrden(nodo.getDerecho(), lista);   // subárbol derecho después
            lista.add(nodo.getDato());             // raíz la última
        }
    }

    // ======================================================================
    // SUBÁRBOLES Y SUMA
    // ======================================================================

    /**
     * Método abstracto que cada subclase debe implementar para calcular la suma
     * de todos sus elementos según su tipo concreto (int, float, etc.).
     * No puede implementarse aquí porque el tipo genérico T no tiene operador {@code +}.
     *
     * @return suma total de los elementos del árbol como entero
     */
    public abstract int getSuma();

    /**
     * Devuelve una vista del subárbol izquierdo de la raíz (todos los valores menores).
     * <p>
     * El subárbol devuelto comparte los nodos con el árbol original (no es una copia),
     * por lo que modificarlo afectaría al árbol principal. Si se necesita una copia
     * independiente, las subclases concretas deben sobreescribir este método
     * (como hace {@link ArbolBinarioDeBusquedaEnteros}).
     * <p>
     * La clase anónima que se crea implementa los métodos abstractos con stubs vacíos
     * ya que esta implementación base no puede calcular la suma.
     *
     * @return instancia que representa el subárbol izquierdo; raíz de la instancia =
     *         hijo izquierdo de la raíz del árbol original
     */
    @Override
    public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() {
        ArbolBinarioBusquedaRecursivo<T> sub = new ArbolBinarioBusquedaRecursivo<T>() {
            @Override public int getSuma() { return 0; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() { return null; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha()   { return null; }
        };
        if (this.raiz != null) sub.raiz = this.raiz.getIzquierdo(); // apuntar al hijo izquierdo
        return sub;
    }

    /**
     * Devuelve una vista del subárbol derecho de la raíz (todos los valores mayores).
     * <p>
     * Misma nota que {@link #getSubArbolIzquierda()}: los nodos son compartidos.
     * Las subclases concretas sobreescriben esto para devolver una copia real.
     *
     * @return instancia que representa el subárbol derecho; raíz de la instancia =
     *         hijo derecho de la raíz del árbol original
     */
    @Override
    public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha() {
        ArbolBinarioBusquedaRecursivo<T> sub = new ArbolBinarioBusquedaRecursivo<T>() {
            @Override public int getSuma() { return 0; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolIzquierda() { return null; }
            @Override public InterfazArbolBinarioDeBusqueda<T> getSubArbolDerecha()   { return null; }
        };
        if (this.raiz != null) sub.raiz = this.raiz.getDerecho(); // apuntar al hijo derecho
        return sub;
    }

    // ======================================================================
    // BORRADO
    // ======================================================================

    /**
     * Elimina el elemento {@code elemento} del árbol manteniendo la propiedad BST.
     * Si el elemento no existe, el árbol no se modifica.
     *
     * @param elemento valor a eliminar
     */
    @Override
    public void remove(T elemento) {
        this.raiz = removeRecursivo(this.raiz, elemento);
    }

    /**
     * Busca y elimina el nodo que contiene {@code elemento}, reconstruyendo los punteros
     * a través de la pila de llamadas (igual que en {@link #addRecursivo}).
     * <p>
     * Se manejan tres casos:
     * <ol>
     *   <li><b>Hoja o un solo hijo</b>: se devuelve el hijo que exista (o null si es hoja).
     *       El nodo eliminado queda desconectado y el recolector de basura lo libera.</li>
     *   <li><b>Dos hijos</b>: no se puede eliminar directamente porque rompería el árbol.
     *       En su lugar, se busca el <em>sucesor in-orden</em> (el nodo mínimo del subárbol
     *       derecho), se copia su valor al nodo "eliminado" y se borra el sucesor
     *       del subárbol derecho. Esto es seguro porque el sucesor tiene como máximo un hijo.</li>
     * </ol>
     *
     * @param actual  nodo raíz del subárbol donde buscar
     * @param elemento valor a eliminar
     * @return el nodo {@code actual} (posiblemente modificado) o su reemplazo
     */
    private Nodo removeRecursivo(Nodo actual, T elemento) {
        if (actual == null) return null; // elemento no existe: nada que hacer
        int comparacion = elemento.compareTo(actual.getDato());
        if (comparacion < 0) {
            // El elemento está en el subárbol izquierdo
            actual.setIzquierdo(removeRecursivo(actual.getIzquierdo(), elemento));
        } else if (comparacion > 0) {
            // El elemento está en el subárbol derecho
            actual.setDerecho(removeRecursivo(actual.getDerecho(), elemento));
        } else {
            // Encontrado: aplicar uno de los tres casos
            if (actual.getIzquierdo() == null) return actual.getDerecho(); // caso 1a: sin hijo izquierdo
            if (actual.getDerecho()   == null) return actual.getIzquierdo(); // caso 1b: sin hijo derecho
            // Caso 2: dos hijos → reemplazar por el sucesor in-orden (mínimo del subárbol derecho)
            actual.setDato(encontrarMinimo(actual.getDerecho()));
            actual.setDerecho(removeRecursivo(actual.getDerecho(), actual.getDato()));
        }
        return actual;
    }

    /**
     * Encuentra el valor mínimo del subárbol cuya raíz es {@code nodo}.
     * <p>
     * En un BST, el valor mínimo siempre está en el nodo más a la izquierda posible.
     * Se usa en {@link #removeRecursivo} para localizar el sucesor in-orden cuando
     * se elimina un nodo con dos hijos.
     *
     * @param nodo raíz del subárbol donde buscar el mínimo (no puede ser null)
     * @return el valor mínimo encontrado en el subárbol
     */
    private T encontrarMinimo(Nodo nodo) {
        T min = nodo.getDato();
        while (nodo.getIzquierdo() != null) {
            min  = nodo.getIzquierdo().getDato(); // el mínimo siempre está a la izquierda
            nodo = nodo.getIzquierdo();           // avanzar hacia la izquierda
        }
        return min;
    }

    /**
     * Vacía el árbol apuntando {@code raiz} a {@code null}.
     * Los nodos que quedan desconectados son recogidos por el recolector de basura de Java.
     * Tras esta llamada, el árbol se comporta como recién creado.
     */
    @Override
    public void clear() {
        this.raiz = null;
    }
}
