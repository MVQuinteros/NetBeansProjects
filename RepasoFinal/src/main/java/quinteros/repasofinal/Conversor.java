package quinteros.repasofinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase Conversor
 *
 * Herramientas REUTILIZABLES para el final. Dos objetivos:
 *
 *   1) PASAR datos entre las tres estructuras:
 *          vector (int[])  <->  ArrayList<Integer>  <->  matriz (int[][])
 *          (y tambien lista de listas, filas y columnas sueltas)
 *
 *   2) ORDENAR de menor a mayor / mayor a menor.
 *
 * Todos los metodos son STATIC. Eso significa que NO hace falta crear un
 * objeto: se llaman directamente con el nombre de la clase.
 *
 *      int[] vector = Conversor.matrizAVector(matriz);
 *      Conversor.ordenarVectorMenorAMayor(vector);
 *
 * Regla de oro para no confundirse:
 *      arrays  -> .length
 *      listas  -> .size()
 *
 * @author Usuario
 */
public final class Conversor {

    /**
     * Constructor privado: esta clase es solo un "cajon de herramientas".
     * No tiene sentido hacer new Conversor(); todos sus metodos son static.
     */
    private Conversor() {
    }

    // ==================================================================
    //  VECTOR  <->  ARRAYLIST
    // ==================================================================

    /**
     * int[] -> ArrayList<Integer>
     *
     * Recorro el vector y agrego cada valor a la lista.
     * Java hace AUTBOXING solo: int -> Integer.
     */
    public static ArrayList<Integer> vectorAArrayList(int[] vector) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x = 0; x < vector.length; x++) {
            lista.add(vector[x]);
        }
        return lista;
    }

    /**
     * ArrayList<Integer> -> int[]
     *
     * La cantidad de elementos es lista.size(), NO lista.length.
     * Java hace UNBOXING solo: Integer -> int.
     */
    public static int[] arrayListAVector(ArrayList<Integer> lista) {
        int[] vector = new int[lista.size()];
        for (int x = 0; x < lista.size(); x++) {
            vector[x] = lista.get(x);
        }
        return vector;
    }

    // ==================================================================
    //  VECTOR  <->  MATRIZ
    // ==================================================================

    /**
     * int[] -> int[][]
     *
     * "Reformar" el vector en una matriz de filas x columnas.
     * Requisito: filas * columnas == vector.length.
     *
     * El elemento x del vector cae en:
     *      fila    = x / columnas   (division entera)
     *      columna = x % columnas   (resto)
     */
    public static int[][] vectorAMatriz(int[] vector, int filas, int columnas) {
        if (filas * columnas != vector.length) {
            throw new IllegalArgumentException(
                    "No se puede: " + filas + " x " + columnas + " = " + (filas * columnas)
                    + " posiciones, pero el vector tiene " + vector.length + ".");
        }

        int[][] matriz = new int[filas][columnas];
        for (int x = 0; x < vector.length; x++) {
            matriz[x / columnas][x % columnas] = vector[x];
        }
        return matriz;
    }

    /**
     * int[][] -> int[]
     *
     * "Aplanar" la matriz: recorro fila por fila y guardo todo en un vector.
     * El vector resultante tiene filas * columnas elementos.
     */
    public static int[] matrizAVector(int[][] matriz) {
        if (matriz.length == 0) {
            return new int[0];
        }

        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[] vector = new int[filas * columnas];
        int posicion = 0;

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                vector[posicion] = matriz[fila][col];
                posicion = posicion + 1;
            }
        }
        return vector;
    }

    // ==================================================================
    //  MATRIZ  <->  ARRAYLIST
    // ==================================================================

    /**
     * int[][] -> ArrayList<Integer>
     *
     * Igual que aplanar a vector, pero con add() y sin saber de antemano
     * cuantas posiciones voy a ocupar.
     */
    public static ArrayList<Integer> matrizAArrayList(int[][] matriz) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                lista.add(matriz[fila][col]);
            }
        }
        return lista;
    }

    /**
     * ArrayList<Integer> -> int[][]
     *
     * La lista aporta los datos; las dimensiones aportan la forma.
     * Requisito: filas * columnas == lista.size().
     */
    public static int[][] arrayListAMatriz(ArrayList<Integer> lista, int filas, int columnas) {
        if (filas * columnas != lista.size()) {
            throw new IllegalArgumentException(
                    "No se puede: " + filas + " x " + columnas + " = " + (filas * columnas)
                    + " posiciones, pero la lista tiene " + lista.size() + ".");
        }

        int[][] matriz = new int[filas][columnas];
        for (int x = 0; x < lista.size(); x++) {
            matriz[x / columnas][x % columnas] = lista.get(x);
        }
        return matriz;
    }

    // ==================================================================
    //  MATRIZ  <->  LISTA DE LISTAS
    // ==================================================================

    /**
     * int[][] -> ArrayList<ArrayList<Integer>>
     *
     * Cada FILA de la matriz se convierte en un ArrayList, y esa lista
     * se agrega a la lista grande.
     */
    public static ArrayList<ArrayList<Integer>> matrizAListaDeListas(int[][] matriz) {
        ArrayList<ArrayList<Integer>> listaDeListas = new ArrayList<>();

        for (int fila = 0; fila < matriz.length; fila++) {
            ArrayList<Integer> filaDeNumeros = new ArrayList<>();
            for (int col = 0; col < matriz[fila].length; col++) {
                filaDeNumeros.add(matriz[fila][col]);
            }
            listaDeListas.add(filaDeNumeros);
        }
        return listaDeListas;
    }

    /**
     * ArrayList<ArrayList<Integer>> -> int[][]
     *
     * Las dimensiones salen de la propia lista:
     *      filas    = lista.size()
     *      columnas = lista.get(0).size()
     */
    public static int[][] listaDeListasAMatriz(ArrayList<ArrayList<Integer>> lista) {
        if (lista.isEmpty()) {
            return new int[0][0];
        }

        int filas = lista.size();
        int columnas = lista.get(0).size();
        int[][] matriz = new int[filas][columnas];

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                matriz[fila][col] = lista.get(fila).get(col);
            }
        }
        return matriz;
    }

    // ==================================================================
    //  FILA, COLUMNA Y ARMADO DE MATRIZ
    // ==================================================================

    /**
     * Extrae UNA fila de la matriz como vector.
     *      vector[col] = matriz[fila][col]
     */
    public static int[] filaDeMatriz(int[][] matriz, int fila) {
        int columnas = matriz[fila].length;
        int[] vector = new int[columnas];
        for (int col = 0; col < columnas; col++) {
            vector[col] = matriz[fila][col];
        }
        return vector;
    }

    /**
     * Extrae UNA columna de la matriz como vector.
     *      vector[fila] = matriz[fila][columna]
     */
    public static int[] columnaDeMatriz(int[][] matriz, int columna) {
        int filas = matriz.length;
        int[] vector = new int[filas];
        for (int fila = 0; fila < filas; fila++) {
            vector[fila] = matriz[fila][columna];
        }
        return vector;
    }

    /**
     * Arma una matriz nueva a partir de vectores-fila.
     * Uso: Conversor.matrizDesdeFilas(filaA, filaB);
     * (Los "..." permiten pasar cualquier cantidad de vectores.)
     */
    public static int[][] matrizDesdeFilas(int[]... filas) {
        int[][] matriz = new int[filas.length][];
        for (int f = 0; f < filas.length; f++) {
            matriz[f] = filas[f].clone(); // copia, para no compartir el mismo vector
        }
        return matriz;
    }

    // ==================================================================
    //  ORDENAR
    // ==================================================================

    /**
     * Ordena un vector de enteros de MENOR a MAYOR con el metodo burbuja.
     *
     * OJO: modifica el vector original (no devuelve uno nuevo).
     * El auxiliar es obligatorio para no pisar el valor al intercambiar.
     */
    public static void ordenarVectorMenorAMayor(int[] vector) {
        for (int x = 0; x < vector.length - 1; x++) {
            for (int y = 0; y < vector.length - 1; y++) {
                if (vector[y] > vector[y + 1]) {
                    int aux = vector[y];
                    vector[y] = vector[y + 1];
                    vector[y + 1] = aux;
                }
            }
        }
    }

    /**
     * Ordena un vector de enteros de MAYOR a MENOR con el metodo burbuja.
     * Es igual que el anterior, pero cambiando el ">" por "<".
     */
    public static void ordenarVectorMayorAMenor(int[] vector) {
        for (int x = 0; x < vector.length - 1; x++) {
            for (int y = 0; y < vector.length - 1; y++) {
                if (vector[y] < vector[y + 1]) {
                    int aux = vector[y];
                    vector[y] = vector[y + 1];
                    vector[y + 1] = aux;
                }
            }
        }
    }

    /**
     * Devuelve una COPIA ordenada de la lista, de menor a mayor.
     * La lista original NO se toca.
     *
     * Para ArrayList se usa Collections.sort(), que ya viene resuelto.
     */
    public static ArrayList<Integer> ordenarListaMenorAMayor(ArrayList<Integer> lista) {
        ArrayList<Integer> copia = new ArrayList<>(lista);
        Collections.sort(copia);
        return copia;
    }

    /**
     * Devuelve una COPIA ordenada de la lista, de mayor a menor.
     * La lista original NO se toca.
     */
    public static ArrayList<Integer> ordenarListaMayorAMenor(ArrayList<Integer> lista) {
        ArrayList<Integer> copia = new ArrayList<>(lista);
        Collections.sort(copia, Comparator.reverseOrder());
        return copia;
    }
}
