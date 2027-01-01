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
    String semestre;
    /*Constructor Vacio*/
    Estudiante(){
        
    }
    /*Constructor Nombre-Apellido*/
    Estudiante(String nombre, String apellido){
        this.nombre=nombre;
        this.apellido=apellido;  
    }
    /*Constructor nombre-apellido-cedula*/
     Estudiante(String nombre, String apellido, int cedula){
        this.nombre=nombre;
        this.apellido=apellido;
        this.cedula=cedula;
     }
    /*Constructor Completo*/
    Estudiante(String nombre, String apellido, int cedula, String carrera, String semestre){
    this.nombre = nombre;
    this.apellido = apellido;
    this.cedula = cedula;
    this.carrera = carrera;
    this.semestre = semestre;
}
    /*Estructura para la presentacion de resultados*/
    public void imprimir (){
        System.out.println("Nombre: " + nombre);
        System.out.println( "Apellido: "+ apellido);
        System.out.println("Cedula: "+ cedula);
         System.out.println("Carrera: "+ carrera);
          System.out.println("Semestre: " + semestre);
    }
}
