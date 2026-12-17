/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hola.mundo.ronaldo;

/**
 *
 * @author USER
 */
public class HolaMundoRonaldo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Mi primer proyecto
        //Esto es Estudiante
        
        Estudiante a1=new Estudiante();
        a1.nombre = "Ronaldo";
        a1.apellido = "Ramos";
        a1.cedula = 11111;
        
        a1.imprimir();
        a1.imprimirCedula();
        
        //Esto es maestro
        Maestro m1 = new Maestro();
        m1.nombre = "Maestro tilin";
        m1.sueldo = 1200.50;
        m1.telefono = "09999999192";
        
        m1.imprimirNombre();
        m1.imprimir();
        
    }
    
}