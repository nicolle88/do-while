//Nicolle Lima Feitosa
//Exercicio 2 While
import java.sql.SQLOutput;
import java.util.Scanner;
public class ParImpar {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);

        int pares = 0;
        int impar = 0;
        int i = 1;

        while (i <= 10) {
            System.out.println("Digite o " + i + " número: ");
            int numero = e.nextInt();

            if (numero %2 ==0) {
                pares++;
            } else {
                impar++;
            }

            i++;
        }

        System.out.println("\nO total de pares é: " + pares);
        System.out.println("O total de impares é: " + impar);

        e.close();

    }
}
