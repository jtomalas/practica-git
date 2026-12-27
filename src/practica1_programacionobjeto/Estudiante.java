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
    String carrera; 
    /*Estudiante(String nombre, String apellido){
        this.nombre=nombre;
        this.apellido=apellido;  
    }*/
    public void imprimir (){
        System.out.println("Nombre: " + nombre);
        System.out.println( "Apellido: "+ apellido);
        System.out.println("Cedula: "+ cedula);
         System.out.println("Carrera: "+ carrera);
    }
}
