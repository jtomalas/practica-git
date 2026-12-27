/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1_programacionobjeto;

/**
 *
 * @author juan_
 */
public class Practica1_ProgramacionObjeto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante a1 = new Estudiante ();
        a1.nombre="Sofia";
        a1.apellido="Ostaiza";
        a1.cedula= 123456;
        a1.imprimir();
        
          Estudiante a2 = new Estudiante ();
        a2.nombre="Sofia";
        a2.apellido="Ostaiza";
        a2.cedula= 123456;
        a2.imprimir();
        
          Estudiante a3 = new Estudiante ();
        a3.nombre="Sofia";
        a3.apellido="Ostaiza";
        a3.cedula= 123456;
        a3.imprimir();
        
        Maestro m1 = new Maestro();
        m1.nombre= "Mario";
        m1.telefono = "0972461837";
        m1.imprimir();
    }
    
}
