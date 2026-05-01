package Arboles.ArbolFamilia;

/**
 * Árbol de decisión para adivinar relaciones de parentesco familiar mediante preguntas de sí/no.
 * Los nodos internos contienen preguntas; las hojas contienen el parentesco resultante.
 * La convención es: hijo izquierdo = respuesta "sí", hijo derecho = respuesta "no".
 * El árbol se construye con preguntas como "¿Es hombre?", "¿Ha hecho algo para que tu nazcas?",
 * "¿Es solo una generación mayor a ti?" y "¿Has hecho tu algo para que nazca?" para identificar entre 8 parentescos posibles:
 * Padre, Madre, Abuelo, Abuela, Hijo, Hija, Hermano y Hermana.
 */
public class ArbolFamilia {

    /**
     * Construye y devuelve la raíz del árbol de decisión de parentesco.
     * Si Arboles.ArbolFamilia.Main encuentra un fichero .dat válido en disco carga ese árbol en lugar de llamar a este método.
     * @return nodo raíz del árbol de decisión de parentesco familiar
     */
    public static Nodo<String> crear(){
        // Nodos internos: preguntas de sí/no
        Nodo<String> n0  = new Nodo<>("¿Es hombre?");
        Nodo<String> n1  = new Nodo<>("¿Ha hecho algo para que tu nazcas?");   // rama hombre
        Nodo<String> n11 = new Nodo<>("¿Es solo una generación mayor a ti?");
        Nodo<String> n12 = new Nodo<>("¿Has hecho tu algo para que nazca?");
        Nodo<String> n2  = new Nodo<>("¿Ha hecho algo para que tu nazcas?");   // rama mujer
        Nodo<String> n21 = new Nodo<>("¿Es solo una generación mayor a ti?");
        Nodo<String> n22 = new Nodo<>("¿Has hecho tu algo para que nazca?");

        // Hojas: parentescos resultado
        Nodo<String> r111 = new Nodo<>("Padre");
        Nodo<String> r112 = new Nodo<>("Abuelo");
        Nodo<String> r121 = new Nodo<>("Hijo");
        Nodo<String> r122 = new Nodo<>("Hermano");
        Nodo<String> r211 = new Nodo<>("Madre");
        Nodo<String> r212 = new Nodo<>("Abuela");
        Nodo<String> r221 = new Nodo<>("Hija");
        Nodo<String> r222 = new Nodo<>("Hermana");

        // Enlazar el árbol respetando la convención izquierda=sí / derecha=no
        n0.setNodoIzquierda(n1);    // sí es hombre
        n0.setNodoDerecha(n2);      // no es hombre

        n1.setNodoIzquierda(n11);   // sí participó en el nacimiento
        n1.setNodoDerecha(n12);     // no participó: generación posterior

        n2.setNodoIzquierda(n21);
        n2.setNodoDerecha(n22);

        n11.setNodoDerecha(r111);   // no: solo 1 gen → Padre
        n11.setNodoIzquierda(r112); // sí: más de 1 gen → Abuelo
        n12.setNodoIzquierda(r121); // sí participaste en el nacimiento → Hijo
        n12.setNodoDerecha(r122);   // no → Hermano

        n21.setNodoIzquierda(r211);
        n21.setNodoDerecha(r212);
        n22.setNodoIzquierda(r221);
        n22.setNodoDerecha(r222);

        return n0; // la raíz del árbol completo
    }
}
