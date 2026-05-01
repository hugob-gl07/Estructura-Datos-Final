package Grafo_Conocimiento;
/**
 * Implementación principal de un Grafo de Conocimiento (Knowledge Graph) basado en tripletas RDF.
 * Esta clase gestiona la topología del grafo y proporciona algoritmos avanzados de búsqueda
 * y optimización de redes.
 * * @param <T> Tipo de dato genérico para la identificación de las entidades (vértices).
 */
public class Grafo<T> {
    /** Lista maestra que contiene todos los nodos registrados en el sistema */
    private Lista<Vertice<T>> listaVertices;
    /** Lista global de arcos, necesaria para algoritmos de optimización como Kruskal */
    private ListaArcos<T> listaArcos; // Especializada: Guardamos todos para Kruskal
    /**
     * Constructor que inicializa las estructuras de almacenamiento mediante nuestras
     * implementaciones manuales de listas.
     */
    public Grafo() {
        this.listaVertices = new Lista<>();
        this.listaArcos = new ListaArcos<>(); // Inicialización con la clase especializada
    }
    /**
     * Añade una entidad al grafo asegurando la unicidad de los datos.
     * @param v El vértice que se desea incorporar.
     */
    public void addVertice(Vertice<T> v) {
        // Verificamos si el dato ya existe antes de añadirlo
        if (buscarVertice(v.data) == null) {
            this.listaVertices.add(v);
        } else {
            System.out.println("Aviso: El vértice [" + v.data + "] ya existe en el grafo.");
        }
    }
    /**
     * Establece una conexión dirigida entre dos nodos. Actualiza tanto la lista global
     * de arcos como las listas de adyacencia locales de los vértices implicados.
     * * @param origen Vértice de partida (Sujeto).
     * @param destino Vértice de llegada (Objeto).
     * @param predicado Etiqueta de la relación (Verbo/Propiedad).
     * @param coste Peso asociado a la relación.
     */
    public void conectar(Vertice<T> origen, Vertice<T> destino, String predicado, double coste) {
        // Validamos que el arco no sea un duplicado exacto
        if (existeArco(origen, destino, predicado, coste)) {
            System.out.println("Aviso: La relación ya existe.");
            return;
        }

        Arco<T> nuevoArco = new Arco<>(origen, destino, predicado, coste);
        this.listaArcos.add(nuevoArco); // El grafo gestiona el arco en la lista maestra
        origen.arcosSalida.add(nuevoArco); // Se añade a la lista especializada del vértice
        destino.arcosEntrada.add(nuevoArco); // Se añade a la lista de entrada del destino
    }

    /**
     * Verifica si una relación específica ya ha sido registrada entre dos vértices.
     */
    private boolean existeArco(Vertice<T> o, Vertice<T> d, String p, double c) {
        for (int i = 0; i < listaArcos.size(); i++) {
            Arco<T> actual = listaArcos.get(i);
            if (actual.getOrigen() == o && actual.getDestino() == d &&
                    actual.getPredicado().equals(p) && actual.getCoste() == c) {
                return true;
            }
        }
        return false;
    }

    /**
     * Localiza un vértice en la lista maestra comparando el contenido de los datos.
     * @param info Dato a buscar.
     * @return El vértice encontrado o null.
     */
    public Vertice<T> buscarVertice(T info) {
        for (int i = 0; i < listaVertices.size(); i++) {
            if (listaVertices.get(i).data.equals(info)) {
                return listaVertices.get(i);
            }
        }
        return null;
    }

    /**Devuelve el grado de los nodos de entrada, es decir, el numero de aristas que salen de ese nodo*/
    public int getGradoEntrada(Vertice<T> v) {
        return v.arcosEntrada.size();
    }
    /**Devuelve el grado de los nodos de salida, es decir, el numero de aristas que apuntan a ese nodo*/
    public int getGradoSalida(Vertice<T> v) {
        return v.arcosSalida.size();
    }
    /**Devuelve el grado total*/
    public int getGradoTotal(Vertice<T> v) {
        return getGradoEntrada(v) + getGradoSalida(v);
    }
    /** Muestra por consola todas las relaciones existentes en el grafo. */
    public void imprimirBaseConocimiento() {
        System.out.println("--- BASE DE CONOCIMIENTO RDF ---");
        for (int i = 0; i < listaArcos.size(); i++) {
            Arco<T> a = listaArcos.get(i);
            System.out.println("[" + a.getOrigen().data + "] --(" + a.getPredicado() + ")--> [" + a.getDestino().data + "]");
        }
    }
    /** --- ALGORITMOS DE OPTIMIZACIÓN --- */


    /**--- METODO ES CONEXO ---*/

    /**
     * Comprueba si el grafo es conexo.
     * Es decir, si existe un camino (ignorando la dirección si es necesario)
     * que conecte todos los vértices.
     */
    public boolean esConexo() {
        if (listaVertices.isEmpty()) return true;

        // 1. Resetear estados de visitado
        resetEstados();

        // 2. Usar nuestra Lista como una Cola (Queue) para un BFS
        Lista<Vertice<T>> cola = new Lista<>();

        // Empezamos por el primer vértice que tengamos
        Vertice<T> inicio = listaVertices.get(0);
        inicio.visitado = true;
        cola.add(inicio);

        int visitadosContador = 0;

        while (!cola.isEmpty()) {
            Vertice<T> actual = cola.get(0);
            cola.remove(0); // Extraemos el primero
            visitadosContador++;

            // Revisamos vecinos (salida)
            for (int i = 0; i < actual.arcosSalida.size(); i++) {
                Vertice<T> vecino = actual.arcosSalida.get(i).getDestino();
                if (!vecino.visitado) {
                    vecino.visitado = true;
                    cola.add(vecino);
                }
            }

            // IMPORTANTE: Para conectividad general, también revisamos quién le apunta
            for (int i = 0; i < actual.arcosEntrada.size(); i++) {
                Vertice<T> vecino = actual.arcosEntrada.get(i).getOrigen();
                if (!vecino.visitado) {
                    vecino.visitado = true;
                    cola.add(vecino);
                }
            }
        }

        // Si el número de visitados coincide con el total, el grafo está unido
        return visitadosContador == listaVertices.size();
    }

    /**
     * Limpia los atributos de control de todos los vértices.
     * Debe llamarse antes de cualquier algoritmo de recorrido.
     */
    public void resetEstados() {
        for (int i = 0; i < listaVertices.size(); i++) {
            Vertice<T> v = listaVertices.get(i);
            v.visitado = false;
            v.distancia = Double.MAX_VALUE;
            v.anterior = null;
        }
    }

    /** --- ALGORITMO DE DIJKSTRA ---*/

    /**
     * Implementación del algoritmo de Dijkstra para el cálculo de rutas mínimas.
     * Utiliza una estrategia de exploración voraz (greedy) para encontrar la distancia
     * más corta desde el origen a todos los nodos.
     * * @param origen Nodo desde el cual comenzar la exploración.
     */
    public void ejecutarDijkstra(Vertice<T> origen) {
        // Reset de estados
        for (int i = 0; i < listaVertices.size(); i++) {
            Vertice<T> v = listaVertices.get(i);
            v.distancia = Double.MAX_VALUE;
            v.visitado = false;
            v.anterior = null;
        }
        origen.distancia = 0;

        for (int count = 0; count < listaVertices.size(); count++) {
            Vertice<T> u = minDistance();
            if (u == null) break;
            u.visitado = true;

            for (int i = 0; i < u.arcosSalida.size(); i++) {
                Arco<T> arco = u.arcosSalida.get(i);
                Vertice<T> v = arco.getDestino(); // Uso de getter
                if (!v.visitado && u.distancia != Double.MAX_VALUE
                        && u.distancia + arco.getCoste() < v.distancia) { // Uso de getter
                    v.distancia = u.distancia + arco.getCoste();
                    v.anterior = u;
                }
            }
        }
    }

    private Vertice<T> minDistance() {
        double min = Double.MAX_VALUE;
        Vertice<T> minVertice = null;
        for (int i = 0; i < listaVertices.size(); i++) {
            Vertice<T> v = listaVertices.get(i);
            if (!v.visitado && v.distancia <= min) {
                min = v.distancia;
                minVertice = v;
            }
        }
        return minVertice;
    }

    /**---ALGORITMO DE KRUSKAL---*/

    /**
     * Implementación del algoritmo de Kruskal para hallar el Árbol de Expansión Mínima (MST).
     * Ideal para reducir la redundancia en la base de conocimiento manteniendo la conectividad.
     * * @return Lista de arcos que forman la infraestructura mínima de la red.
     */
    public Lista<Arco<T>> ejecutarKruskal() {
        Lista<Arco<T>> mst = new Lista<>();

        // 1. Ordenar todos los arcos del grafo por coste (Burbuja manual)
        ordenarArcosPorCoste();

        // 2. Inicializar estructuras para Union-Find
        // Usamos la posición del vértice en 'listaVertices' como su ID de conjunto
        int numVertices = listaVertices.size();
        int[] padre = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            padre[i] = i; // Al principio cada vértice es su propio padre
        }

        // 3. Recorrer arcos ordenados y aplicar Union-Find
        for (int i = 0; i < listaArcos.size(); i++) {
            Arco<T> arco = listaArcos.get(i);

            int idOrigen = obtenerIndiceVertice(arco.getOrigen()); // Uso de getter
            int idDestino = obtenerIndiceVertice(arco.getDestino()); // Uso de getter

            // Buscamos si pertenecen al mismo conjunto (evita ciclos)
            int raizOrigen = buscarRaiz(padre, idOrigen);
            int raizDestino = buscarRaiz(padre, idDestino);

            // Si las raíces son distintas, no hay ciclo
            if (raizOrigen != raizDestino) {
                mst.add(arco); // Añadimos al MST
                unirConjuntos(padre, raizOrigen, raizDestino); // Unimos los conjuntos
            }

            // Si ya tenemos V-1 arcos, el MST está completo
            if (mst.size() == numVertices - 1) break;
        }

        return mst;
    }

    /** --- MÉTODOS AUXILIARES PARA KRUSKAL ---*/

    /**
     * Ordenación manual de la lista de arcos utilizando el algoritmo de la burbuja.
     * Necesario para que Kruskal procese primero los arcos de menor peso.
     */
    private void ordenarArcosPorCoste() {
        int n = listaArcos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaArcos.get(j).getCoste() > listaArcos.get(j + 1).getCoste()) { // Uso de getter
                    // Swap manual de arcos en nuestra Lista
                    // Nota: Esto requiere que tu clase Lista tenga un método set(index, elemento)
                    // Si no lo tienes, el intercambio se hace obteniendo y borrando.
                    intercambiarArcos(j, j + 1);
                }
            }
        }
    }
    // --- MÉTODOS DE LA ESTRUCTURA UNION-FIND ---


    private int buscarRaiz(int[] padre, int i) {
        if (padre[i] == i) return i;
        return buscarRaiz(padre, padre[i]);
    }

    private void unirConjuntos(int[] padre, int x, int y) {
        int raizX = buscarRaiz(padre, x);
        int raizY = buscarRaiz(padre, y);
        padre[raizX] = raizY;
    }

    private int obtenerIndiceVertice(Vertice<T> v) {
        for (int i = 0; i < listaVertices.size(); i++) {
            if (listaVertices.get(i) == v) return i;
        }
        return -1;
    }

    /**
     * Intercambia dos arcos de posición dentro de la lista de arcos del grafo.
     * @param i Índice del primer arco
     * @param j Índice del segundo arco
     */
    private void intercambiarArcos(int i, int j) {
        // 1. Obtenemos las referencias de los arcos actuales
        Arco<T> arcoI = listaArcos.get(i);
        Arco<T> arcoJ = listaArcos.get(j);

        // 2. Usamos el método set para intercambiar sus posiciones en la lista
        listaArcos.set(i, arcoJ);
        listaArcos.set(j, arcoI);
    }
}
