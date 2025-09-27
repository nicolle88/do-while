//Nicolle Lima Feitosa
//Exercico 6 while - Numero menor
import java.util.Scanner;
public class menor6 {
    public static void main (String [] args) {
        Scanner e = new Scanner (System.in);

        System.out.print("Digite o primeiro  número positivo: ");
        int menor = e.nextInt();
        int contador =1;

        while (contador < 10) {
            System.out.print("Digite o próximo número positivo: ");
            int numero  = e.nextInt();

            if (numero > 0) {
            if (numero < menor ) {
            menor = menor;
            }
            contador++;
            } else {
                System.out.println("Número inválido! Digite um número positivo.");
            }
        }

        System.out.println("O menor número digitado é: " + menor);

        e.close();

    }
}
