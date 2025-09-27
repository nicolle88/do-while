import java.util.Scanner;

//Nicolle Lims Feitosa
// Exercico 8 while - Média de notas
public class mediaAlunos {
    public static void main(String [] args) {
        Scanner e = new Scanner(System.in);
        int totalAlunos = 5;

        for (int aluno =1; aluno <= totalAlunos; aluno++) {
            double nota1;
            double nota2;

            do {
                System.out.print("Digite a primeira nota do aluno "+ aluno + "(0 a 10): ");
                nota1 = e.nextDouble();
                if (nota1 < 0 || nota1 >10); {
                    System.out.println("Nota invalida! Digite um valor entre 0 e 10.");
                }
            } while (nota1 < 0 || nota1 > 10);

            do {
                System.out.print("Digite a segunda nota do aluno" + aluno + "(0 a 10)");
                nota2 = e.nextDouble();
                if ( nota2 < 0 || nota2 >10) {
                    System.out.println("Nota invalida! Digite um valor 0 a 10.");
                }
            } while (nota2 < 0 || nota2 >10);

            double media = (nota1 + nota2) / 2;
            System.out.printf("Media do aluno %d: %.2f%n%n", aluno, media);
        }
           e.close();
    }
}
