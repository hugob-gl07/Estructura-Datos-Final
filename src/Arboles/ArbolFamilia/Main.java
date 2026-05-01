package Arboles.ArbolFamilia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

/**
 * Juego de adivinanza basado en árboles de decisión con aprendizaje dinámico.
 * El programa carga el árbol seleccionado desde disco (si existe) o lo crea desde cero,
 * hace preguntas de sí/no hasta identificar el parentesco o país pensado, y persiste
 * el árbol tras cada partida para conservar los nuevos nodos aprendidos.
 *
 * Cuando el programa falla, convierte la hoja incorrecta en un nuevo nodo pregunta
 * y añade dos hojas hijas: la respuesta correcta y el dato antiguo. Así el árbol
 * crece y mejora sus predicciones en partidas futuras.
 */
public class Main {
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        boolean programaEncendido = true;

        while (programaEncendido) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("¿Qué árbol quieres usar?");
            System.out.println("1. Familia");
            System.out.println("2. Paises");
            System.out.println("3. Salir del programa");

            int opcion = teclado.nextInt();
            teclado.nextLine(); // consumir el salto de línea que nextInt() no consume

            Nodo<String> Seleccion = null;
            String archivoUsado = "";

            if (opcion == 1) {
                archivoUsado = "familia.dat";
                Seleccion = cargar(archivoUsado);
                if (Seleccion == null) {
                    Seleccion = ArbolFamilia.crear(); // primera ejecución o archivo corrupto
                }
            } else if (opcion == 2) {
                archivoUsado = "paises.dat";
                Seleccion = cargar(archivoUsado);
                if (Seleccion == null) {
                    Seleccion = ArbolPaises.crear();
                }
            } else if (opcion == 3) {
                programaEncendido = false;
                System.out.println("¡Hasta pronto!");
                continue;
            } else {
                System.out.println("Opción no válida.");
                continue;
            }

            boolean seguirJugando = true;
            while (seguirJugando) {
                jugar(Seleccion);
                guardar(Seleccion, archivoUsado); // guardar después de cada partida para conservar el aprendizaje
                System.out.println("¿Quieres echar otra partida a este mismo juego? (si/no)");
                String r = teclado.nextLine();
                if (r.equalsIgnoreCase("no")) {
                    seguirJugando = false;
                }
            }
        }
    }

    /**
     * Recorre el árbol de decisión recursivamente haciendo preguntas de sí/no al usuario.
     * Si llega a un nodo interno pregunta y desciende por la rama correspondiente.
     * Si llega a una hoja (sin hijos) hace la predicción final; si falla, transforma
     * la hoja en un nuevo nodo pregunta con dos hojas hijas para aprender la respuesta correcta.
     * @param nodoActual nodo del árbol que se está procesando en esta llamada
     */
    public static void jugar(Nodo<String> nodoActual) {
        if(nodoActual.getNodoIzquierda()!= null || nodoActual.getNodoDerecha()!=null){
            // Arboles.ArbolFamilia.Nodo interno: hacer la pregunta y seguir por la rama elegida
            System.out.println(nodoActual.getDato() + " (escribe si o no)");
            String respuesta = teclado.nextLine();
            if(respuesta.equalsIgnoreCase("si")){
                jugar(nodoActual.getNodoIzquierda());
            } else {
                jugar(nodoActual.getNodoDerecha());
            }
        } else {
            // Arboles.ArbolFamilia.Nodo hoja: predicción final
            System.out.println("creo que estas pensando en " + nodoActual.getDato());
            System.out.println("¿He acertado? (si/no)");
            String acierto = teclado.nextLine();
            if(acierto.equalsIgnoreCase("si")){
                System.out.println("GENIAL");
            } else {
                // Aprendizaje: convertir la hoja incorrecta en un nodo pregunta
                System.out.println("Vaya... pues nada ¿En quien pensabas?");
                String respuestacorrecta = teclado.nextLine();
                System.out.println("Escribe una pregunta que sea verdadera para " + respuestacorrecta + " pero falsa para " + nodoActual.getDato());
                String nuevaPregunta = teclado.nextLine();
                String DatoAntiguo = nodoActual.getDato(); // guardar el dato actual antes de sobreescribir el nodo
                nodoActual.setDato(nuevaPregunta);         // el nodo hoja pasa a ser un nodo pregunta
                Nodo<String> nodoNuevo   = new Nodo<>(respuestacorrecta); // rama izquierda (sí): respuesta correcta nueva
                Nodo<String> nodoAntiguo = new Nodo<>(DatoAntiguo);       // rama derecha (no): dato que ya teníamos
                nodoActual.setNodoIzquierda(nodoNuevo);
                nodoActual.setNodoDerecha(nodoAntiguo);
                System.out.println("Perfecto!! aprendi algo nuevo");
            }
        }
    }

    /**
     * Serializa el árbol completo en el fichero indicado.
     * ObjectOutputStream recorre recursivamente todos los nodos enlazados porque Arboles.ArbolFamilia.Nodo
     * implementa Serializable, por lo que toda la estructura se persiste en una sola llamada.
     * @param raiz         nodo raíz del árbol a guardar
     * @param nombreArchivo nombre del fichero de destino
     */
    public static void guardar(Nodo<String> raiz, String nombreArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(raiz);
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Carga el árbol desde el fichero indicado.
     * Devuelve null si el fichero no existe o está corrupto para que main cree el árbol base.
     * @param nombreArchivo nombre del fichero a cargar
     * @return nodo raíz del árbol deserializado, o null si no se puede cargar
     */
    public static Nodo<String> cargar(String nombreArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            return (Nodo<String>) ois.readObject();
        } catch (Exception e) {
            return null; // fichero inexistente o versión incompatible: se usará el árbol base
        }
    }
}
