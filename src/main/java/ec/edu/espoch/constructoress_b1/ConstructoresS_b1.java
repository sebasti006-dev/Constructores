/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.constructoress_b1;

/**
 *
 * @author Sebas
 */
public class ConstructoresS_b1 {

    public static void main(String[] args) {
        Persona personaUno=new Persona(); 
        personaUno.mostrarAtributos();
        Persona personaTres=new Persona("2100");
        personaTres.mostrarAtributos();
        Persona personaCuatro=new Persona("2100735618", "Sebastian");
        personaCuatro.mostrarAtributos();
        /*
        Persona personaDos =new Persona();
      
        personaDos.mostrarAtributos();
    */
    }
}
