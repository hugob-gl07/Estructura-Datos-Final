package Arboles.ArbolFamilia;

/**
 * Árbol de decisión para adivinar países mediante preguntas geográficas de sí/no.
 * Usa el Meridiano de Greenwich y el ecuador como divisores principales del mundo,
 * refinando después por continente o tamaño para identificar entre 8 países posibles.
 * La convención es: hijo izquierdo = respuesta "sí", hijo derecho = respuesta "no".
 *
 * Países identificables: Estados Unidos, España, Brasil, Perú, Alemania, China,
 * Nueva Zelanda y Madagascar.
 */
public class ArbolPaises {

    /**
     * Construye y devuelve la raíz del árbol de decisión geográfico.
     * Si Arboles.ArbolFamilia.Main encuentra un fichero .dat válido en disco carga ese árbol en lugar de llamar a este método.
     * @return nodo raíz del árbol de decisión de países
     */
    public static Nodo<String> crear(){
        // Nodos internos: preguntas geográficas
        Nodo<String> n0  = new Nodo<>("¿Esta a la izquierda del Meridiano de Greenwich?");
        Nodo<String> n1  = new Nodo<>("¿Esta por encima del ecuador del lado elegido?");   // lado oeste
        Nodo<String> n11 = new Nodo<>("¿Esta en America del Norte?");
        Nodo<String> n12 = new Nodo<>("¿El pais elegido es grande (tamaño) comparado con los que tiene al rededor?");
        Nodo<String> n2  = new Nodo<>("¿Esta por encima del ecuador del lado elegido?");   // lado este
        Nodo<String> n21 = new Nodo<>("¿Tu pais esta en Europa?");
        Nodo<String> n22 = new Nodo<>("¿Tu pais esta en Oceania?");

        // Hojas: países resultado
        Nodo<String> r111 = new Nodo<>("Estados Unidos");
        Nodo<String> r112 = new Nodo<>("España");         // oeste de Greenwich, norte, no América del Norte
        Nodo<String> r121 = new Nodo<>("Brasil");
        Nodo<String> r122 = new Nodo<>("Peru");
        Nodo<String> r211 = new Nodo<>("Alemania");
        Nodo<String> r212 = new Nodo<>("China");
        Nodo<String> r221 = new Nodo<>("Nueva Zelanda");
        Nodo<String> r222 = new Nodo<>("Madagascar");

        // Enlazar el árbol respetando la convención izquierda=sí / derecha=no
        n0.setNodoIzquierda(n1);    // sí: al oeste de Greenwich
        n0.setNodoDerecha(n2);      // no: al este de Greenwich

        n1.setNodoIzquierda(n11);   // sí: hemisferio norte oeste
        n1.setNodoDerecha(n12);     // no: hemisferio sur oeste (Sudamérica)

        n2.setNodoIzquierda(n21);   // sí: hemisferio norte este
        n2.setNodoDerecha(n22);     // no: hemisferio sur este

        n11.setNodoDerecha(r111);   // sí América del Norte → Estados Unidos
        n11.setNodoIzquierda(r112); // no América del Norte pero norte-oeste → España
        n12.setNodoIzquierda(r121); // sí es grande → Brasil
        n12.setNodoDerecha(r122);   // no es grande → Perú

        n21.setNodoIzquierda(r211); // sí Europa → Alemania
        n21.setNodoDerecha(r212);   // no Europa, este-norte → China
        n22.setNodoIzquierda(r221); // sí Oceanía → Nueva Zelanda
        n22.setNodoDerecha(r222);   // no Oceanía, sur-este → Madagascar

        return n0;
    }
}
