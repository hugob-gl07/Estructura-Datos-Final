package Arboles.ArbolFamilia;

import java.io.Serializable;

/**
 * Arboles.ArbolFamilia.Nodo genérico para un árbol binario con soporte de serialización.
 * Implementa Serializable para que ObjectOutputStream pueda persistir
 * el árbol completo en disco recorriendo recursivamente todos los nodos enlazados.
 * T también debe ser Serializable si se desea guardar el árbol correctamente.
 */
public class Nodo<T> implements Serializable {
    private Nodo<T> nodoDerecha;   // rama derecha: respuesta "no" en el árbol de decisión
    private Nodo<T> nodoIzquierda; // rama izquierda: respuesta "sí" en el árbol de decisión
    private T dato;                 // pregunta (nodo interno) o resultado final (hoja)

    /**
     * Crea un nodo hoja con el dato indicado. Ambos hijos son null hasta que se enlacen.
     * @param dato pregunta o resultado que almacenará el nodo
     */
    public Nodo (T dato){
        nodoIzquierda = null;
        nodoDerecha = null;
        this.dato = dato;
    }

    /**
     * @param dato nuevo valor del nodo
     */
    public void setDato (T  dato){
        this.dato = dato;
    }

    /**
     * @return valor almacenado en el nodo
     */
    public T getDato (){
        return dato;
    }

    /**
     * @param nodoDerecha nuevo hijo derecho del nodo
     */
    public void setNodoDerecha(Nodo<T> nodoDerecha){
        this.nodoDerecha = nodoDerecha;
    }

    /**
     * @param nodoIzquierda nuevo hijo izquierdo del nodo
     */
    public void setNodoIzquierda(Nodo<T> nodoIzquierda){
        this.nodoIzquierda = nodoIzquierda;
    }

    /**
     * @return hijo derecho del nodo, o null si no tiene
     */
    public Nodo<T> getNodoDerecha(){
        return nodoDerecha;
    }

    /**
     * @return hijo izquierdo del nodo, o null si no tiene
     */
    public Nodo<T> getNodoIzquierda(){
        return nodoIzquierda;
    }
}
