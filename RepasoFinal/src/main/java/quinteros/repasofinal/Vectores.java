package quinteros.repasofinal;

/**
 * Clase Vectores
 *
 * Ejercicios 1 a 6: repaso de vectores (arrays de una dimension).
 *
 * Recordatorio:
 *   - Un vector es una lista de elementos del MISMO tipo.
 *   - Se accede con un indice que empieza en 0: vector[0], vector[1]...
 *   - Se recorre con UN solo bucle for.
 *   - La cantidad de elementos es vector.length.
 *
 * Cada metodo es un ejercicio independiente y se llama desde Menu.
 *
 * @author Usuario
 */
public class Vectores {

    private final Consola consola;

    public Vectores(Consola consola) {
        this.consola = consola;
    }

    /**
     * ============ EJERCICIO 1 ============
     * Consigna: cargar N numeros enteros y mostrar:
     *   a) el vector completo,
     *   b) el promedio,
     *   c) cuantos elementos son mayores al promedio.
     *
     * Idea: primero necesito la SUMA de todos para poder calcular el promedio.
     * Despues hago un SEGUNDO recorrido contando los que superan ese promedio.
     * (No se puede contar en el mismo recorrido porque el promedio todavia no existe.)
     */
    public void ej1PromedioYMayores() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] numeros = new int[cant];

        // CARGA: pido un numero por cada posicion del vector.
        for (int x = 0; x < cant; x++) {
            numeros[x] = consola.traerInt("Ingresa el elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(numeros, "\nVector cargado:");

        // SUMA: recorro el vector acumulando en una variable.
        int suma = 0;
        for (int x = 0; x < cant; x++) {
            suma = suma + numeros[x];
        }

        // El promedio es double para no perder los decimales.
        // Convierto 'suma' a double antes de dividir.
        double promedio = (double) suma / cant;
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);

        // SEGUNDO recorrido: ahora si puedo comparar contra el promedio.
        int mayores = 0;
        for (int x = 0; x < cant; x++) {
            if (numeros[x] > promedio) {
                mayores = mayores + 1;
            }
        }
        System.out.println("Cantidad de elementos mayores al promedio: " + mayores);
    }

    /**
     * ============ EJERCICIO 2 ============
     * Consigna: cargar N numeros y mostrarlos INVERTIDOS
     * (el primero pasa al ultimo y viceversa).
     *
     * Truco: se recorre SOLO HASTA LA MITAD e se intercambia
     * vector[x] con vector[cant-1-x].
     * Si recorriera todo, volveria a invertir lo ya invertido.
     */
    public void ej2InvertirVector() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] numeros = new int[cant];

        for (int x = 0; x < cant; x++) {
            numeros[x] = consola.traerInt("Ingresa el elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(numeros, "\nVector original:");

        // INTERCAMBIO: necesito un auxiliar para no pisar el valor.
        for (int x = 0; x < (cant / 2); x++) {
            int aux = numeros[x];
            numeros[x] = numeros[cant - 1 - x];
            numeros[cant - 1 - x] = aux;
        }
        consola.mostrarVector(numeros, "Vector invertido:");
    }

    /**
     * ============ EJERCICIO 3 ============
     * Consigna: cargar N numeros y ordenarlos de MENOR a MAYOR
     * y despues de MAYOR a MENOR (metodo burbuja).
     *
     * El burbuja compara pares consecutivos:
     *   - si estan en el orden equivocado, los intercambia.
     *   - se repite varias pasadas hasta que todo queda ordenado.
     */
    public void ej3BurbujaAmbosSentidos() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] numeros = new int[cant];

        for (int x = 0; x < cant; x++) {
            numeros[x] = consola.traerInt("Ingresa el elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(numeros, "\nVector original:");

        // ORDEN ASCENDENTE: si el de la izquierda es MAYOR, se intercambian.
        for (int pasada = 0; pasada < (cant - 1); pasada++) {
            for (int x = 0; x < (cant - 1); x++) {
                if (numeros[x] > numeros[x + 1]) {
                    int aux = numeros[x];
                    numeros[x] = numeros[x + 1];
                    numeros[x + 1] = aux;
                }
            }
        }
        consola.mostrarVector(numeros, "Vector ordenado de MENOR a MAYOR:");

        // ORDEN DESCENDENTE: cambia solo la condicion (> pasa a <).
        for (int pasada = 0; pasada < (cant - 1); pasada++) {
            for (int x = 0; x < (cant - 1); x++) {
                if (numeros[x] < numeros[x + 1]) {
                    int aux = numeros[x];
                    numeros[x] = numeros[x + 1];
                    numeros[x + 1] = aux;
                }
            }
        }
        consola.mostrarVector(numeros, "Vector ordenado de MAYOR a MENOR:");
    }

    /**
     * ============ EJERCICIO 4 ============
     * Consigna: cargar nombres y notas de N alumnos (vectores PARALELOS)
     * y mostrar:
     *   - el promedio de notas,
     *   - el nombre del alumno con la nota mas alta,
     *   - la nota mas baja.
     *
     * Vectores paralelos: el indice x representa al MISMO alumno en los
     * dos vectores. nombres[x] y notas[x] siempre van juntos.
     */
    public void ej4NombresNotasParalelos() {
        int cant = consola.traerCantidad("Cuantos alumnos queres cargar? ");
        String[] nombres = new String[cant];
        double[] notas = new double[cant];

        for (int x = 0; x < cant; x++) {
            nombres[x] = consola.traerString("Nombre del alumno " + (x + 1) + ": ");
            notas[x] = consola.traerDouble("Nota de " + nombres[x] + ": ");
        }

        // Muestro los vectores paralelos juntos.
        System.out.println("\nAlumnos cargados:");
        for (int x = 0; x < cant; x++) {
            System.out.println("  " + nombres[x] + " -> " + notas[x]);
        }

        // Promedio + busqueda del mayor y del menor en UNA pasada.
        double suma = 0;
        double mayor = notas[0];
        double menor = notas[0];
        int posMayor = 0;

        for (int x = 0; x < cant; x++) {
            suma = suma + notas[x];
            if (notas[x] > mayor) {
                mayor = notas[x];
                posMayor = x;
            }
            if (notas[x] < menor) {
                menor = notas[x];
            }
        }

        System.out.println("\nPromedio de notas: " + (suma / cant));
        System.out.println("Mejor alumno: " + nombres[posMayor] + " con " + mayor);
        System.out.println("Nota mas baja: " + menor);
    }

    /**
     * ============ EJERCICIO 5 ============
     * Consigna: cargar N numeros, pedir un numero a buscar y mostrar
     * en que posicion esta (o -1 si no existe) y cuantas veces aparece.
     *
     * Busqueda LINEAL: recorro todo el vector comparando con el buscado.
     * Guardo la PRIMERA posicion encontrada en -1 si nunca aparece.
     */
    public void ej5BuscarNumero() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] numeros = new int[cant];

        for (int x = 0; x < cant; x++) {
            numeros[x] = consola.traerInt("Ingresa el elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(numeros, "\nVector cargado:");

        int buscado = consola.traerInt("Que numero queres buscar? ");

        int primeraPosicion = -1;
        int apariciones = 0;

        for (int x = 0; x < cant; x++) {
            if (numeros[x] == buscado) {
                if (primeraPosicion == -1) {
                    primeraPosicion = x; // guardo la primera vez que aparece
                }
                apariciones = apariciones + 1;
            }
        }

        if (primeraPosicion == -1) {
            System.out.println("El numero " + buscado + " NO esta en el vector.");
        } else {
            System.out.println("El numero " + buscado + " esta en la posicion " + primeraPosicion + ".");
            System.out.println("Aparece " + apariciones + " vez/veces.");
        }
    }

    /**
     * ============ EJERCICIO 6 ============
     * Consigna: cargar N numeros y armar un NUEVO vector solo con los
     * valores UNICOS (sin repetir), indicando cuantos quedaron.
     *
     * Estrategia:
     *   - recorro el vector original.
     *   - para cada numero, reviso si YA esta en el vector de unicos.
     *   - si no esta, lo agrego y aumento el contador.
     * Este "contador de elementos usados" es la antesala de ArrayList.
     */
    public void ej6ValoresUnicos() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        int[] numeros = new int[cant];

        for (int x = 0; x < cant; x++) {
            numeros[x] = consola.traerInt("Ingresa el elemento " + (x + 1) + ": ");
        }
        consola.mostrarVector(numeros, "\nVector original:");

        int[] unicos = new int[cant]; // pesimo caso: todos distintos
        int cantUnicos = 0;           // cuantas posiciones de 'unicos' estan usadas

        for (int x = 0; x < cant; x++) {
            boolean repetido = false;

            // Solo comparo contra las posiciones que ya tienen datos validos.
            for (int y = 0; y < cantUnicos; y++) {
                if (unicos[y] == numeros[x]) {
                    repetido = true;
                }
            }

            if (!repetido) {
                unicos[cantUnicos] = numeros[x];
                cantUnicos = cantUnicos + 1;
            }
        }

        // Recorto el vector al tamaño real para no mostrar ceros de mas.
        int[] resultado = new int[cantUnicos];
        for (int x = 0; x < cantUnicos; x++) {
            resultado[x] = unicos[x];
        }

        consola.mostrarVector(resultado, "Vector sin repetidos:");
        System.out.println("Quedaron " + cantUnicos + " valores unicos.");
    }
}
