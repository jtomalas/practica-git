/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica1_programacionobjeto;

/**
 *
 * @author juan_
 */
public class Maestro {
    String nombre; 
    double sueldo;
    String telefono;
    
     public void imprimirNombre (){
        System.out.println("El nombre: "+nombre);
    }
     public void imprimir(){
         System.out.println("El nombre es : "+nombre);
         System.out.println("El telefono es: "+telefono);
         System.out.println("El sueldo es: "+sueldo);
     }
}

