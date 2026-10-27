/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quinteros.practicasarraylist;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Usuario
 *  * 1 Lista de nombres
Crear una lista de nombres de personas. Agregar cinco nombres, mostrarlos por pantalla y mostrar
la cantidad total de elementos.
Métodos: add(), size()
 */
public class ejercicio1pdf {
    
    private static final Scanner teclado = new Scanner(System.in);
    private ArrayList<String> nombres = new ArrayList<>();
    
    public String traerString(String mjs){
        System.out.print(mjs);
        return teclado.nextLine();
    }
    
    public void informar(String mjs){
        System.out.println(mjs);
    }
    
    public static int traerInt(String mjs) {
        int numero = 0;
        boolean valido = false;

        while (valido == false) {
            System.out.print(mjs);

            try {
                numero = teclado.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un número entero.");
                teclado.nextLine();
            }
        }

        teclado.nextLine();
        return numero;
    }
    
    public void definirLista(){
        int num;
        boolean valido = true;
        while(valido){
            num = traerInt("ingrese la cantidad de nombres desea ingresar: ");
            if(num <= 0){
                informar("ingreso no valido, debe ser mayor a 0");
            }else{
                valido = false;
                llenarLista(num);
            }
        }
    }
    
    public void llenarLista(int n){
        String nombre;
        boolean valido;
        for(int x = 0 ; x < n ; x++){
            valido = true;
            while(valido){
                nombre = traerString("Ingrese el nombre que desea ingresar: ");
                if(nombre.trim().isEmpty()){
                    informar("Debe ingresar un nombre");
                }else{
                    valido = false;
                    nombres.add(nombre);
                }
            }
        }
        mostrarLista();
    }
    
    public void mostrarLista(){
        informar("Lista de nombres ingresados: ");
        for(int x = 0 ; x < nombres.size() ; x++){
            System.out.print(nombres.get(x) + " - ");
        }
        informar("");
        mostrarCantElementos();
    }
    
    public void mostrarCantElementos(){
        informar("La cantidad de nombres ingresados es de: " + nombres.size());
    }

    public static void main(String[] args) {
        System.out.println("Ejercicio 1! PDF a lo loco wiuu");
        ejercicio1pdf ej1 = new ejercicio1pdf();
        ej1.definirLista();
    }
}
