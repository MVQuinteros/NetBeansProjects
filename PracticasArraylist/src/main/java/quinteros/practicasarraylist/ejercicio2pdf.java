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
 * Consulta por posición
Crear una lista de diez números enteros. Solicitar al usuario un índice y mostrar el elemento que
ocupa esa posición. Validar que el índice exista.
Métodos: get(), size(), isEmpty()
xdxd cumple y no cumple dea.
 */
public class ejercicio2pdf {
    private final ArrayList<Integer> lista = new ArrayList<>();
    public static final Scanner teclado = new Scanner(System.in);
    
    public void cargarLista(){
        lista.add(2);
        lista.add(3);
        lista.add(67);
        lista.add(89);
        lista.add(23);
        lista.add(43);
        lista.add(26);
        lista.add(65);
        lista.add(55);
        lista.add(12);
    }
    
    public void solicitarIndice(){
        informar("Ingresa el indice y te mostrare el contenido de esa posicion!");
        int num;
        boolean valido = true;
        while(valido){
            num = traerInt("indice: ");
            if(num >= 0 && num <= 9){
                informar("El contenido del indice n°" + num + " es " + lista.get(num));
                valido = false;
            }else{
                informar("El indice no es valido, por favor ingresa un indice del 0 al 9");
            }
        }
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
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
    
}
