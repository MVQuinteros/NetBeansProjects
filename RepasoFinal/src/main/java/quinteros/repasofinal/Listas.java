package quinteros.repasofinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase Listas
 *
 * Ejercicios 13 a 18: repaso de ArrayList.
 *
 * Diferencia clave con un vector:
 *   - Un vector tiene TAMAÑO FIJO: int[] v = new int[10] (siempre 10).
 *   - Un ArrayList CRECE y DECRECE solo: add(), remove().
 *
 * Metodos importantes:
 *   add(dato)      -> agrega al final
 *   get(indice)    -> lee una posicion (como vector[indice])
 *   set(indice,d)  -> reemplaza una posicion
 *   size()         -> cantidad de elementos (como .length)
 *   remove(indice) -> elimina una posicion
 *   contains(dato) -> true si esta
 *   indexOf(dato)  -> posicion o -1
 *   isEmpty()      -> true si no tiene nada
 *
 * @author Usuario
 */
public class Listas {

    private final Consola consola;

    public Listas(Consola consola) {
        this.consola = consola;
    }

    /**
     * Metodo de apoyo: muestra cualquier ArrayList con su indice.
     * El <?> significa "lista de cualquier tipo" (String, Integer, Double...).
     */
    private void mostrarLista(ArrayList<?> lista, String mensaje) {
        System.out.println(mensaje);
        for (int x = 0; x < lista.size(); x++) {
            System.out.println("  [" + x + "] " + lista.get(x));
        }
        System.out.println("  (total: " + lista.size() + " elementos)");
    }

    /**
     * ============ EJERCICIO 13 ============
     * Consigna: crear un ArrayList de nombres, agregar N nombres,
     * mostrarlos y mostrar la cantidad total de elementos.
     *
     * Practica: add() y size().
     */
    public void ej13ListaDeNombres() {
        int cant = consola.traerCantidad("Cuantos nombres queres agregar? ");
        ArrayList<String> nombres = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
        }

        mostrarLista(nombres, "\nLista de nombres:");

        System.out.println("Cantidad total: " + nombres.size());
        System.out.println("Primer nombre: " + nombres.get(0));
        System.out.println("Ultimo nombre: " + nombres.get(nombres.size() - 1));
    }

    /**
     * ============ EJERCICIO 14 ============
     * Consigna: cargar N notas en un ArrayList<Double> y mostrar
     * el promedio, la nota maxima y la minima.
     *
     * Collections.max() y Collections.min() ya vienen resueltos en Java.
     */
    public void ej14NotasDinamicas() {
        int cant = consola.traerCantidad("Cuantas notas queres cargar? ");
        ArrayList<Double> notas = new ArrayList<>();

        double suma = 0;
        for (int x = 0; x < cant; x++) {
            double nota = consola.traerDouble("Nota " + (x + 1) + ": ");
            notas.add(nota);
            suma = suma + nota;
        }

        mostrarLista(notas, "\nNotas cargadas:");

        System.out.println("Promedio: " + (suma / notas.size()));
        System.out.println("Nota maxima: " + Collections.max(notas));
        System.out.println("Nota minima: " + Collections.min(notas));
    }

    /**
     * ============ EJERCICIO 15 ============
     * Consigna: cargar nombres en un ArrayList y:
     *   - buscar uno con contains() e indexOf(),
     *   - si existe, reemplazarlo con set(),
     *   - eliminar otro con remove(),
     *   - mostrar la lista final.
     */
    public void ej15BuscarReemplazarEliminar() {
        int cant = consola.traerCantidad("Cuantos nombres queres cargar? ");
        ArrayList<String> nombres = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
        }
        mostrarLista(nombres, "\nLista original:");

        String buscado = consola.traerString("Que nombre queres buscar? ");

        // contains() dice SI esta; indexOf() dice DONDE esta (-1 si no esta).
        if (nombres.contains(buscado)) {
            int posicion = nombres.indexOf(buscado);
            System.out.println("'" + buscado + "' esta en la posicion " + posicion + ".");

            String nuevo = consola.traerString("Con que nombre lo queres reemplazar? ");
            nombres.set(posicion, nuevo); // set reemplaza sin mover el resto
            System.out.println("Reemplazado.");
        } else {
            System.out.println("'" + buscado + "' no esta en la lista.");
        }

        String aEliminar = consola.traerString("Que nombre queres eliminar? ");
        // remove(Object) busca por contenido y devuelve true/false.
        if (nombres.remove(aEliminar)) {
            System.out.println("'" + aEliminar + "' eliminado.");
        } else {
            System.out.println("'" + aEliminar + "' no estaba en la lista.");
        }

        mostrarLista(nombres, "\nLista final:");
    }

    /**
     * ============ EJERCICIO 16 ============
     * Consigna: cargar numeros enteros en un ArrayList y eliminar
     * todos los PARES usando removeIf().
     *
     * removeIf recibe una condicion (lambda): n -> n % 2 == 0
     * Se lee: "elimina cada n donde el resto de dividir por 2 sea 0".
     * Es MUCHO mas corto que recorrer con un for y llamar remove().
     */
    public void ej16RemoveIf() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista original:");

        // Elimina todos los pares de una sola vez.
        numeros.removeIf(n -> n % 2 == 0);

        mostrarLista(numeros, "\nLista sin numeros pares:");
    }

    /**
     * ============ EJERCICIO 17 ============
     * Consigna: ordenar un ArrayList de nombres alfabeticamente y
     * un ArrayList de notas de mayor a menor.
     *
     * Collections.sort(lista) ordena de forma natural:
     *   - Strings -> alfabeticamente
     *   - Numeros -> de menor a mayor
     * Con Comparator.reverseOrder() invierto el criterio.
     */
    public void ej17OrdenarListas() {
        int cant = consola.traerCantidad("Cuantos datos queres cargar? ");

        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Double> notas = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
            notas.add(consola.traerDouble("Nota " + (x + 1) + ": "));
        }

        mostrarLista(nombres, "\nNombres sin ordenar:");
        Collections.sort(nombres); // ascendente (A-Z)
        mostrarLista(nombres, "Nombres ordenados A-Z:");

        mostrarLista(notas, "\nNotas sin ordenar:");
        // reverseOrder() invierte el orden natural -> de mayor a menor.
        Collections.sort(notas, Comparator.reverseOrder());
        mostrarLista(notas, "Notas ordenadas de MAYOR a MENOR:");
    }

    /**
     * ============ EJERCICIO 18 ============
     * Consigna: representar una matriz de 3 x 3 con un
     * ArrayList<ArrayList<Integer>> (lista de listas), mostrarla y sumar
     * todos sus elementos.
     *
     * Cada elemento de la lista EXTERNA es una FILA (otra lista).
     * matriz.get(fila).get(columna) es equivalente a matriz[fila][columna].
     */
    public void ej18ListaDeListas() {
        ArrayList<ArrayList<Integer>> matriz = new ArrayList<>();

        // Filas
        for (int fila = 0; fila < 3; fila++) {
            ArrayList<Integer> filaDeNumeros = new ArrayList<>();

            // Columnas
            for (int col = 0; col < 3; col++) {
                filaDeNumeros.add(consola.traerInt(
                        "Valor para la fila " + fila + ", columna " + col + ": "));
            }

            // Agrego la fila completa a la matriz.
            matriz.add(filaDeNumeros);
        }

        System.out.println("\nMatriz como lista de listas:");
        int suma = 0;
        for (int fila = 0; fila < matriz.size(); fila++) {
            for (int col = 0; col < matriz.get(fila).size(); col++) {
                int valor = matriz.get(fila).get(col);
                System.out.print(valor + "\t");
                suma = suma + valor;
            }
            System.out.println();
        }

        System.out.println("Suma de todos los elementos: " + suma);
    }
}
