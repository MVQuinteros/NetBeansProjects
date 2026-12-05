package quinteros.repasofinal;

import java.util.Scanner;

/**
 * Clase Consola
 *
 * Herramientas de entrada y salida compartidas por TODOS los ejercicios.
 *
 * ¿Por que una sola clase?
 *   - Hay UN solo Scanner para todo el programa. Si cada clase creara su propio
 *     Scanner(System.in), se pelearían por el mismo teclado y aparecerían bugs
 *     raros al mezclar nextInt() con nextLine().
 *   - Los metodos de apoyo (traerInt, traerDouble, mostrarVector, etc.) se
 *     escriben una sola vez y se reutilizan en todos los ejercicios.
 *
 * @author Usuario
 */
public class Consola {

    private final Scanner teclado = new Scanner(System.in);

    /**
     * Pide un numero entero por teclado.
     * Si el usuario escribe algo que no es un entero, avisa y vuelve a pedir.
     */
    public int traerInt(String mensaje) {
        System.out.print(mensaje);

        // hasNextInt() mira el proximo dato SIN consumirlo.
        // Mientras no sea un entero, lo descarto con next() y vuelvo a preguntar.
        while (!teclado.hasNextInt()) {
            teclado.next();
            System.out.print("Error: ingresa un numero entero. " + mensaje);
        }

        int valor = teclado.nextInt();
        // nextInt() deja el Enter "colgado" en el buffer. Lo limpio con nextLine()
        // para que el proximo nextLine() no devuelva vacio.
        teclado.nextLine();
        return valor;
    }

    /**
     * Pide una cantidad o dimension que obligatoriamente tiene que ser > 0.
     * Evita divisiones por cero y vectores/matrices de tamaño invalido.
     */
    public int traerCantidad(String mensaje) {
        int valor;
        do {
            valor = traerInt(mensaje);
            if (valor <= 0) {
                System.out.println("Error: el valor debe ser mayor a 0.");
            }
        } while (valor <= 0);
        return valor;
    }

    /**
     * Pide un numero decimal (double) por teclado.
     * Acepta coma o punto: "7,5" y "7.5" valen lo mismo.
     */
    public double traerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String ingreso = teclado.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(ingreso);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingresa un numero (podes usar coma o punto).");
            }
        }
    }

    /**
     * Pide un texto por teclado (puede tener espacios).
     */
    public String traerString(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine();
    }

    /**
     * Muestra un vector de enteros con su indice.
     * Ejemplo:  [0] 10
     */
    public void mostrarVector(int[] vector, String mensaje) {
        System.out.println(mensaje);
        for (int x = 0; x < vector.length; x++) {
            System.out.println("  [" + x + "] " + vector[x]);
        }
    }

    /**
     * Muestra un vector de decimales con su indice.
     */
    public void mostrarVector(double[] vector, String mensaje) {
        System.out.println(mensaje);
        for (int x = 0; x < vector.length; x++) {
            System.out.println("  [" + x + "] " + vector[x]);
        }
    }

    /**
     * Muestra una matriz de enteros como una tabla.
     * Uso matriz.length para las filas y matriz[0].length para las columnas.
     */
    public void mostrarMatriz(int[][] matriz, String mensaje) {
        System.out.println(mensaje);
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                System.out.print(matriz[fila][col] + "\t");
            }
            System.out.println(); // salto de linea al terminar cada fila
        }
    }

    /**
     * Muestra una matriz de decimales como una tabla.
     */
    public void mostrarMatriz(double[][] matriz, String mensaje) {
        System.out.println(mensaje);
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                System.out.print(matriz[fila][col] + "\t");
            }
            System.out.println();
        }
    }
}
