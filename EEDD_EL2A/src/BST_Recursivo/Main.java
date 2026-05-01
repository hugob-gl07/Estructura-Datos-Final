package BST_Recursivo;

import java.util.Random;

public class Main {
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
     * Método auxiliar para imprimir los resultados utilizando solo tu clase Lista.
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
     * Análisis específico para Floats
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
