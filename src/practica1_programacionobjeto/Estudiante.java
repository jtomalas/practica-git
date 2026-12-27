/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica1_programacionobjeto;

/**
 *
 * @author juan_
 */
public class Estudiante {
    String nombre;
    String apellido; 
    int cedula; 
    
    public void imprimir (){
        System.out.println("Nombre: " + nombre);
        System.out.println( "Apellido: "+ apellido);
        System.out.println("Cedula: "+ cedula);
    }
}
