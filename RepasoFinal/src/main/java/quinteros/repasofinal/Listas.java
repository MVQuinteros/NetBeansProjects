package quinteros.repasofinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Clase Listas
 *
 * Ejercicios 13 a 29: repaso de ArrayList segun el PDF "Ejercicios con listas".
 * Ejercicios 30 y 31: extras que NO estan en el PDF (removeIf y lista de listas).
 *
 * Diferencia clave con un vector:
 *   - Un vector tiene TAMANO FIJO: int[] v = new int[10] (siempre 10).
 *   - Un ArrayList CRECE y DECRECE solo: add(), remove().
 *
 * Metodos importantes:
 *   add(dato)         -> agrega al final
 *   add(indice, dato) -> inserta en una posicion (desplaza el resto)
 *   get(indice)       -> lee una posicion (como vector[indice])
 *   set(indice, dato) -> reemplaza una posicion
 *   size()            -> cantidad de elementos (como .length)
 *   remove(indice)    -> elimina una posicion
 *   remove(objeto)    -> elimina por contenido
 *   contains(dato)    -> true si esta
 *   indexOf(dato)     -> posicion o -1
 *   isEmpty()         -> true si no tiene nada
 *   sort(...)         -> ordena la lista
 *   addAll(lista)     -> agrega todos los elementos de otra lista
 *   clear()           -> vacia la lista
 *   subList(desde, hasta) -> devuelve un rango (hasta no incluido)
 *
 * @author Usuario
 */
public class Listas {

    private final Consola consola;

    public Listas(Consola consola) {
        this.consola = consola;
    }

    /**
     * Metodo de apoyo: muestra cualquier lista con su indice.
     * El <?> significa "lista de cualquier tipo" (String, Integer, Float...).
     * Tambien sirve para subList(), que devuelve un List y no un ArrayList.
     */
    private void mostrarLista(List<?> lista, String mensaje) {
        System.out.println(mensaje);
        for (int x = 0; x < lista.size(); x++) {
            System.out.println("  [" + x + "] " + lista.get(x));
        }
        System.out.println("  (total: " + lista.size() + " elementos)");
    }

    /**
     * Metodo de apoyo: pide un indice y no deja seguir hasta que este
     * dentro del rango [minimo, maximo]. Evita el error clasico de
     * salirse del tamanio de la lista.
     */
    private int pedirIndice(String mensaje, int minimo, int maximo) {
        int indice;
        do {
            indice = consola.traerInt(mensaje);
            if (indice < minimo || indice > maximo) {
                System.out.println("Error: el indice debe estar entre "
                        + minimo + " y " + maximo + ".");
            }
        } while (indice < minimo || indice > maximo);
        return indice;
    }

    /**
     * ============ EJERCICIO 13 ============
     * Consigna: crear un ArrayList de nombres, agregar nombres,
     * mostrarlos y mostrar la cantidad total de elementos.
     * (El PDF pide 5 nombres; aca se usa una cantidad N configurable.)
     *
     * Practica: add(), size() y get().
     */
    public void ej13ListaDeNombres() {
        int cant = consola.traerCantidad("Cuantos nombres queres agregar? (el PDF pide 5): ");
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
     * Consigna: crear una lista de numeros enteros, solicitar un indice
     * y mostrar el elemento que ocupa esa posicion. Validar que exista.
     * (El PDF pide 10 numeros; aca se usa una cantidad N configurable.)
     *
     * Practica: get(), size() e isEmpty().
     */
    public void ej14ConsultaPorPosicion() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? (el PDF pide 10): ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista cargada:");

        // isEmpty() sirve para no intentar leer una lista vacia.
        if (numeros.isEmpty()) {
            System.out.println("La lista esta vacia: no hay posiciones para consultar.");
            return;
        }

        int indice = pedirIndice("Que indice queres consultar? (0 a "
                + (numeros.size() - 1) + "): ", 0, numeros.size() - 1);

        System.out.println("El elemento en la posicion " + indice
                + " es: " + numeros.get(indice));
    }

    /**
     * ============ EJERCICIO 15 ============
     * Consigna: crear una lista de ciudades, solicitar una posicion y
     * un nuevo nombre, y reemplazar el elemento correspondiente.
     * (El PDF pide 6 ciudades; aca se usa una cantidad N configurable.)
     *
     * Practica: set() y get().
     */
    public void ej15ModificarElemento() {
        int cant = consola.traerCantidad("Cuantas ciudades queres cargar? (el PDF pide 6): ");
        ArrayList<String> ciudades = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            ciudades.add(consola.traerString("Ciudad " + (x + 1) + ": "));
        }
        mostrarLista(ciudades, "\nLista de ciudades:");

        int posicion = pedirIndice("Que posicion queres modificar? (0 a "
                + (ciudades.size() - 1) + "): ", 0, ciudades.size() - 1);

        // get() muestra lo que habia antes de reemplazar.
        System.out.println("Ciudad actual en [" + posicion + "]: " + ciudades.get(posicion));

        String nueva = consola.traerString("Nuevo nombre de la ciudad: ");
        ciudades.set(posicion, nueva); // set reemplaza sin mover el resto

        mostrarLista(ciudades, "\nLista actualizada:");
    }

    /**
     * ============ EJERCICIO 16 ============
     * Consigna: cargar numeros y solicitar una posicion para eliminar.
     * Mostrar la lista antes y despues de la operacion.
     * (El PDF pide 8 numeros; aca se usa una cantidad N configurable.)
     *
     * Practica: remove(indice) y size().
     * EXTRA: tambien se muestra remove(objeto), que elimina por contenido.
     */
    public void ej16EliminarPorPosicion() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? (el PDF pide 8): ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista original:");

        int posicion = pedirIndice("Que posicion queres eliminar? (0 a "
                + (numeros.size() - 1) + "): ", 0, numeros.size() - 1);

        // remove(int) elimina por POSICION y devuelve el valor eliminado.
        int eliminado = numeros.remove(posicion);
        System.out.println("Se elimino el valor " + eliminado
                + " de la posicion " + posicion + ".");

        mostrarLista(numeros, "\nLista despues de remove(indice):");
        System.out.println("Cantidad actual: " + numeros.size());

        // EXTRA: remove(Object) elimina por CONTENIDO.
        // OJO con ArrayList<Integer>: remove(5) borra la posicion 5.
        // Para borrar el valor 5 hay que pasar un Integer: Integer.valueOf(5).
        int valor = consola.traerInt("\nQue valor queres eliminar por contenido? ");
        if (numeros.remove(Integer.valueOf(valor))) {
            System.out.println("Se elimino el valor " + valor + ".");
        } else {
            System.out.println("El valor " + valor + " no estaba en la lista.");
        }

        mostrarLista(numeros, "\nLista final:");
    }

    /**
     * ============ EJERCICIO 17 ============
     * Consigna: crear una lista inicialmente vacia. Permitir agregar
     * elementos y comprobar si esta vacia antes y despues de la carga.
     *
     * Practica: isEmpty() y add().
     */
    public void ej17ListaVacia() {
        ArrayList<String> elementos = new ArrayList<>();

        System.out.println("Antes de cargar, la lista esta vacia? " + elementos.isEmpty());

        int cant = consola.traerCantidad("Cuantos elementos queres agregar? ");
        for (int x = 0; x < cant; x++) {
            elementos.add(consola.traerString("Elemento " + (x + 1) + ": "));
        }

        System.out.println("Despues de cargar, la lista esta vacia? " + elementos.isEmpty());
        mostrarLista(elementos, "\nLista cargada:");
    }

    /**
     * ============ EJERCICIO 18 ============
     * Consigna: cargar nombres y permitir insertar uno nuevo en una
     * posicion indicada. Los elementos posteriores se desplazan solos.
     * (El PDF pide 5 nombres; aca se usa una cantidad N configurable.)
     *
     * Practica: add(indice, elemento).
     */
    public void ej18InsertarEnPosicion() {
        int cant = consola.traerCantidad("Cuantos nombres queres cargar? (el PDF pide 5): ");
        ArrayList<String> nombres = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
        }
        mostrarLista(nombres, "\nLista original:");

        // add(indice, dato) permite insertar al final con indice == size().
        int posicion = pedirIndice("En que posicion queres insertar? (0 a "
                + nombres.size() + "): ", 0, nombres.size());

        String nuevo = consola.traerString("Nombre a insertar: ");
        nombres.add(posicion, nuevo);

        mostrarLista(nombres, "\nLista con el nuevo nombre insertado:");
    }

    /**
     * ============ EJERCICIO 19 ============
     * Consigna: cargar numeros y mostrarlos desde el ultimo hasta el
     * primero, sin modificar el orden de la lista.
     * (El PDF pide 10 numeros; aca se usa una cantidad N configurable.)
     *
     * Practica: for, get() y size().
     */
    public void ej19MostrarInverso() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? (el PDF pide 10): ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista original:");

        System.out.println("\nRecorrido inverso (sin modificar la lista):");
        for (int x = numeros.size() - 1; x >= 0; x--) {
            System.out.println("  [" + x + "] " + numeros.get(x));
        }

        mostrarLista(numeros, "\nLa lista sigue igual:");
    }

    /**
     * ============ EJERCICIO 20 ============
     * Consigna: cargar nombres de alumnos y solicitar uno para
     * determinar si esta presente.
     *
     * Practica: contains() e indexOf().
     */
    public void ej20BuscarNombre() {
        int cant = consola.traerCantidad("Cuantos nombres queres cargar? ");
        ArrayList<String> nombres = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
        }
        mostrarLista(nombres, "\nLista de alumnos:");

        String buscado = consola.traerString("Que nombre queres buscar? ");

        // contains() dice SI esta; indexOf() dice DONDE esta (-1 si no esta).
        if (nombres.contains(buscado)) {
            System.out.println("'" + buscado + "' esta en la lista.");
            System.out.println("Primera posicion: " + nombres.indexOf(buscado));
        } else {
            System.out.println("'" + buscado + "' NO esta en la lista.");
        }
    }

    /**
     * ============ EJERCICIO 21 ============
     * Consigna: cargar numeros con posibles repetidos. Solicitar un
     * valor e informar todas las posiciones donde aparece.
     *
     * Practica: for y get().
     */
    public void ej21BuscarApariciones() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista cargada:");

        int buscado = consola.traerInt("Que valor queres buscar? ");

        ArrayList<Integer> posiciones = new ArrayList<>();
        for (int x = 0; x < numeros.size(); x++) {
            if (numeros.get(x) == buscado) {
                posiciones.add(x);
            }
        }

        if (posiciones.isEmpty()) {
            System.out.println("El valor " + buscado + " no aparece en la lista.");
        } else {
            System.out.println("El valor " + buscado + " aparece "
                    + posiciones.size() + " vez/veces.");
            System.out.println("Posiciones: " + posiciones);
        }
    }

    /**
     * ============ EJERCICIO 22 ============
     * Consigna: cargar enteros y contar cuantos son pares y cuantos
     * impares.
     * (El PDF pide 20 enteros; aca se usa una cantidad N configurable.)
     *
     * Practica: for-each y size().
     */
    public void ej22ContarParesImpares() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? (el PDF pide 20): ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista cargada:");

        int pares = 0;
        int impares = 0;

        // for-each: "para cada numero dentro de la lista..."
        for (Integer numero : numeros) {
            if (numero % 2 == 0) {
                pares = pares + 1;
            } else {
                impares = impares + 1;
            }
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        System.out.println("Total (size): " + numeros.size());
    }

    /**
     * ============ EJERCICIO 23 ============
     * Consigna: cargar una lista de temperaturas y contar cuantas
     * superan un limite ingresado por teclado.
     *
     * Practica: for-each.
     */
    public void ej23ContarMayoresQue() {
        int cant = consola.traerCantidad("Cuantas temperaturas queres cargar? ");
        ArrayList<Float> temperaturas = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            temperaturas.add(consola.traerFloat("Temperatura " + (x + 1) + ": "));
        }
        mostrarLista(temperaturas, "\nTemperaturas cargadas:");

        float limite = consola.traerFloat("Que limite queres comparar? ");

        int mayores = 0;
        for (Float temperatura : temperaturas) {
            if (temperatura > limite) {
                mayores = mayores + 1;
            }
        }

        System.out.println("Temperaturas que superan " + limite + ": " + mayores);
    }

    /**
     * ============ EJERCICIO 24 ============
     * Consigna: cargar numeros enteros e informar el mayor y el menor
     * SIN usar metodos automaticos.
     *
     * Practica: get() y size().
     * (Tambien existen Collections.max() y Collections.min(), pero el
     *  PDF pide resolverlo recorriendo la lista a mano.)
     */
    public void ej24MayorYMenorManual() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista cargada:");

        // Supongo que el primero es el mayor y el menor.
        int mayor = numeros.get(0);
        int menor = numeros.get(0);

        for (int x = 1; x < numeros.size(); x++) {
            int actual = numeros.get(x);
            if (actual > mayor) {
                mayor = actual;
            }
            if (actual < menor) {
                menor = actual;
            }
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }

    /**
     * ============ EJERCICIO 25 ============
     * Consigna: cargar notas de alumnos, calcular el promedio y mostrar
     * cuantas estan por encima de el.
     *
     * Practica: for y size().
     */
    public void ej25PromedioYSuperan() {
        int cant = consola.traerCantidad("Cuantas notas queres cargar? ");
        ArrayList<Float> notas = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            notas.add(consola.traerFloat("Nota " + (x + 1) + ": "));
        }
        mostrarLista(notas, "\nNotas cargadas:");

        // Primero sumo todo para poder calcular el promedio.
        float suma = 0;
        for (int x = 0; x < notas.size(); x++) {
            suma = suma + notas.get(x);
        }

        float promedio = suma / notas.size();

        // Despues recorro de nuevo contando las que superan el promedio.
        int encima = 0;
        for (int x = 0; x < notas.size(); x++) {
            if (notas.get(x) > promedio) {
                encima = encima + 1;
            }
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Notas por encima del promedio: " + encima);
    }

    /**
     * ============ EJERCICIO 26 ============
     * Consigna: solicitar un numero y determinar cuantas veces aparece
     * en la lista.
     *
     * Practica: Collections.frequency() o recorrido manual.
     * Aca se muestran las DOS formas para comparar.
     */
    public void ej26ContarRepeticiones() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista cargada:");

        int buscado = consola.traerInt("Que numero queres contar? ");

        // Forma 1: metodo ya resuelto de Collections.
        int conFrequency = Collections.frequency(numeros, buscado);

        // Forma 2: recorrido manual con for-each.
        int manual = 0;
        for (Integer numero : numeros) {
            if (numero == buscado) {
                manual = manual + 1;
            }
        }

        System.out.println("Collections.frequency(): " + conFrequency);
        System.out.println("Recorrido manual: " + manual);
    }

    /**
     * ============ EJERCICIO 27 ============
     * Consigna: ordenar listas. Se practican las dos formas:
     *   - lista.sort(comparador)  (metodo de la propia lista)
     *   - Collections.sort(lista) (metodo de la clase Collections)
     */
    public void ej27OrdenarListas() {
        int cant = consola.traerCantidad("Cuantos datos queres cargar? ");

        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Float> notas = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            nombres.add(consola.traerString("Nombre " + (x + 1) + ": "));
            notas.add(consola.traerFloat("Nota " + (x + 1) + ": "));
        }

        mostrarLista(nombres, "\nNombres sin ordenar:");
        // sort() es un metodo de la lista. naturalOrder() ordena A-Z.
        nombres.sort(Comparator.naturalOrder());
        mostrarLista(nombres, "Nombres ordenados A-Z con lista.sort(...):");

        mostrarLista(notas, "\nNotas sin ordenar:");
        // Collections.sort(lista) ordena de menor a mayor.
        Collections.sort(notas);
        mostrarLista(notas, "Notas ordenadas de menor a mayor con Collections.sort(...):");

        // lista.sort() con reverseOrder() ordena de mayor a menor.
        notas.sort(Comparator.reverseOrder());
        mostrarLista(notas, "Notas ordenadas de mayor a menor con lista.sort(...):");
    }

    /**
     * ============ EJERCICIO 28 ============
     * Consigna: combinar dos listas con addAll() y vaciar una lista
     * con clear().
     */
    public void ej28CombinarYVaciar() {
        int cant1 = consola.traerCantidad("Cuantos nombres para la lista 1? ");
        ArrayList<String> lista1 = new ArrayList<>();
        for (int x = 0; x < cant1; x++) {
            lista1.add(consola.traerString("Lista 1 - Nombre " + (x + 1) + ": "));
        }

        int cant2 = consola.traerCantidad("Cuantos nombres para la lista 2? ");
        ArrayList<String> lista2 = new ArrayList<>();
        for (int x = 0; x < cant2; x++) {
            lista2.add(consola.traerString("Lista 2 - Nombre " + (x + 1) + ": "));
        }

        mostrarLista(lista1, "\nLista 1:");
        mostrarLista(lista2, "Lista 2:");

        // addAll() agrega TODOS los elementos de la lista 2 al final de la 1.
        lista1.addAll(lista2);
        mostrarLista(lista1, "\nLista 1 despues de addAll(lista2):");

        // clear() borra todos los elementos de la lista.
        lista1.clear();
        System.out.println("\nDespues de clear(), la lista 1 esta vacia? " + lista1.isEmpty());
        System.out.println("size() de la lista 1: " + lista1.size());
    }

    /**
     * ============ EJERCICIO 29 ============
     * Consigna: trabajar con un rango de la lista usando subList().
     * OJO: subList(desde, hasta) incluye "desde" pero NO incluye "hasta".
     */
    public void ej29RangoConSubList() {
        int cant = consola.traerCantidad("Cuantos numeros queres cargar? ");
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int x = 0; x < cant; x++) {
            numeros.add(consola.traerInt("Numero " + (x + 1) + ": "));
        }
        mostrarLista(numeros, "\nLista completa:");

        int desde = pedirIndice("Desde que indice queres empezar? (0 a "
                + (numeros.size() - 1) + "): ", 0, numeros.size() - 1);

        int hasta;
        do {
            hasta = consola.traerInt("Hasta que indice sin incluirlo? (mayor que "
                    + desde + " y hasta " + numeros.size() + "): ");
            if (hasta <= desde || hasta > numeros.size()) {
                System.out.println("Error: 'hasta' debe ser mayor que " + desde
                        + " y menor o igual a " + numeros.size() + ".");
            }
        } while (hasta <= desde || hasta > numeros.size());

        // subList() devuelve una vista del rango. La copio a un ArrayList
        // nuevo para que quede claro que puedo usarla como una lista mas.
        List<Integer> rango = numeros.subList(desde, hasta);
        ArrayList<Integer> copiaDelRango = new ArrayList<>(rango);

        mostrarLista(copiaDelRango, "\nsubList(" + desde + ", " + hasta + "):");
        mostrarLista(numeros, "\nLa lista original sigue completa:");
    }

    /**
     * ============ EJERCICIO 30 (EXTRA, no esta en el PDF) ============
     * Consigna: cargar numeros enteros y eliminar todos los PARES
     * usando removeIf().
     *
     * removeIf recibe una condicion (lambda): n -> n % 2 == 0
     * Se lee: "elimina cada n donde el resto de dividir por 2 sea 0".
     */
    public void ej30RemoveIfExtra() {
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
     * ============ EJERCICIO 31 (EXTRA, no esta en el PDF) ============
     * Consigna: representar una matriz de 3 x 3 con un
     * ArrayList<ArrayList<Integer>> (lista de listas), mostrarla y sumar
     * todos sus elementos.
     *
     * Cada elemento de la lista EXTERNA es una FILA (otra lista).
     * matriz.get(fila).get(columna) es equivalente a matriz[fila][columna].
     */
    public void ej31ListaDeListasExtra() {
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
