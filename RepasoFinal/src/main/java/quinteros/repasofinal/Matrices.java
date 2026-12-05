package quinteros.repasofinal;

/**
 * Clase Matrices
 *
 * Ejercicios 7 a 12: repaso de matrices (arrays de dos dimensiones).
 *
 * Recordatorio:
 *   - filas    -> primer indice  matriz[fila][columna]
 *   - columnas -> segundo indice matriz[fila][columna]
 *   - se recorren con DOS bucles: uno para filas (afuera) y otro para columnas (adentro).
 *   - matriz.length       -> cantidad de FILAS
 *   - matriz[0].length    -> cantidad de COLUMNAS
 *
 * @author Usuario
 */
public class Matrices {

    private final Consola consola;

    public Matrices(Consola consola) {
        this.consola = consola;
    }

    /**
     * Metodo de apoyo: crea una matriz del tamaño pedido y la carga por teclado.
     * Lo uso en casi todos los ejercicios para no repetir los dos for.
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
     * ============ EJERCICIO 7 ============
     * Consigna: cargar una matriz de N x M y mostrar:
     *   - la suma de todos sus elementos,
     *   - el promedio.
     *
     * Para recorrer TODA la matriz uso dos for anidados y acumulo en 'suma'.
     */
    public void ej7SumaYPromedio() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        consola.mostrarMatriz(matriz, "\nMatriz cargada:");

        int suma = 0;
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                suma = suma + matriz[fila][col];
            }
        }

        // La cantidad total de elementos es filas * columnas.
        double promedio = (double) suma / (filas * columnas);

        System.out.println("Suma de todos los elementos: " + suma);
        System.out.println("Promedio: " + promedio);
    }

    /**
     * ============ EJERCICIO 8 ============
     * Consigna: cargar una matriz de N x M y mostrar la suma de CADA FILA
     * y la suma de CADA COLUMNA.
     *
     * Para las filas: un acumulador que se reinicia en cada fila.
     * Para las columnas: recorro por columnas (col afuera, fila adentro).
     */
    public void ej8SumaFilasYColumnas() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        consola.mostrarMatriz(matriz, "\nMatriz cargada:");

        // SUMA DE CADA FILA
        System.out.println("\nSuma de cada fila:");
        for (int fila = 0; fila < filas; fila++) {
            int sumaFila = 0; // se reinicia para cada fila
            for (int col = 0; col < columnas; col++) {
                sumaFila = sumaFila + matriz[fila][col];
            }
            System.out.println("  Fila " + fila + ": " + sumaFila);
        }

        // SUMA DE CADA COLUMNA
        System.out.println("\nSuma de cada columna:");
        for (int col = 0; col < columnas; col++) {
            int sumaColumna = 0;
            for (int fila = 0; fila < filas; fila++) {
                sumaColumna = sumaColumna + matriz[fila][col];
            }
            System.out.println("  Columna " + col + ": " + sumaColumna);
        }
    }

    /**
     * ============ EJERCICIO 9 ============
     * Consigna: cargar una matriz cuadrada (N x N) y mostrar
     * solo la DIAGONAL PRINCIPAL y la DIAGONAL SECUNDARIA.
     *
     * Diagonal principal:  matriz[x][x]           (fila == columna)
     * Diagonal secundaria: matriz[x][(n-1) - x]   (arranca arriba a la derecha)
     * Las dos se recorren con UN SOLO bucle.
     */
    public void ej9Diagonales() {
        int n = consola.traerCantidad("Tamaño de la matriz cuadrada (N): ");
        int[][] matriz = cargarMatriz(n, n);

        consola.mostrarMatriz(matriz, "\nMatriz cuadrada:");

        System.out.print("\nDiagonal principal: ");
        for (int x = 0; x < n; x++) {
            System.out.print(matriz[x][x] + " ");
        }
        System.out.println();

        System.out.print("Diagonal secundaria: ");
        for (int x = 0; x < n; x++) {
            System.out.print(matriz[x][(n - 1) - x] + " ");
        }
        System.out.println();
    }

    /**
     * ============ EJERCICIO 10 ============
     * Consigna: cargar una matriz de N x M y mostrar su TRANSPUESTA.
     *
     * Transponer = las filas pasan a ser columnas y viceversa.
     * La nueva matriz es de M x N y se llena asi:
     *   transpuesta[col][fila] = matriz[fila][col]
     */
    public void ej10Transpuesta() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        // Ojo: las dimensiones se invierten.
        int[][] transpuesta = new int[columnas][filas];
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                transpuesta[col][fila] = matriz[fila][col];
            }
        }

        consola.mostrarMatriz(matriz, "\nMatriz original (" + filas + " x " + columnas + "):");
        consola.mostrarMatriz(transpuesta, "Matriz transpuesta (" + columnas + " x " + filas + "):");
    }

    /**
     * ============ EJERCICIO 11 ============
     * Consigna: cargar una matriz de N x M y mostrar el MAYOR y el MENOR
     * elemento, indicando en que fila y columna esta cada uno.
     *
     * Tecnica: suponer que el primero [0][0] es el mayor/menor y recorrer
     * comparando. Cuando encuentro uno mejor, actualizo valor Y posicion.
     */
    public void ej11MayorYMenorConPosicion() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        consola.mostrarMatriz(matriz, "\nMatriz cargada:");

        int mayor = matriz[0][0];
        int filaMayor = 0;
        int colMayor = 0;

        int menor = matriz[0][0];
        int filaMenor = 0;
        int colMenor = 0;

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                if (matriz[fila][col] > mayor) {
                    mayor = matriz[fila][col];
                    filaMayor = fila;
                    colMayor = col;
                }
                if (matriz[fila][col] < menor) {
                    menor = matriz[fila][col];
                    filaMenor = fila;
                    colMenor = col;
                }
            }
        }

        System.out.println("\nMayor: " + mayor + " en fila " + filaMayor + ", columna " + colMayor);
        System.out.println("Menor: " + menor + " en fila " + filaMenor + ", columna " + colMenor);
    }

    /**
     * ============ EJERCICIO 12 ============
     * Consigna: cargar una matriz de N x M y mostrar solo su BORDE:
     * primera fila, ultima fila, primera columna y ultima columna.
     *
     * Primera fila:  matriz[0][col]
     * Ultima fila:   matriz[filas-1][col]
     * Primera col:   matriz[fila][0]
     * Ultima col:    matriz[fila][columnas-1]
     *
     * En las columnas empiezo en fila 1 y termino en filas-2 para no
     * repetir las esquinas que ya mostre con las filas.
     */
    public void ej12Borde() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int[][] matriz = cargarMatriz(filas, columnas);

        consola.mostrarMatriz(matriz, "\nMatriz cargada:");

        System.out.print("\nPrimera fila: ");
        for (int col = 0; col < columnas; col++) {
            System.out.print(matriz[0][col] + " ");
        }
        System.out.println();

        System.out.print("Ultima fila: ");
        for (int col = 0; col < columnas; col++) {
            System.out.print(matriz[filas - 1][col] + " ");
        }
        System.out.println();

        System.out.print("Primera columna: ");
        for (int fila = 0; fila < filas; fila++) {
            System.out.print(matriz[fila][0] + " ");
        }
        System.out.println();

        System.out.print("Ultima columna: ");
        for (int fila = 0; fila < filas; fila++) {
            System.out.print(matriz[fila][columnas - 1] + " ");
        }
        System.out.println();
    }
}
