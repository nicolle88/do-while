//Nicolle Lima Feitosa
//Exercicio while - IMC
import java.util.Scanner;
public class IMCont {
    public static void main(String [] args) {
        Scanner e = new Scanner (System.in);
        int cont = 1;
        int pessoasSemObesidade = 0;

        while (cont <= 10) {
            System.out.print("Digite a altura da pessoa" + cont + " (em metros):");
            double altura = e.nextDouble();

            System.out.print ("Digite o peso da pessoa " + cont + " (em kg): ");
            double peso = e.nextDouble();

            double imc = peso / (altura * altura);
            System.out.printf("IMC da pessoa %d: %.2f%n", cont, imc);

            if (imc >= 18.5 && imc <= 24.9) {
                pessoasSemObesidade++;
            }

            cont++;
        }

        System.out.println("Numero de pessoas sem obesidade (IMC entre 18,5 e 24,9):" + pessoasSemObesidade);
        e.close();
    }
}
