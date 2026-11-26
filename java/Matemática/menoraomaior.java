package Matemática;
import javax.swing.JOptionPane;
public class menoraomaior {
    static void main(String[] args) {
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
        String entrada = JOptionPane.showInputDialog("Digite o " + i + 1 +"° número");
        numeros[i] =  Integer.parseInt(entrada);
        }

        int menor = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("O menor número é: " + menor);
        }
    }

