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
 * 3
Modificar un elemento
Crear una lista de seis ciudades. Solicitar una posición y un nuevo nombre de ciudad, y reemplazar
el elemento correspondiente.
Métodos: set(), get()

 */
public class ejercicio3pdf {
    private ArrayList<String> ciudades = new ArrayList<>();
    private static final Scanner teclado = new Scanner(System.in);
    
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
    
    public void cargarLista(){
        String ciudad;
        boolean valido;
        for(int x = 0 ; x < 6 ; x++){
            valido = true;
            while(valido){
                ciudad = traerString("ingrese el nombre de la ciudad: ");
                if(ciudad.trim().isEmpty()){
                    informar("El ingreso no es valido");
                }else{
                    informar("ingreso exitoso!");
                    ciudades.add(ciudad);
                    valido = false;
                }
            }
        }
        mostrarLista();
        solicitudActualizacion();
        mostrarLista();
    }
    
    public void solicitudActualizacion(){
        boolean valido = true;
        int indice;
        informar("ingresa un indice de 0 a 5 para reemplazar la ciudad!");
        while(valido){
            indice = traerInt("ingresa el indice: ");
            if(indice >= 0 && indice < 6){
                informar("indice ingresado con exito!");
                mostrarElemento(indice);
                valido = false;
                actualizar(indice);
            }else{
                informar("ingrese un indice valido");
            }
        }
    }
    
    public void mostrarLista(){
        informar(" ------------------------------- lista! ---------------------");
        for(int x = 0 ; x < ciudades.size(); x++){
            informar(x + " | " + ciudades.get(x) + " | ");
        }
        informar("");
    }
    
    public void mostrarElemento(int in){
        informar("Ciudad: " + ciudades.get(in) + " Indice: " + in);
    }
    
    public void actualizar(int in){
        String ciudadNueva;
        boolean valido;
        valido = true;
        while(valido){
            ciudadNueva = traerString("ingresa la ciudad nueva: ");
            if(ciudadNueva.trim().isEmpty()){
                informar("debe ingresar un nombre valido");
            }else{
                ciudades.set(in, ciudadNueva);
                valido = false;
            }
        }
    } 
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
