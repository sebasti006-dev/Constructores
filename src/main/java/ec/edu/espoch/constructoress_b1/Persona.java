/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.constructoress_b1;

/**
 *
 * @author Sebas
 */
public class Persona {
    public String cedula; 
    public String nombre;
    public String apellido;

    public Persona() {
    }

    public Persona(String cedula) {
        this.cedula = cedula;

    }

    public Persona(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
    }
    
    
    
    public void mostrarAtributos(){
        System.out.println("Cedula: "+ this.cedula);
        System.out.println("Nombre: "+ this.nombre);
        System.out.println("Apellido: "+ this.apellido);
    }
    
}
