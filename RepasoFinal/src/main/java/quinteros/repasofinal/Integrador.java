package quinteros.repasofinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase Integrador
 *
 * Ejercicios 41, 42 y 43: consignas tipo EXAMEN que combinan todo.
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
     * ============ EJERCICIO 41 ============
     * Consigna: cargar las notas de N alumnos en M materias.
     *   - Guardar las notas de cada alumno en un ArrayList<Float>.
     *   - Juntar todo en una matriz float[N][M].
     *   - Mostrar el promedio de cada alumno (por fila).
     *   - Mostrar el promedio de cada materia (por columna).
     *   - Mostrar el alumno con mejor promedio general.
     *   - Armar un ranking de promedios de mayor a menor.
     *
     * Este ejercicio usa TODO: ArrayList de listas, matriz, vector,
     * ordenamiento y busqueda del mayor.
     *
     * VERSION EXTRA: usa ArrayList<ArrayList<Float>> y
     * Comparator.reverseOrder(), que NO estan en el PDF basico de listas.
     * La version 42 hace lo mismo usando solo lo visto.
     */
    public void ej41AlumnosPorMateriasConListaDeListas() {
        int cantAlumnos = consola.traerCantidad("Cantidad de alumnos: ");
        int cantMaterias = consola.traerCantidad("Cantidad de materias: ");

        // 1) Cargo las notas: una lista por alumno, todas dentro de otra lista.
        ArrayList<ArrayList<Float>> notasPorAlumno = new ArrayList<>();
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ArrayList<Float> filaDeNotas = new ArrayList<>();
            System.out.println("\nAlumno " + alumno + ":");
            for (int materia = 0; materia < cantMaterias; materia++) {
                filaDeNotas.add(consola.traerFloat("  Nota materia " + materia + ": "));
            }
            notasPorAlumno.add(filaDeNotas);
        }

        // 2) LISTA DE LISTAS -> MATRIZ float[][]
        float[][] matriz = new float[cantAlumnos][cantMaterias];
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            for (int materia = 0; materia < cantMaterias; materia++) {
                matriz[alumno][materia] = notasPorAlumno.get(alumno).get(materia);
            }
        }
        consola.mostrarMatriz(matriz, "\nMatriz de notas (alumnos x materias):");

        // 3) Promedio por alumno = sumar toda la FILA y dividir por materias.
        float[] promedioAlumno = new float[cantAlumnos];
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            float suma = 0;
            for (int materia = 0; materia < cantMaterias; materia++) {
                suma = suma + matriz[alumno][materia];
            }
            promedioAlumno[alumno] = suma / cantMaterias;
        }

        // 4) Promedio por materia = sumar toda la COLUMNA y dividir por alumnos.
        float[] promedioMateria = new float[cantMaterias];
        for (int materia = 0; materia < cantMaterias; materia++) {
            float suma = 0;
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
        ArrayList<Float> ranking = new ArrayList<>();
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ranking.add(promedioAlumno[alumno]);
        }
        Collections.sort(ranking, Comparator.reverseOrder());

        System.out.println("\nRanking de promedios (mayor a menor):");
        for (int x = 0; x < ranking.size(); x++) {
            System.out.println("  " + (x + 1) + ") " + ranking.get(x));
        }
    }

    /**
     * ============ EJERCICIO 42 ============
     * Consigna: misma idea que el ejercicio 41, pero usando SOLO lo visto:
     *   - ArrayList<Float> para las notas de cada alumno,
     *   - matriz float[][] para guardar los datos,
     *   - vectores para los promedios,
     *   - ArrayList<Float> para el ranking.
     *
     * No usa ArrayList<ArrayList<...>> ni Comparator.reverseOrder().
     * Para mostrar el ranking de mayor a menor, ordena de menor a mayor
     * con Collections.sort() y despues lo recorre al reves con get()/size().
     */
    public void ej42AlumnosPorMateriasSoloVisto() {
        int cantAlumnos = consola.traerCantidad("Cantidad de alumnos: ");
        int cantMaterias = consola.traerCantidad("Cantidad de materias: ");

        float[][] matriz = new float[cantAlumnos][cantMaterias];

        // 1) Cargo cada alumno en un ArrayList<Float> y paso sus notas a la matriz.
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ArrayList<Float> filaDeNotas = new ArrayList<>();
            System.out.println("\nAlumno " + alumno + ":");

            for (int materia = 0; materia < cantMaterias; materia++) {
                filaDeNotas.add(consola.traerFloat("  Nota materia " + materia + ": "));
            }

            for (int materia = 0; materia < filaDeNotas.size(); materia++) {
                matriz[alumno][materia] = filaDeNotas.get(materia);
            }
        }
        consola.mostrarMatriz(matriz, "\nMatriz de notas (alumnos x materias):");

        // 2) Promedio por alumno = sumar toda la FILA y dividir por materias.
        float[] promedioAlumno = new float[cantAlumnos];
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            float suma = 0;
            for (int materia = 0; materia < cantMaterias; materia++) {
                suma = suma + matriz[alumno][materia];
            }
            promedioAlumno[alumno] = suma / cantMaterias;
        }

        // 3) Promedio por materia = sumar toda la COLUMNA y dividir por alumnos.
        float[] promedioMateria = new float[cantMaterias];
        for (int materia = 0; materia < cantMaterias; materia++) {
            float suma = 0;
            for (int alumno = 0; alumno < cantAlumnos; alumno++) {
                suma = suma + matriz[alumno][materia];
            }
            promedioMateria[materia] = suma / cantAlumnos;
        }

        // 4) Muestro los promedios.
        System.out.println("\nPromedio por alumno:");
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            System.out.println("  Alumno " + alumno + ": " + promedioAlumno[alumno]);
        }

        System.out.println("\nPromedio por materia:");
        for (int materia = 0; materia < cantMaterias; materia++) {
            System.out.println("  Materia " + materia + ": " + promedioMateria[materia]);
        }

        // 5) Alumno con mejor promedio: suponer el primero y comparar.
        int mejorAlumno = 0;
        for (int alumno = 1; alumno < cantAlumnos; alumno++) {
            if (promedioAlumno[alumno] > promedioAlumno[mejorAlumno]) {
                mejorAlumno = alumno;
            }
        }
        System.out.println("\nMejor promedio: Alumno " + mejorAlumno
                + " con " + promedioAlumno[mejorAlumno]);

        // 6) Ranking en ArrayList. Collections.sort() ordena de menor a mayor.
        ArrayList<Float> ranking = new ArrayList<>();
        for (int alumno = 0; alumno < cantAlumnos; alumno++) {
            ranking.add(promedioAlumno[alumno]);
        }
        Collections.sort(ranking);

        // 7) Para mostrar de mayor a menor, recorro la lista al reves.
        System.out.println("\nRanking de promedios (mayor a menor):");
        for (int x = ranking.size() - 1; x >= 0; x--) {
            System.out.println("  " + (ranking.size() - x) + ") " + ranking.get(x));
        }
    }

    /**
     * ============ EJERCICIO 43 ============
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
    public void ej43PaseCompleto() {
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
