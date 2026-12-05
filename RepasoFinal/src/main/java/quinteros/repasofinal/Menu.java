package quinteros.repasofinal;

/**
 * Clase Menu
 *
 * Programa PRINCIPAL (aca esta el main).
 *
 * La idea es tener TODO junto en un solo proyecto para estudiar:
 *   - Vectores     -> ejercicios 1 a 6
 *   - Matrices     -> ejercicios 7 a 12
 *   - Listas       -> ejercicios 13 a 18 (ArrayList)
 *   - Conversiones -> ejercicios 19 a 26 (pasear datos entre estructuras)
 *   - Integrador   -> ejercicios 27 y 28 (tipo examen)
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
        System.out.println("ARRAYLIST:");
        System.out.println("  13. Lista de nombres (add / size / get)");
        System.out.println("  14. Notas dinamicas: promedio, maximo y minimo");
        System.out.println("  15. Buscar, reemplazar y eliminar");
        System.out.println("  16. Eliminar pares con removeIf");
        System.out.println("  17. Ordenar listas con Collections");
        System.out.println("  18. Matriz como ArrayList de ArrayLists");
        System.out.println();
        System.out.println("CONVERSIONES (pasear datos entre estructuras):");
        System.out.println("  19. vector -> ArrayList -> vector");
        System.out.println("  20. ArrayList -> vector");
        System.out.println("  21. vector -> matriz");
        System.out.println("  22. matriz -> vector (aplanar)");
        System.out.println("  23. matriz -> ArrayList");
        System.out.println("  24. ArrayList -> matriz");
        System.out.println("  25. matriz -> lista de listas -> matriz");
        System.out.println("  26. Extraer fila/columna y armar matriz");
        System.out.println();
        System.out.println("INTEGRADORES (tipo examen):");
        System.out.println("  27. Alumnos x materias: promedios y ranking");
        System.out.println("  28. Pase completo: vector -> lista -> matriz -> vector");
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
                // ARRAYLIST
                case 13 -> listas.ej13ListaDeNombres();
                case 14 -> listas.ej14NotasDinamicas();
                case 15 -> listas.ej15BuscarReemplazarEliminar();
                case 16 -> listas.ej16RemoveIf();
                case 17 -> listas.ej17OrdenarListas();
                case 18 -> listas.ej18ListaDeListas();
                // CONVERSIONES
                case 19 -> conversiones.ej19VectorAArrayListYVuelta();
                case 20 -> conversiones.ej20ArrayListAVector();
                case 21 -> conversiones.ej21VectorAMatriz();
                case 22 -> conversiones.ej22MatrizAVector();
                case 23 -> conversiones.ej23MatrizAArrayList();
                case 24 -> conversiones.ej24ArrayListAMatriz();
                case 25 -> conversiones.ej25MatrizYListaDeListas();
                case 26 -> conversiones.ej26FilaColumnaYArmado();
                // INTEGRADORES
                case 27 -> integrador.ej27AlumnosPorMaterias();
                case 28 -> integrador.ej28PaseCompleto();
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
