/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funcionarioAbstract;

/**
 *
 * @author Admin
 */
public class Funcionarioteste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Isabella Almeida", "Gerente", "45687709842", 1800.00);
        gerente.Info();
        gerente.calcularSalario();
        
        Funcionario vendedor = new Vendedor("Guilherme Ferreira", "Vendedor", "77654489076", 1800.00, 200.00);
        vendedor.Info();
        vendedor.calcularSalario();
    }
    
}
