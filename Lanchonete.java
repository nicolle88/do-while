//Nicolle Lima Feitosa
//Exercicio - lanchonete
import java.util.Scanner;
public class Lanchonete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalCompra = 0;
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n-- CARDÁPIO --");
            System.out.println("1 - Cachorro Quente     R$ 1.20");
            System.out.println("2 - Bauru Simples       R$ 1.30");
            System.out.println("3 - Bauru com Ovo       R$ 1.50");
            System.out.println("4 - Hambúrguer          R$ 1.20");
            System.out.println("5 - Cheeseburger        R$ 1.30");

                // Escolha do produto
            System.out.print("\nDigite o código do produto que deseja comprar: ");
            int codigo = sc.nextInt();

                // Quantidade
            System.out.print("Digite a quantidade: ");
            int quantidade = sc.nextInt();

            double preco = 0;
            String nomeProduto = "";

            switch (codigo) {
                case 1:
                        nomeProduto = "Cachorro Quente";
                        preco = 1.20;
                        break;
                        case 2:
                        nomeProduto = "Bauru Simples";
                        preco = 1.30;
                        break;
                    case 3:
                        nomeProduto = "Bauru com Ovo";
                        preco = 1.50;
                        break;
                    case 4:
                        nomeProduto = "Hambúrguer";
                        preco = 1.20;
                        break;
                    case 5:
                        nomeProduto = "Cheeseburger";
                        preco = 1.30;
                        break;
                    default:
                        System.out.println("Código inválido! Tente novamente.");
                        continue;
                }

                double subtotal = preco * quantidade;
                totalCompra += subtotal;

                System.out.printf("Produto: %s | Quantidade: %d | Subtotal: R$ %.2f%n", nomeProduto, quantidade, subtotal);


                System.out.print("Deseja continuar comprando? (s/n): ");
                sc.nextLine(); //
                String resposta = sc.nextLine();

                if (!resposta.equalsIgnoreCase("s")) {
                    continuar = false;
                }
            }

            System.out.printf("%nTotal da compra: R$ %.2f%n", totalCompra);
            sc.close();
        }
    }

