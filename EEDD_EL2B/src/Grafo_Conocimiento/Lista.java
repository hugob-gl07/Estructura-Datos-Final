package Grafo_Conocimiento;

/**
 * Implementación personalizada de una Lista Enlazada Simple.
 * Diseñada para evitar dependencias externas (java.util) y proporcionar
 * las operaciones básicas de almacenamiento para el grafo.
 * * @param <E> Tipo de elementos almacenados en la lista.
 */
public class Lista<E> {
    private class NodoLista {
        E contenido;
        NodoLista siguiente;
        NodoLista(E contenido) { this.contenido = contenido; }
    }

    private NodoLista cabeza;
    private int tamano = 0;
    /**
     * Inserta un nuevo elemento al final de la lista.
     * @param elemento Objeto a añadir.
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
     * Recupera un elemento según su posición.
     * @param index Índice base 0.
     * @return El contenido del nodo o null si el índice es inválido.
     */
    public E get(int index) {
        if (index < 0 || index >= tamano) return null;
        NodoLista temp = cabeza;
        for (int i = 0; i < index; i++) temp = temp.siguiente;
        return temp.contenido;
    }
    /**
     * Elimina el elemento en la posición indicada y reestructura los enlaces.
     * @param index Índice del elemento a borrar.
     */
    public void remove(int index) {
        if (index < 0 || index >= tamano) return;
        if (index == 0) cabeza = cabeza.siguiente;
        else {
            NodoLista temp = cabeza;
            for (int i = 0; i < index - 1; i++) temp = temp.siguiente;
            temp.siguiente = temp.siguiente.siguiente;
        }
        tamano--;
    }
    /** @return Cantidad de elementos actuales. */
    public int size() { return tamano; }
    /** @return true si la lista no contiene elementos. */
    public boolean isEmpty() { return tamano == 0; }

    // Añadir a Lista.java
    public void set(int index, E elemento) {
        if (index < 0 || index >= tamano) return;
        NodoLista temp = cabeza;
        for (int i = 0; i < index; i++) temp = temp.siguiente;
        temp.contenido = elemento;
    }
}