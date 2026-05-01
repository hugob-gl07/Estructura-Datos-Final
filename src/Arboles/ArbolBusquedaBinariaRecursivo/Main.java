package Arboles.ArbolBusquedaBinariaRecursivo;
import java.util.Random;

/**
 * Clase de demostración manual para el árbol binario de búsqueda recursivo.
 *
 * <p>Ejecuta cuatro pruebas que ilustran el comportamiento de las subclases
 * {@link ArbolBinarioDeBusquedaEnteros} y {@link ArbolBinarioDeBusquedaFloats}:</p>
 * <ol>
 *   <li><strong>Inserción ordenada</strong>: inserta los enteros del 0 al 128 en
 *       orden ascendente, generando un árbol degenerado (lista enlazada hacia la
 *       derecha), y muestra sus 11 propiedades.</li>
 *   <li><strong>Inserción aleatoria</strong>: baraja los mismos valores con el
 *       algoritmo de Fisher-Yates e inserta el array desordenado, produciendo un
 *       árbol más equilibrado, y vuelve a mostrar sus propiedades.</li>
 *   <li><strong>Subclase de flotantes</strong>: inserta cinco valores decimales y
 *       muestra las 8 propiedades del árbol de tipo {@code float}.</li>
 *   <li><strong>Excepciones y borrado</strong>: demuestra la validación de negativos
 *       mediante {@link IllegalArgumentException} y el funcionamiento del método
 *       {@code remove()}, seguido de una prueba del método {@code clear()}.</li>
 * </ol>
 */
public class Main {
    /**
     * Punto de entrada del programa. Ejecuta las cuatro pruebas de demostración
     * en secuencia, imprimiendo los resultados por la salida estándar.
     *
     * @param args argumentos de línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {

        //Prueba 1 y 2 para la subclase arbol de enteros
        // --- PRUEBA 1: INSERCIÓN ORDENADA (0 a 128) ---
        System.out.println("===========================================");
        System.out.println("   PRUEBA 1: INSERCIÓN ORDENADA");
        System.out.println("===========================================");

        ArbolBinarioDeBusquedaEnteros arbolOrdenado = new ArbolBinarioDeBusquedaEnteros();

        for (int i = 0; i <= 128; i++) {
            arbolOrdenado.add(i);
        }

        analizarArbol(arbolOrdenado, 110);


        // --- PRUEBA 2: INSERCIÓN ALEATORIA (0 a 128) ---
        System.out.println("\n===========================================");
        System.out.println("   PRUEBA 2: INSERCIÓN ALEATORIA");
        System.out.println("===========================================");

        ArbolBinarioDeBusquedaEnteros arbolMezclado = new ArbolBinarioDeBusquedaEnteros();

        // Creamos un array básico para poder desordenar los números manualmente
        Integer[] numeros = new Integer[129];
        for (int i = 0; i <= 128; i++) {
            numeros[i] = i;
        }

        // Algoritmo de desordenación manual (Fisher-Yates) para no usar Collections.shuffle
        Random rnd = new Random();
        for (int i = numeros.length - 1; i > 0; i--) {
            int indiceAleatorio = rnd.nextInt(i + 1);
            int temp = numeros[indiceAleatorio];
            numeros[indiceAleatorio] = numeros[i];
            numeros[i] = temp;
        }

        // Insertamos en el árbol desde el array ya desordenado
        for (int i = 0; i < numeros.length; i++) {
            arbolMezclado.add(numeros[i]);
        }

        analizarArbol(arbolMezclado, 110);

        // --- PRUEBA 3: SUBCLASE FLOATS (NUEVA) ---
        System.out.println("\n===========================================");
        System.out.println("   PRUEBA 3: SUBCLASE ARBOL FLOATS");
        System.out.println("===========================================");

        ArbolBinarioDeBusquedaFloats arbolFloat = new ArbolBinarioDeBusquedaFloats();

        // Insertamos algunos decimales de prueba
        arbolFloat.add(10.5f);
        arbolFloat.add(5.2f);
        arbolFloat.add(15.8f);
        arbolFloat.add(2.1f);
        arbolFloat.add(7.4f);

        analizarArbolFloat(arbolFloat, 7.4f);


        // --- PRUEBA DE EXCEPCIONES Y BORRADO ---
        System.out.println("\n===========================================");
        System.out.println("   PRUEBA DE EXCEPCIONES Y BORRADO");
        System.out.println("===========================================");

        try {
            System.out.println("Intentando añadir el número -10...");
            arbolMezclado.add(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada excepción esperada: " + e.getMessage());
        }

        System.out.println("Borrando el número 110 del árbol aleatorio...");
        arbolMezclado.remove(110);

        ArbolBinarioBusquedaRecursivo.Lista<Integer> caminoDespuesDeBorrar = arbolMezclado.getCamino(110);
        System.out.println("¿Existe el 110 tras borrar? " + !caminoDespuesDeBorrar.isEmpty());

        // --- PRUEBA DEL MÉTODO CLEAR ---
        System.out.println("\n===========================================");
        System.out.println("   PRUEBA DEL MÉTODO CLEAR");
        System.out.println("===========================================");

        System.out.println("Número de nodos antes de clear: " + arbolMezclado.getListaOrdenCentral().size());

        arbolMezclado.clear();

        System.out.println("Número de nodos después de clear: " + arbolMezclado.getListaOrdenCentral().size());
        System.out.println("¿Está el árbol vacío? (Altura = -1): " + (arbolMezclado.getAltura() == -1));
    }

    /**
     * Imprime por consola once propiedades del árbol de enteros recibido.
     *
     * <p>Las propiedades mostradas son, en orden:</p>
     * <ol>
     *   <li>Suma total de todos los nodos.</li>
     *   <li>Comprobación de que la suma es igual en los tres recorridos
     *       (preorden, orden central y postorden).</li>
     *   <li>Los tres recorridos completos.</li>
     *   <li>Descomposición de la suma como subárbol izquierdo + subárbol
     *       derecho + raíz.</li>
     *   <li>Altura del árbol.</li>
     *   <li>Grado del árbol.</li>
     *   <li>Camino desde la raíz hasta {@code valorBuscado}.</li>
     *   <li>Longitud del camino (número de aristas).</li>
     *   <li>Si el árbol es homogéneo.</li>
     *   <li>Si el árbol es completo.</li>
     *   <li>Si el árbol es casi completo.</li>
     * </ol>
     *
     * @param arbol        árbol de enteros sobre el que se calculan las propiedades.
     * @param valorBuscado valor cuyo camino desde la raíz se desea mostrar.
     */
    private static void analizarArbol(ArbolBinarioDeBusquedaEnteros arbol, int valorBuscado) {
        System.out.println("1. Suma total: " + arbol.getSuma());

        // Obtener las listas propias
        ArbolBinarioBusquedaRecursivo.Lista<Integer> preOrden = arbol.getListaPreOrden();
        ArbolBinarioBusquedaRecursivo.Lista<Integer> ordenCentral = arbol.getListaOrdenCentral();
        ArbolBinarioBusquedaRecursivo.Lista<Integer> postOrden = arbol.getListaPostOrden();

        // Verificación de sumas manual (sin streams)
        int sCentral = 0, sPre = 0, sPost = 0;
        for (int i = 0; i < ordenCentral.size(); i++) sCentral += ordenCentral.get(i);
        for (int i = 0; i < preOrden.size(); i++) sPre += preOrden.get(i);
        for (int i = 0; i < postOrden.size(); i++) sPost += postOrden.get(i);

        System.out.println("2. ¿Suma igual en los 3 recorridos?: " + (sCentral == sPre && sPre == sPost));

        // Mostrar recorridos (usa el toString de tu Lista)
        System.out.println("3. Recorrido de las 3 listas");
        System.out.println("PreOrden:      " + preOrden);
        System.out.println("Orden Central: " + ordenCentral);
        System.out.println("PostOrden:     " + postOrden);

        // Verificación de subárboles
        ArbolBinarioDeBusquedaEnteros izq = arbol.getSubArbolIzquierda();
        ArbolBinarioDeBusquedaEnteros der = arbol.getSubArbolDerecha();

        // La raíz es el primer elemento del PreOrden
        int valorRaiz = preOrden.isEmpty() ? 0 : preOrden.get(0);

        System.out.println("4. Suma Sub.Izq (" + izq.getSuma() + ") + Sub.Der (" + der.getSuma() +
                ") + Raíz (" + valorRaiz + ") = " + (izq.getSuma() + der.getSuma() + valorRaiz));

        // Altura, Grado y Camino
        System.out.println("5. Altura del árbol: " + arbol.getAltura());
        System.out.println("6. Grado del árbol: " + arbol.getGrado());

        ArbolBinarioBusquedaRecursivo.Lista<Integer> camino = arbol.getCamino(valorBuscado);
        System.out.println("7. Camino al " + valorBuscado + ": " + camino);
        System.out.println("8. Longitud del camino: " + (camino.isEmpty() ? 0 : camino.size() - 1));

        // Propiedades de forma
        System.out.println("9. ¿Es Homogéneo? : " + arbol.isArbolHomogeneo());
        System.out.println("10. ¿Es Completo?: " + arbol.isArbolCompleto());
        System.out.println("11. ¿Es Casi Completo?: " + arbol.isArbolCasiCompleto());
    }

    /**
     * Imprime por consola ocho propiedades del árbol de flotantes recibido.
     *
     * <p>Las propiedades mostradas son, en orden:</p>
     * <ol>
     *   <li>Suma total de todos los nodos (resultado cast a {@code int}).</li>
     *   <li>Recorrido en preorden.</li>
     *   <li>Recorrido en orden central.</li>
     *   <li>Recorrido en orden central (repetido para verificación visual).</li>
     *   <li>Suma del subárbol izquierdo y del subárbol derecho.</li>
     *   <li>Altura del árbol.</li>
     *   <li>Camino desde la raíz hasta {@code valorBuscado}.</li>
     *   <li>Si el árbol es homogéneo.</li>
     * </ol>
     *
     * @param arbol        árbol de flotantes sobre el que se calculan las propiedades.
     * @param valorBuscado valor cuyo camino desde la raíz se desea mostrar.
     */
    private static void analizarArbolFloat(ArbolBinarioDeBusquedaFloats arbol, float valorBuscado) {
        System.out.println("1. Suma total (cast a int): " + arbol.getSuma());

        ArbolBinarioBusquedaRecursivo.Lista<Float> pre = arbol.getListaPreOrden();
        ArbolBinarioBusquedaRecursivo.Lista<Float> central = arbol.getListaOrdenCentral();
        ArbolBinarioBusquedaRecursivo.Lista<Float> post = arbol.getListaPostOrden();

        System.out.println("2. Recorrido PreOrden: " + pre);
        System.out.println("3. Recorrido Central:  " + central);
        System.out.println("4. Recorrido Central:  " + central);


        ArbolBinarioDeBusquedaFloats izq = arbol.getSubArbolIzquierda();
        ArbolBinarioDeBusquedaFloats der = arbol.getSubArbolDerecha();

        System.out.println("5. Suma Sub.Izq (" + izq.getSuma() + ") + Sub.Der (" + der.getSuma() + ")");
        System.out.println("6. Altura: " + arbol.getAltura());
        System.out.println("7. Camino al " + valorBuscado + ": " + arbol.getCamino(valorBuscado));
        System.out.println("8. ¿Es Homogéneo?: " + arbol.isArbolHomogeneo());
    }
}
