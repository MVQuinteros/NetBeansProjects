package quinteros.repasofinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase Integrador
 *
 * Ejercicios 27 y 28: consignas tipo EXAMEN que combinan todo.
 * Aca no hay una sola estructura: hay que pasear los datos entre
 * vectores, matrices y ArrayList, y usar lo aprendido en los otros bloques.
 *
 * @author Usuario
 */
public class Integrador {

    private final Consola consola;

    public Integrador(Consola consola) {
        this.consola = consola;
    }

    /**
     * ============ EJERCICIO 27 ============
     * Consigna: cargar las notas de N alumnos en M materias.
     *   - Guardar las notas de cada alumno en un ArrayList<Double>.
     *   - Juntar todo en una matriz double[N][M].
     *   - Mostrar el promedio de cada alumno (por fila).
     *   - Mostrar el promedio de cada materia (por columna).
     *   - Mostrar el alumno con mejor promedio general.
     *   - Armar un ranking de promedios de mayor a menor.
     *
     * Este ejercicio usa TODO: ArrayList de listas, matriz, vector,
     * ordenamiento y busqueda del mayor.
     */
    public void ej27AlumnosPorMaterias() {
        int cantAlumnos = consola.traerCantidad("Cantidad de alumnos: ");
        int cantMaterias = consola.traerCantidad("Cantidad de materias: ");

        // 1) Cargo las notas: una lista por alumno, todas dentro de otra lista.
        ArrayList<ArrayList<Double>> notasPorAlumno = new ArrayList<>();
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ArrayList<Double> filaDeNotas = new ArrayList<>();
            System.out.println("\nAlumno " + alumno + ":");
            for (int materia = 0; materia < cantMaterias; materia++) {
                filaDeNotas.add(consola.traerDouble("  Nota materia " + materia + ": "));
            }
            notasPorAlumno.add(filaDeNotas);
        }

        // 2) LISTA DE LISTAS -> MATRIZ double[][]
        double[][] matriz = new double[cantAlumnos][cantMaterias];
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            for (int materia = 0; materia < cantMaterias; materia++) {
                matriz[alumno][materia] = notasPorAlumno.get(alumno).get(materia);
            }
        }
        consola.mostrarMatriz(matriz, "\nMatriz de notas (alumnos x materias):");

        // 3) Promedio por alumno = sumar toda la FILA y dividir por materias.
        double[] promedioAlumno = new double[cantAlumnos];
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            double suma = 0;
            for (int materia = 0; materia < cantMaterias; materia++) {
                suma = suma + matriz[alumno][materia];
            }
            promedioAlumno[alumno] = suma / cantMaterias;
        }

        // 4) Promedio por materia = sumar toda la COLUMNA y dividir por alumnos.
        double[] promedioMateria = new double[cantMaterias];
        for (int materia = 0; materia < cantMaterias; materia++) {
            double suma = 0;
            for (int alumno = 0; alumno < cantAlumnos; alumno++) {
                suma = suma + matriz[alumno][materia];
            }
            promedioMateria[materia] = suma / cantAlumnos;
        }

        // 5) Muestro los promedios.
        System.out.println("\nPromedio por alumno:");
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            System.out.println("  Alumno " + alumno + ": " + promedioAlumno[alumno]);
        }

        System.out.println("\nPromedio por materia:");
        for (int materia = 0; materia < cantMaterias; materia++) {
            System.out.println("  Materia " + materia + ": " + promedioMateria[materia]);
        }

        // 6) Alumno con mejor promedio: suponer el primero y comparar.
        int mejorAlumno = 0;
        for (int alumno = 1; alumno < cantAlumnos; alumno++) {
            if (promedioAlumno[alumno] > promedioAlumno[mejorAlumno]) {
                mejorAlumno = alumno;
            }
        }
        System.out.println("\nMejor promedio: Alumno " + mejorAlumno
                + " con " + promedioAlumno[mejorAlumno]);

        // 7) Ranking: copio el vector a un ArrayList y lo ordeno de mayor a menor.
        //    (Si quisiera conservar el nombre del alumno, habria que ordenar en
        //     paralelo como en el ejercicio 4 de Vectores.)
        ArrayList<Double> ranking = new ArrayList<>();
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ranking.add(promedioAlumno[alumno]);
        }
        Collections.sort(ranking, Comparator.reverseOrder());

        System.out.println("\nRanking de promedios (mayor a menor):");
        for (int x = 0; x < ranking.size(); x++) {
            System.out.println("  " + (x + 1) + "°: " + ranking.get(x));
        }
    }

    /**
     * ============ EJERCICIO 28 ============
     * Consigna (PASE COMPLETO):
     *   1. Cargar un vector de F*C enteros.
     *   2. Pasarlo a un ArrayList<Integer>.
     *   3. Pasarlo a una matriz de F x C.
     *   4. Calcular la suma de cada fila en un vector int[].
     *   5. Pasar ese vector a ArrayList<Integer> y ordenarlo.
     *   6. Buscar un valor en la lista ordenada y mostrar su posicion.
     *
     * Es el mismo dato viajando por TODAS las estructuras.
     */
    public void ej28PaseCompleto() {
        int filas = consola.traerCantidad("Cantidad de filas: ");
        int columnas = consola.traerCantidad("Cantidad de columnas: ");
        int total = filas * columnas;

        // 1) VECTOR
        int[] vector = new int[total];
        System.out.println("\nCarga del vector de " + total + " elementos:");
        for (int x = 0; x < total; x++) {
            vector[x] = consola.traerInt("  Elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(vector, "\n1) Vector original:");

        // 2) VECTOR -> ARRAYLIST
        ArrayList<Integer> lista = new ArrayList<>();
        for (int x = 0; x < vector.length; x++) {
            lista.add(vector[x]);
        }
        System.out.println("\n2) Pasado a ArrayList: " + lista);

        // 3) ARRAYLIST -> MATRIZ
        int[][] matriz = new int[filas][columnas];
        for (int x = 0; x < lista.size(); x++) {
            matriz[x / columnas][x % columnas] = lista.get(x);
        }
        consola.mostrarMatriz(matriz, "3) Pasado a matriz " + filas + " x " + columnas + ":");

        // 4) SUMA DE CADA FILA -> vector
        int[] sumasFilas = new int[filas];
        for (int fila = 0; fila < filas; fila++) {
            int suma = 0;
            for (int col = 0; col < columnas; col++) {
                suma = suma + matriz[fila][col];
            }
            sumasFilas[fila] = suma;
        }
        consola.mostrarVector(sumasFilas, "4) Suma de cada fila (vector):");

        // 5) VECTOR -> ARRAYLIST ORDENADO
        ArrayList<Integer> sumas = new ArrayList<>();
        for (int x = 0; x < sumasFilas.length; x++) {
            sumas.add(sumasFilas[x]);
        }
        Collections.sort(sumas); // de menor a mayor
        System.out.println("\n5) Sumas en ArrayList ordenado: " + sumas);

        // 6) BUSQUEDA en la lista ordenada
        int buscado = consola.traerInt("\nQue suma queres buscar? ");
        int posicion = sumas.indexOf(buscado);
        if (posicion == -1) {
            System.out.println("La suma " + buscado + " no esta en la lista.");
        } else {
            System.out.println("La suma " + buscado + " esta en la posicion " + posicion + ".");
        }
    }
}
