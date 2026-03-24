


import javax.swing.JOptionPane;
public class Principal {

    public static void main(String[] args) {
        int controle;
        double numero, numero2, resultado;
        
        controle = Integer.parseInt(JOptionPane.showInputDialog("Qual operação você quer executar ?"
+ " \n1 - Adição \n2 - Subtração \n3 - Multiplicação \n4 - Divisão"));
        
        
        switch (controle){
            case 1:
                numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro número: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo número: "));
                resultado = numero + numero2;
                JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
                
            case 2:
                numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro número: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo número: "));
                resultado = numero - numero2;
                 JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
                
            case 3: 
                numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro número: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo número: "));
                resultado = numero * numero2;
                 JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
                
            case 4:
                numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro número: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo número: "));
                resultado = numero / numero2;
                 JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
                
            default:
                JOptionPane.showMessageDialog(null, "Essa operação não existe.");
        }
        
        
        
    }
}
