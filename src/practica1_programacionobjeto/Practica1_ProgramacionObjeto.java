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
        System.out.println("-------- Objeto 1--------");
        Estudiante a1 = new Estudiante ();
        a1.nombre="Juan";
        a1.apellido="Tomala";
        a1.cedula= 123456;
        a1.carrera= "Tecnologia de la Informacion";
        a1.semestre = "Cuarto semestre";
        a1.imprimir();
        System.out.println("-------- Objeto 2--------");
          Estudiante a2 = new Estudiante ();
        a2.nombre="Sofia";
        a2.apellido="Ostaiza";
        a2.cedula= 123456;
        a2.imprimir();
        
        System.out.println("-------- Objeto 3--------");
         Estudiante a3 = new Estudiante ("Nerly","Zambrano");
        a3.imprimir();
        
        
        System.out.println("-------- Objeto 4--------");
        Estudiante a4 = new Estudiante ("Ericka","Osorio",7463521);
        a4.imprimir();
        
        System.out.println("-------- Objeto 5--------");
        Estudiante a5 = new Estudiante ("Yulian","Cedeno",97463457,"Tecnologias de la Informacion",
                "Quinto semestre");
        a5.imprimir();
        
        
        System.out.println("-------- Objeto Maestro--------");
        Maestro m1 = new Maestro();
        m1.nombre= "Mario";
        m1.telefono = "0972461837";
        m1.imprimir();
        
        
        
        
        System.out.println("----------------- PRACTICA 2----------");
        Producto p1 = new Producto("Teclado", 15.50, 20);
        Producto p2 = new Producto("Mouse", 8.75, 35);

        p1.mostrarInformacion();
        p2.mostrarInformacion();

        // Intento de guardar un dato inválido
        p1.setPrecio(10);
        p1.mostrarInformacion();
    
    }
    
}
