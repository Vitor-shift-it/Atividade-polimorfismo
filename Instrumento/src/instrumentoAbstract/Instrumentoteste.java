/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package instrumentoAbstract;

/**
 *
 * @author Admin
 */
public class Instrumentoteste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        InstrumentoMusical guitarra = new Guitarra("Guitarra", "Stratocaster");
        guitarra.Info();
        guitarra.tocar();
        
        InstrumentoMusical piano = new Piano("Piano", "Acústico");
        piano.Info();
        piano.tocar();
    }
    
}
