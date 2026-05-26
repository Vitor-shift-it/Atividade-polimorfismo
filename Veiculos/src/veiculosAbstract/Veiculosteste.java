/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veiculosAbstract;

/**
 *
 * @author Admin
 */
public class Veiculosteste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Veiculo carro = new Carro("Carro", "Kicks");
        carro.Info();
        carro.mover();
        
        Veiculo bicicleta = new Bicicleta("Bicicleta", "Mountain Bike");
        bicicleta.Info();
        bicicleta.mover();
    }
    }
    

