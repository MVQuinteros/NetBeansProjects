/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quinteros.practicafinal;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Usuario
 * /** Una empresa necesita analizar las ventas de sus 5 vendedores registradas durante los últimos 3 meses. 
1. Cargar por teclado el nombre de cada vendedor y sus 3 ventas mensuales.
2. Calcular el promedio trimestral de cada vendedor, almacenarlo en un vector paralelo acumulador e imprimir cada nombre con su promedio.
3. Calcular e informar el promedio general de ventas de todos los vendedores.
4. Ordenar los datos de mayor a menor según el promedio individual e imprimir el listado ordenado.
5. Pasar a un `ArrayList`  únicamente los vendedores y promedios que se encuentren por encima del promedio general.
6. Validar si la lista generada está vacía. En caso de tener elementos, mostrarlos por pantalla e informar la cantidad total.
7. Solicitar al usuario el nombre de un vendedor e informar si se encuentra presente en la lista de destacados.
8. Si la lista no está vacía, eliminar el último elemento cargado y volver a imprimir la lista actualizada.*/
public class ej2 {
    
    public static final Scanner teclado = new Scanner(System.in);
    
    private int[][] ventas = new int[5][3];
    private String[] vendedores = new String [5];
    
    private float[] promedioPorVendedor = new float[5];
    private ArrayList<Float> mayoresPromG = new ArrayList<>();
    private ArrayList<String> mayoresVenPromG = new ArrayList<>();
    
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
    
    public void informar(String mjs){
        System.out.println(mjs);
    }
    
    public int traerMayorIgual0(String mjs){
        int num = traerInt(mjs);
        while(num < 0){
            informar("Error. Ingreso invalido. No se admiten ventas negativas");
            num = traerInt(mjs);
        }
        return num;
    }
    
    public void separador(String mjs){
        informar(" ");
        informar(" ----------------------------------------------------------------------------");
        informar("                      " + mjs);
        informar(" ----------------------------------------------------------------------------");
    }
    
    //1. Cargar por teclado el nombre de cada vendedor y sus 3 ventas mensuales.
    public void cargarEstructuras(){
        separador(" CARGA DE ESTRUCTURAS ");
        for(int x = 0 ; x < 5 ; x++){
            vendedores[x] = traerString("Ingrese el nombre del vendedor N°" + (x+1)+ ": ");
            for(int y = 0 ; y < 3 ; y++){
                ventas[x][y] = traerMayorIgual0("Ingrese la cantidad de ventas del vendedor " + vendedores[x] + " del mes N°" + (y+1) + ": ");
            }
            informar("");
        }
    }
    
//2. Calcular el promedio trimestral de cada vendedor, almacenarlo en un vector paralelo acumulador
    
    public void calcularPromedioTrimestral(){
        int suma;
        for(int x = 0 ; x < 5 ; x++){
            suma = 0;
            for(int y = 0 ; y < 3 ; y++){
                suma = suma + ventas[x][y];
            }
            promedioPorVendedor[x] = (float) suma / 3;
        } 
    }
    
//e imprimir cada nombre con su promedio.
    
    public void mostrarPromedios(){
        for(int x = 0 ; x < 5 ; x++){
            informar(" - " + vendedores[x] + " Promedio: " + promedioPorVendedor[x]);
        }
    }

//3. Calcular e informar el promedio general de ventas de todos los vendedores.
    public float calcularPromGeneral(){
        int suma = 0;
        for(int x = 0 ; x < 5 ; x++){
            for(int y = 0 ; y < 3 ; y++){
                suma = suma + ventas[x][y];
            }
        }
        return (float)suma / (5*3);
    }
    
    //4. Ordenar los datos de mayor a menor según el promedio individual e imprimir el listado ordenado.
    public void ordenarPromediosMayorMenor(){
        float auxProm;
        String auxVen;
        for(int x = 0 ; x < 5-1 ; x++){
            for(int y = 0 ; y < 5-1 ; y++){
                if(promedioPorVendedor[y] < promedioPorVendedor[y+1]){
                    auxProm = promedioPorVendedor[y];
                    promedioPorVendedor[y] = promedioPorVendedor[y+1];
                    promedioPorVendedor[y+1] = auxProm;
                    
                    auxVen = vendedores[y];
                    vendedores[y] = vendedores[y+1];
                    vendedores[y+1] = auxVen;
                }
            }
        }
    }
    
    //5. Pasar a un `ArrayList`  únicamente los vendedores y promedios que se encuentren por encima del promedio general.
    public void identificarMayoresPromGeneral(){
        float prom =  calcularPromGeneral();
        for(int x = 0 ; x < 5 ; x++){
            if(promedioPorVendedor[x] > prom){
                mayoresPromG.add(promedioPorVendedor[x]);
                mayoresVenPromG.add(vendedores[x]);
            }
        }
        boolean vacia = verificarLista();
        if(vacia == false){
            mostrarPromediosMayores(vacia);
        }
    }
    
//6. Validar si la lista generada está vacía. En caso de tener elementos, mostrarlos por pantalla e informar la cantidad total.
    
    public void mostrarPromediosMayores(boolean va){
        if(va == false){
            separador("LISTA DE VENDEDORES CON MAYOR PROMEDIO QUE EL PROMEDIO GENERAL ");
            for(int x = 0; x < mayoresPromG.size() ; x++){
                informar(" - " + mayoresVenPromG.get(x) + " Promedio: " + mayoresPromG.get(x));
            }
        }
    }
    
//7. Solicitar al usuario el nombre de un vendedor e informar si se encuentra presente en la lista de destacados.
    public void busquedaVendedorDestacado(boolean va){
        if(va == false){
            String vendedorBuscado = traerString("Ingrese el nombre del vendedor que desea buscar en la lista de promedios destacados: ");
            boolean coincidencia = false;
            for(int x = 0; x < mayoresPromG.size() ; x++){
                if(mayoresVenPromG.get(x).equalsIgnoreCase(vendedorBuscado)){
                    coincidencia = true;
                }
            }
            if(coincidencia){
                informar("Se ha encontrado una coincidencia con su busqueda!");
                informar("El vendedor ´" + vendedorBuscado + "´ forma parte de la lista.");
            }else{
                informar("No se han encontrado coincidencias para la busqueda ´" +vendedorBuscado + "´");
            }  
        }
    }
    
//8. Si la lista no está vacía, eliminar el último elemento cargado y volver a imprimir la lista actualizada.*/
    
    public boolean verificarLista(){
        boolean listaVacia;
        if(mayoresPromG.isEmpty()){
            informar("La lista esta vacia");
            listaVacia = true;
        }else{
            informar("La lista no esta vacia, actualmente contiene " + mayoresPromG.size() + " elementos");
            listaVacia = false;
        }
        return listaVacia;
    }
    
    public void modificarLista(){
        boolean vacia = verificarLista();
        if(vacia == false){
            separador(" BORRAMOS EL ULTIMO ELEMENTO DE LA LISTA DE DESTACADOS ");
            mayoresPromG.remove(mayoresPromG.size()-1);
            mayoresVenPromG.remove(mayoresVenPromG.size()-1);
            mostrarPromediosMayores(vacia);
        }
    }
            
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ej2 xd = new ej2();
        xd.cargarEstructuras();
        xd.calcularPromedioTrimestral();
        xd.separador(" PROMEDIOS TRIMESTRALES POR VENDEDOR ");
        xd.mostrarPromedios();
        xd.separador(" PROMEDIO GENERAL ");
        xd.informar("El promedio general de todas las ventas es de "+ xd.calcularPromGeneral());
        xd.ordenarPromediosMayorMenor();
        xd.separador(" PROMEDIOS ORDENADOS MAYOR A MENOR POR VENDEDOR ");
        xd.mostrarPromedios();
        xd.separador(" BUSQUEDA DE PROMEDIOS MAYORES AL GENERAL ");
        xd.identificarMayoresPromGeneral();
        xd.separador(" BUSQUEDA EN LISTA DE DESTACADOS ");
        xd.busquedaVendedorDestacado(xd.verificarLista());
        xd.modificarLista();
    }
}
