package quinteros.repasofinal;

/**
 * Clase Menu
 *
 * Programa PRINCIPAL (aca esta el main).
 *
 * La idea es tener TODO junto en un solo proyecto para estudiar:
 *   - Vectores      -> ejercicios 1 a 6
 *   - Matrices      -> ejercicios 7 a 12
 *   - Listas        -> ejercicios 13 a 29 (ArrayList segun el PDF)
 *   - Listas extra  -> ejercicios 30 y 31 (no estan en el PDF)
 *   - Conversiones  -> ejercicios 32 a 40 (pasear datos entre estructuras)
 *   - Integrador    -> ejercicios 41 a 43 (tipo examen)
 *
 * Elegi el numero del ejercicio que quieras probar. Con 0 se sale.
 *
 * @author Usuario
 */
public class Menu {

    // Un solo objeto Consola (y por lo tanto un solo Scanner) para todo.
    private final Consola consola = new Consola();

    private final Vectores vectores = new Vectores(consola);
    private final Matrices matrices = new Matrices(consola);
    private final Listas listas = new Listas(consola);
    private final Conversiones conversiones = new Conversiones(consola);
    private final Integrador integrador = new Integrador(consola);

    public void mostrarMenu() {
        System.out.println("======================================================");
        System.out.println("   REPASO FINAL - VECTORES, MATRICES Y ARRAYLIST");
        System.out.println("======================================================");
        System.out.println();
        System.out.println("VECTORES:");
        System.out.println("   1. Cargar N numeros: promedio y mayores al promedio");
        System.out.println("   2. Invertir un vector");
        System.out.println("   3. Ordenar (burbuja) de menor a mayor y al reves");
        System.out.println("   4. Nombres y notas (vectores paralelos)");
        System.out.println("   5. Buscar un numero: posicion y apariciones");
        System.out.println("   6. Valores unicos (sin repetir)");
        System.out.println();
        System.out.println("MATRICES:");
        System.out.println("   7. Suma y promedio de toda la matriz");
        System.out.println("   8. Suma de cada fila y de cada columna");
        System.out.println("   9. Diagonal principal y secundaria");
        System.out.println("  10. Transpuesta de una matriz");
        System.out.println("  11. Mayor y menor con fila y columna");
        System.out.println("  12. El borde de la matriz");
        System.out.println();
        System.out.println("ARRAYLIST (PDF):");
        System.out.println("  13. Lista de nombres (add / size / get)");
        System.out.println("  14. Consulta por posicion (get / size / isEmpty)");
        System.out.println("  15. Modificar un elemento (set / get)");
        System.out.println("  16. Eliminar por posicion (remove / size)");
        System.out.println("  17. Lista vacia (isEmpty / add)");
        System.out.println("  18. Insertar en una posicion (add(indice, elemento))");
        System.out.println("  19. Mostrar en orden inverso (for / get / size)");
        System.out.println("  20. Buscar un nombre (contains / indexOf)");
        System.out.println("  21. Buscar todas las apariciones (for / get)");
        System.out.println("  22. Contar pares e impares (for-each / size)");
        System.out.println("  23. Contar mayores que un limite (for-each)");
        System.out.println("  24. Mayor y menor sin Collections (get / size)");
        System.out.println("  25. Promedio y cuantas superan (for / size)");
        System.out.println("  26. Contar repeticiones (Collections.frequency)");
        System.out.println("  27. Ordenar listas (sort / Collections.sort)");
        System.out.println("  28. Combinar y vaciar listas (addAll / clear)");
        System.out.println("  29. Trabajar con rangos (subList)");
        System.out.println();
        System.out.println("ARRAYLIST (EXTRA, no esta en el PDF):");
        System.out.println("  30. Eliminar pares con removeIf");
        System.out.println("  31. Matriz como ArrayList de ArrayLists");
        System.out.println();
        System.out.println("CONVERSIONES (pasear datos entre estructuras):");
        System.out.println("  32. vector -> ArrayList -> vector");
        System.out.println("  33. ArrayList -> vector");
        System.out.println("  34. vector -> matriz");
        System.out.println("  35. matriz -> vector (aplanar)");
        System.out.println("  36. matriz -> ArrayList");
        System.out.println("  37. ArrayList -> matriz");
        System.out.println("  38. matriz -> lista de listas -> matriz");
        System.out.println("  39. Extraer fila/columna y armar matriz");
        System.out.println("  40. Paseo completo usando Conversor (metodos reutilizables)");
        System.out.println();
        System.out.println("INTEGRADORES (tipo examen):");
        System.out.println("  41. Alumnos x materias (version con lista de listas)");
        System.out.println("  42. Alumnos x materias (version solo con lo visto)");
        System.out.println("  43. Pase completo: vector -> lista -> matriz -> vector");
        System.out.println();
        System.out.println("   0. Salir");
        System.out.println();
    }

    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = consola.traerInt("Ingrese una opcion: ");
            System.out.println();

            switch (opcion) {
                // VECTORES
                case 1 -> vectores.ej1PromedioYMayores();
                case 2 -> vectores.ej2InvertirVector();
                case 3 -> vectores.ej3BurbujaAmbosSentidos();
                case 4 -> vectores.ej4NombresNotasParalelos();
                case 5 -> vectores.ej5BuscarNumero();
                case 6 -> vectores.ej6ValoresUnicos();
                // MATRICES
                case 7 -> matrices.ej7SumaYPromedio();
                case 8 -> matrices.ej8SumaFilasYColumnas();
                case 9 -> matrices.ej9Diagonales();
                case 10 -> matrices.ej10Transpuesta();
                case 11 -> matrices.ej11MayorYMenorConPosicion();
                case 12 -> matrices.ej12Borde();
                // ARRAYLIST (PDF)
                case 13 -> listas.ej13ListaDeNombres();
                case 14 -> listas.ej14ConsultaPorPosicion();
                case 15 -> listas.ej15ModificarElemento();
                case 16 -> listas.ej16EliminarPorPosicion();
                case 17 -> listas.ej17ListaVacia();
                case 18 -> listas.ej18InsertarEnPosicion();
                case 19 -> listas.ej19MostrarInverso();
                case 20 -> listas.ej20BuscarNombre();
                case 21 -> listas.ej21BuscarApariciones();
                case 22 -> listas.ej22ContarParesImpares();
                case 23 -> listas.ej23ContarMayoresQue();
                case 24 -> listas.ej24MayorYMenorManual();
                case 25 -> listas.ej25PromedioYSuperan();
                case 26 -> listas.ej26ContarRepeticiones();
                case 27 -> listas.ej27OrdenarListas();
                case 28 -> listas.ej28CombinarYVaciar();
                case 29 -> listas.ej29RangoConSubList();
                // ARRAYLIST (EXTRA)
                case 30 -> listas.ej30RemoveIfExtra();
                case 31 -> listas.ej31ListaDeListasExtra();
                // CONVERSIONES
                case 32 -> conversiones.ej32VectorAArrayListYVuelta();
                case 33 -> conversiones.ej33ArrayListAVector();
                case 34 -> conversiones.ej34VectorAMatriz();
                case 35 -> conversiones.ej35MatrizAVector();
                case 36 -> conversiones.ej36MatrizAArrayList();
                case 37 -> conversiones.ej37ArrayListAMatriz();
                case 38 -> conversiones.ej38MatrizYListaDeListas();
                case 39 -> conversiones.ej39FilaColumnaYArmado();
                case 40 -> conversiones.ej40PaseoConConversor();
                // INTEGRADORES
                case 41 -> integrador.ej41AlumnosPorMateriasConListaDeListas();
                case 42 -> integrador.ej42AlumnosPorMateriasSoloVisto();
                case 43 -> integrador.ej43PaseCompleto();
                // SALIR
                case 0 -> System.out.println("Chau! Suerte en el final ;)");
                default -> System.out.println("Opcion invalida. Elegi un numero del menu.");
            }
            System.out.println();
        } while (opcion != 0);
    }

    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.ejecutar();
    }
}
