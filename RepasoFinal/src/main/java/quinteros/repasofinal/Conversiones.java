package quinteros.repasofinal;

import java.util.ArrayList;

/**
 * Clase Conversiones
 *
 * Ejercicios 32 a 40: PASAR datos de una estructura a otra.
 * Este es el corazon del repaso final:
 *
 *      vector  <->  ArrayList  <->  matriz  <->  lista de listas
 *
 * Conceptos que aparecen todo el tiempo:
 *   - int[]          -> vector de enteros de tamaño fijo.
 *   - ArrayList<Integer> -> lista dinamica de enteros.
 *   - int[][]        -> matriz (filas x columnas).
 *   - ArrayList<ArrayList<Integer>> -> matriz hecha con listas.
 *
 * AUTBOXING: Java convierte solo entre int (primitivo) e Integer (objeto).
 *   lista.add(5);        // int -> Integer  (autoboxing)
 *   int n = lista.get(0); // Integer -> int (unboxing)
 *
 * @author Usuario
 */
public class Conversiones {

    private final Consola consola;

    public Conversiones(Consola consola) {
        this.consola = consola;
    }

    /**
     * Metodo de apoyo: muestra un ArrayList<Integer> con su indice.
     */
    private void mostrarLista(ArrayList<Integer> lista, String mensaje) {
        System.out.println(mensaje);
        for (int x = 0; x < lista.size(); x++) {
            System.out.println("  [" + x + "] " + lista.get(x));
        }
        System.out.println("  (total: " + lista.size() + " elementos)");
    }

    /**
     * Metodo de apoyo: carga un vector de enteros por teclado.
     */
    private int[] cargarVector(int cant) {
        int[] vector = new int[cant];
        for (int x = 0; x < cant; x++) {
            vector[x] = consola.traerInt("Elemento " + (x + 1) + ": ");
        }
        return vector;
    }

    /**
     * Metodo de apoyo: carga una matriz de enteros por teclado.
     */
    private int[][] cargarMatriz(int filas, int columnas) {
        int[][] matriz = new int[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                matriz[fila][col] = consola.traerInt(
                        "Valor para la fila " + fila + ", columna " + col + ": ");
            }
        }
        return matriz;
    }

    /**
     * ============ EJERCICIO 32 ============
     * Consigna: pasar un int[] a ArrayList<Integer> y despues
     * volver del ArrayList a un int[].
     *
     * IDA:  recorro el vector y hago lista.add(vector[x]).
     * VUELTA: creo un vector del tamaño de la lista y copio con get(x).
     */
    public void ej32VectorAArrayListYVuelta() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] vector = cargarVector(cant);
        consola.mostrarVector(vector, "\nVector original:");

        // VECTOR -> ARRAYLIST
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x = 0; x < vector.length; x++) {
            lista.add(vector[x]); // autoboxing: int -> Integer
        }
        mostrarLista(lista, "\nConvertido a ArrayList:");

        // ARRAYLIST -> VECTOR
        int[] vuelta = new int[lista.size()];
        for (int x = 0; x < lista.size(); x++) {
            vuelta[x] = lista.get(x); // unboxing: Integer -> int
        }
        consola.mostrarVector(vuelta, "Vuelto a vector:");
    }

    /**
     * ============ EJERCICIO 33 ============
     * Consigna: cargar un ArrayList<Integer> y convertirlo a int[].
     *
     * La cantidad de elementos es lista.size(), no .length.
     */
    public void ej33ArrayListAVector() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> lista = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            lista.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(lista, "\nArrayList cargado:");

        int[] vector = new int[lista.size()];
        for (int x = 0; x < lista.size(); x++) {
            vector[x] = lista.get(x);
        }

        consola.mostrarVector(vector, "Convertido a int[]:");
    }

    /**
     * ============ EJERCICIO 34 ============
     * Consigna: cargar un vector de N elementos y "reformarlo" en una
     * matriz de F x C (la cantidad de elementos tiene que coincidir).
     *
     * Regla: vector.length == filas * columnas.
     * El elemento x del vector va a la fila (x / columnas) y
     * a la columna (x % columnas).
     */
    public void ej34VectorAMatriz() {
        int cant = consola.traerCantidad("Cuantos numeros tiene el vector? ");
        int[] vector = cargarVector(cant);

        int filas = consola.traerCantidad("Cuantas filas queres? ");
        int columnas = consola.traerCantidad("Cuantas columnas queres? ");

        // Validacion: no se puede meter 7 elementos en una matriz de 2x3.
        if (filas * columnas != vector.length) {
            System.out.println("Error: " + filas + " x " + columnas + " = " + (filas * columnas)
                    + " posiciones, pero el vector tiene " + vector.length + ".");
            return;
        }

        int[][] matriz = new int[filas][columnas];
        for (int x = 0; x < vector.length; x++) {
            int fila = x / columnas; // division entera: en que fila cae
            int col = x % columnas;  // resto: en que columna cae
            matriz[fila][col] = vector[x];
        }

        consola.mostrarVector(vector, "\nVector original:");
        consola.mostrarMatriz(matriz, "Reformado en matriz de " + filas + " x " + columnas + ":");
    }

    /**
     * ============ EJERCICIO 35 ============
     * Consigna: pasar una matriz de N x M a un vector (APLANARLA).
     *
     * Se recorre fila por fila y se va guardando en el vector.
     * El vector resultante tiene N * M elementos.
     */
    public void ej35MatrizAVector() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        int[] vector = new int[filas * columnas];
        int posicion = 0;

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                vector[posicion] = matriz[fila][col];
                posicion = posicion + 1; // avanzo en el vector
            }
        }

        consola.mostrarMatriz(matriz, "\nMatriz original:");
        consola.mostrarVector(vector, "Matriz aplanada en vector:");
    }

    /**
     * ============ EJERCICIO 36 ============
     * Consigna: pasar una matriz de N x M a un ArrayList<Integer>.
     *
     * Es igual que aplanar a vector, pero usando add() y sin saber
     * de antemano cuantas posiciones voy a ocupar.
     */
    public void ej36MatrizAArrayList() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        ArrayList<Integer> lista = new ArrayList<>();
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                lista.add(matriz[fila][col]);
            }
        }

        consola.mostrarMatriz(matriz, "\nMatriz original:");
        mostrarLista(lista, "Convertida a ArrayList:");
    }

    /**
     * ============ EJERCICIO 37 ============
     * Consigna: cargar un ArrayList<Integer> y armar una matriz de F x C.
     *
     * La lista aporta los datos; la matriz aporta la forma.
     * El elemento x de la lista va a [x / columnas][x % columnas].
     */
    public void ej37ArrayListAMatriz() {
        int cant = consola.traerCantidad("Cuantos numeros tiene el ArrayList? ");
        ArrayList<Integer> lista = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            lista.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }

        int filas = consola.traerCantidad("Cuantas filas queres? ");
        int columnas = consola.traerCantidad("Cuantas columnas queres? ");

        if (filas * columnas != lista.size()) {
            System.out.println("Error: " + filas + " x " + columnas + " = " + (filas * columnas)
                    + " posiciones, pero la lista tiene " + lista.size() + ".");
            return;
        }

        int[][] matriz = new int[filas][columnas];
        for (int x = 0; x < lista.size(); x++) {
            matriz[x / columnas][x % columnas] = lista.get(x);
        }

        mostrarLista(lista, "\nArrayList original:");
        consola.mostrarMatriz(matriz, "Convertido a matriz de " + filas + " x " + columnas + ":");
    }

    /**
     * ============ EJERCICIO 38 ============
     * Consigna: pasar una matriz int[][] a ArrayList<ArrayList<Integer>>
     * y despues volver a int[][].

     * IDA: cada fila de la matriz se convierte en un ArrayList y se agrega
     *      a la lista grande.
     * VUELTA: las dimensiones salen de lista.size() (filas) y
     *         lista.get(0).size() (columnas).
     */
    public void ej38MatrizYListaDeListas() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        // MATRIZ -> LISTA DE LISTAS
        ArrayList<ArrayList<Integer>> listaDeListas = new ArrayList<>();
        for (int fila = 0; fila < filas; fila++) {
            ArrayList<Integer> filaDeNumeros = new ArrayList<>();
            for (int col = 0; col < columnas; col++) {
                filaDeNumeros.add(matriz[fila][col]);
            }
            listaDeListas.add(filaDeNumeros);
        }

        // LISTA DE LISTAS -> MATRIZ
        int filasNuevas = listaDeListas.size();
        int columnasNuevas = listaDeListas.get(0).size();
        int[][] vuelta = new int[filasNuevas][columnasNuevas];

        for (int fila = 0; fila < filasNuevas; fila++) {
            for (int col = 0; col < columnasNuevas; col++) {
                vuelta[fila][col] = listaDeListas.get(fila).get(col);
            }
        }

        consola.mostrarMatriz(matriz, "\nMatriz original:");
        System.out.println("\nComo lista de listas:");
        for (int fila = 0; fila < listaDeListas.size(); fila++) {
            System.out.println("  " + listaDeListas.get(fila));
        }
        consola.mostrarMatriz(vuelta, "Vuelta a matriz int[][]:");
    }

    /**
     * ============ EJERCICIO 39 ============
     * Consigna:
     *   a) cargar una matriz de N x M,
     *   b) extraer UNA fila y UNA columna elegidas a vectores,
     *   c) armar una matriz nueva a partir de DOS vectores-fila.
     *
     * Extraer fila F:     vector[col] = matriz[F][col]
     * Extraer columna C:  vector[fila] = matriz[fila][C]
     * Armar matriz:       int[][] nueva = { filaA, filaB };
     */
    public void ej39FilaColumnaYArmado() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);
        consola.mostrarMatriz(matriz, "\nMatriz cargada:");

        // Pedir una fila valida (0 a filas-1).
        int filaElegida;
        do {
            filaElegida = consola.traerInt("Que fila queres extraer? (0 a " + (filas - 1) + "): ");
            if (filaElegida < 0 || filaElegida >= filas) {
                System.out.println("Fila invalida.");
            }
        } while (filaElegida < 0 || filaElegida >= filas);

        // Pedir una columna valida (0 a columnas-1).
        int colElegida;
        do {
            colElegida = consola.traerInt("Que columna queres extraer? (0 a " + (columnas - 1) + "): ");
            if (colElegida < 0 || colElegida >= columnas) {
                System.out.println("Columna invalida.");
            }
        } while (colElegida < 0 || colElegida >= columnas);

        // EXTRAER FILA
        int[] fila = new int[columnas];
        for (int col = 0; col < columnas; col++) {
            fila[col] = matriz[filaElegida][col];
        }

        // EXTRAER COLUMNA
        int[] columna = new int[filas];
        for (int f = 0; f < filas; f++) {
            columna[f] = matriz[f][colElegida];
        }

        consola.mostrarVector(fila, "Fila " + filaElegida + " extraida:");
        consola.mostrarVector(columna, "Columna " + colElegida + " extraida:");

        // ARMAR MATRIZ A PARTIR DE DOS VECTORES-FILA
        System.out.println("\nAhora armo una matriz nueva con dos vectores-fila.");
        int[] filaA = new int[columnas];
        int[] filaB = new int[columnas];

        System.out.println("Carga de la fila A:");
        for (int col = 0; col < columnas; col++) {
            filaA[col] = consola.traerInt("A[" + col + "]: ");
        }
        System.out.println("Carga de la fila B:");
        for (int col = 0; col < columnas; col++) {
            filaB[col] = consola.traerInt("B[" + col + "]: ");
        }

        // Cada vector pasa a ser una fila de la matriz nueva.
        int[][] armada = { filaA, filaB };
        consola.mostrarMatriz(armada, "Matriz armada desde los dos vectores:");
    }

    /**
     * ============ EJERCICIO 40 (EXTRA) ============
     * Consigna: hacer el "paseo" completo entre las tres estructuras,
     * pero usando los metodos REUTILIZABLES de la clase Conversor.
     *
     * La idea es que veas que ya no hace falta repetir los bucles de
     * conversion en cada ejercicio: se escriben UNA vez y se llaman.
     *
     *   vector -> ArrayList -> matriz -> vector -> ordenar
     *   matriz -> ArrayList ordenado
     *   matriz -> lista de listas -> matriz
     *   extraer fila / columna y armar una matriz nueva
     */
    public void ej40PaseoConConversor() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int total = filas * columnas;

        // 1) Cargo el vector original (total = filas * columnas).
        int[] vector = cargarVector(total);
        consola.mostrarVector(vector, "\n1) Vector original:");

        // 2) VECTOR -> ARRAYLIST
        ArrayList<Integer> lista = Conversor.vectorAArrayList(vector);
        System.out.println("\n2) Vector -> ArrayList: " + lista);

        // 3) ARRAYLIST -> MATRIZ
        int[][] matriz = Conversor.arrayListAMatriz(lista, filas, columnas);
        consola.mostrarMatriz(matriz, "3) ArrayList -> matriz " + filas + " x " + columnas + ":");

        // 4) MATRIZ -> VECTOR (aplanar)
        int[] aplanado = Conversor.matrizAVector(matriz);
        consola.mostrarVector(aplanado, "4) Matriz -> vector (aplanado):");

        // 5) ORDENAR EL VECTOR de menor a mayor (burbuja reutilizable).
        Conversor.ordenarVectorMenorAMayor(aplanado);
        consola.mostrarVector(aplanado, "5) Vector ordenado de menor a mayor:");

        // 6) MATRIZ -> ARRAYLIST y ordenarlo de mayor a menor.
        //    (Una sola linea: primero convierto y despues ordeno.)
        ArrayList<Integer> ordenadaMayorAMenor =
                Conversor.ordenarListaMayorAMenor(Conversor.matrizAArrayList(matriz));
        System.out.println("\n6) Matriz -> ArrayList ordenado de mayor a menor: " + ordenadaMayorAMenor);

        // 7) MATRIZ -> LISTA DE LISTAS
        ArrayList<ArrayList<Integer>> listaDeListas = Conversor.matrizAListaDeListas(matriz);
        System.out.println("\n7) Matriz -> lista de listas:");
        for (int f = 0; f < listaDeListas.size(); f++) {
            System.out.println("   " + listaDeListas.get(f));
        }

        // 8) LISTA DE LISTAS -> MATRIZ (vuelta)
        int[][] vuelta = Conversor.listaDeListasAMatriz(listaDeListas);
        consola.mostrarMatriz(vuelta, "8) Lista de listas -> matriz:");

        // 9) EXTRAER una fila y una columna.
        consola.mostrarVector(Conversor.filaDeMatriz(matriz, 0), "\n9) Fila 0 extraida:");
        consola.mostrarVector(Conversor.columnaDeMatriz(matriz, 0), "10) Columna 0 extraida:");

        // 10) ARMAR una matriz nueva con dos vectores-fila.
        int[] primeraFila = Conversor.filaDeMatriz(matriz, 0);
        int[] ultimaFila = Conversor.filaDeMatriz(matriz, filas - 1);
        int[][] armada = Conversor.matrizDesdeFilas(primeraFila, ultimaFila);
        consola.mostrarMatriz(armada, "11) Matriz nueva con la primera y la ultima fila:");
    }
}
