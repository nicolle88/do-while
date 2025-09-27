//Nicolle Lima Feitosa
//Exercicio 3 - While sequencia potencia
import java.util.Scanner;
public class potencia3 {
    public static void main(String [] args) {
        Scanner e = new Scanner (System.in);

        System.out.println("Digite um número intero: ");
        int limite = e.nextInt();

        int valor =1; //início

        while (valor <= limite)  {
            System.out.print(valor + " ");
            valor = valor * 2;
        }
            e.close();
    }
}