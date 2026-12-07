package quinteros.practicafinal;


import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Ejercicio integrador.
 *
 * Cargar las notas de N alumnos en M materias guardando cada alumno
 * en un {@code ArrayList<Float>}; pasarlas a una matriz; mostrar el
 * promedio por alumno (fila) y por materia (columna), el mejor promedio
 * y un ranking de promedios ordenado.
 *
 * @author Usuario
 */

public class ej1 {
    public static final Scanner teclado = new Scanner(System.in);
    
    private ArrayList<String> alumnos = new ArrayList<>();
    private ArrayList<String> materias = new ArrayList<>();
    private ArrayList<Float> notas = new ArrayList<>();
    
    private float[][] matriz;
    
    private float[] promediosAlumnos;
    private float[] promediosMaterias;
    
    public float traerFloat(String mjs){
        System.out.print(mjs);
        float num = teclado.nextFloat();
        teclado.nextLine();
        return num;
    }
    
    public int traerInt(String mjs){
        System.out.print(mjs);
        int num = teclado.nextInt();
        teclado.nextLine();
        return num;
    }
    
    public String traerString(String mjs){
        System.out.print(mjs);
        return teclado.nextLine();
    }
    
    public int traerMayor0(String mjs){
        int num = traerInt(mjs);
        while(num <= 0){
            informar("Error. Ingrese una cantidad mayor a cero.");
            num = traerInt(mjs);
        }
        return num;
    }
    
    public float traerEntre0Y10(String mjs){
        float num = traerFloat(mjs);
        while(num < 0 || num > 10){
            informar("Error. Ingrese una nota entre 0 y 10.");
            num = traerFloat(mjs);
        }
        return num;
    }
    
    public void informar(String mjs){
        System.out.println(mjs);
    }
    
    public void separador(String mjs){
        informar(" ");
        informar(" ----------------------------------------------------------------- ");
        informar("                " + mjs + "                " );
        informar(" ----------------------------------------------------------------- ");
    }
    
    public void definirEstructuras(){
        separador(" DEFINICION DE ESTRUCTURAS ");
        int cantMaterias = traerMayor0("Ingrese la cantidad de materias de la carrera que va a cargar: ");
        int cantAlumnos = traerMayor0("Ingrese la cantidad de alumnos que desea ingresar: ");
        
        matriz = new float[cantAlumnos][cantMaterias];
        promediosAlumnos = new float[cantAlumnos];
        promediosMaterias = new float[cantMaterias];
        cargarListas(cantMaterias, cantAlumnos);
    }
    
    public void cargarListas(int cm, int ca){
        separador(" CARGA DE DATOS ");
        for(int x = 0 ; x < cm ; x++){
            materias.add(traerString("ingrese el nombre de la materia N°"+ (x+1) + ": "));
        }
        informar(" ");
        for(int x = 0 ; x < ca ; x++){
            alumnos.add(traerString("ingrese el nombre del alumno/a N°"+ (x+1) + ": "));
            for(int y = 0 ; y < cm ; y++){
                notas.add(traerEntre0Y10("ingrese la nota del alumno/a "+ alumnos.get(x) +" de la materia "+ materias.get(y) + ": "));
            }
            informar(" ");
        }
        pasajeArrayMatriz(cm, ca);
    }
    
    public void pasajeArrayMatriz(int m, int a){
        for(int x = 0; x < a ; x++){
            for(int y = 0; y < m ; y++){
                matriz[x][y] = notas.get((x * m)+ y );
            }
        }
    }
    
    public void sacarPromedios(){
        float sum;
        for(int x = 0; x < matriz.length ; x++){
            sum = 0;
            for(int y = 0; y < matriz[x].length ; y++){
                sum = sum + matriz[x][y];
            }
            promediosAlumnos[x] = sum / matriz[x].length;
        }
    }
    
    public void mostrarPromedios(){
        separador(" PROMEDIOS DE LOS ALUMNOS INGRESADOS ");
        for(int x = 0 ; x < promediosAlumnos.length ; x++){
            informar(" - " + alumnos.get(x) + " Promedio: " + promediosAlumnos[x]);
        }
    }
    
    public void buscarMejorProm(){
        separador(" MEJOR PROMEDIO ");
        float mejorProm = promediosAlumnos[0];
        String mejorAlumno = alumnos.get(0);
        for(int x = 0; x < promediosAlumnos.length ; x++){
            if(promediosAlumnos[x] > mejorProm){
                mejorProm = promediosAlumnos[x];
                mejorAlumno = alumnos.get(x);
            }
        }
        informar("El alumno/a con mejor promedio es " + mejorAlumno + " con un promedio de " + mejorProm);
    }
    
    public void ordenarMayorMenor(){
        float auxProm;
        String auxAlum;
        for(int x = 0 ; x < alumnos.size()-1 ; x++){
            for(int y = 0 ; y < alumnos.size()-1 ; y++){
                if(promediosAlumnos[y] < promediosAlumnos[y+1]){
                    auxAlum = alumnos.get(y);
                    alumnos.set(y, alumnos.get(y+1));
                    alumnos.set(y+1, auxAlum) ;
                    
                    auxProm = promediosAlumnos[y];
                    promediosAlumnos[y] = promediosAlumnos[y+1];
                    promediosAlumnos[y+1] = auxProm;
                }
            }
        }
    }
    
    public void mostrarRanking(){
        separador(" RANKING MEJORES PROMEDIOS POR ALUMNO "); 
        for(int x = 0 ; x < alumnos.size() ; x++){
            informar((x+1) + " - " + alumnos.get(x) + " Promedio: " + promediosAlumnos[x]);
        }
    }
    
    public void sacarPromedioPorMateria(){
        float suma;
        for(int x = 0; x < matriz[0].length ; x++){
            suma = 0;
            for(int y = 0 ; y < matriz.length ; y++){
                suma = suma + matriz[y][x];
            }
            promediosMaterias[x] = suma / matriz.length;
        }
    }
    
    public void mostrarPromedioPorMaterias(){
        separador(" PROMEDIOS POR MATERIA ");
        for(int x = 0 ; x < promediosMaterias.length ; x++){
            informar(" - " + materias.get(x) + ": " + promediosMaterias[x]);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Bienvenido al primer ejercicio integrador!!");
        ej1 xd = new ej1();
        xd.informar(" a ver que sale eh.. hay fe...");
        xd.informar(" muchisima fe...");
        xd.definirEstructuras();
        xd.sacarPromedios();
        xd.mostrarPromedios();
        xd.buscarMejorProm();
        xd.ordenarMayorMenor();
        xd.mostrarRanking();
        xd.sacarPromedioPorMateria();
        xd.mostrarPromedioPorMaterias();
    }
}
