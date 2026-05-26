/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrumentoInterface;

/**
 *
 * @author maria
 */
public class InstrumentoTeste {
    public static void main (String [] args){
        InstrumentoMusical guitarra = new Guitarra("Guitarra", "Stratocaster");
        guitarra.Info();
        guitarra.tocar();
        
        InstrumentoMusical piano = new Piano("Piano", "Acústico");
        piano.Info();
        piano.tocar();
    }
    
}
