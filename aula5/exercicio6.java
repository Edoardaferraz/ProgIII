import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        for (int registro = 1; registro <= 3; registro++) {
            System.out.println("\n--- Registro de Produto #" + registro + " ---");
            try {
                System.out.print("Informe a descrição do item: ");
                String nomeItem = leitor.nextLine();

                System.out.print("Informe o preço unitário: ");
                double valorUnitario = Double.parseDouble(leitor.nextLine());

                System.out.print("Informe a quantidade em estoque: ");
                int qtdEstoque = Integer.parseInt(leitor.nextLine());

                if (valorUnitario < 0 || qtdEstoque < 0) {
                    throw new IllegalArgumentException("Preço unitário e quantidade não podem ser negativos.");
                }

                double totalEstoque = valorUnitario * qtdEstoque;
                System.out.println("Item registrado: " + nomeItem);
                System.out.printf("Total em estoque: R$ %.2f%n", totalEstoque);
            } catch (NumberFormatException erroConversao) {
                System.out.println("Erro de entrada: informe valores numéricos válidos para preço e quantidade.");
            } catch (IllegalArgumentException erroValidacao) {
                System.out.println("Erro de validação: " + erroValidacao.getMessage());
            } finally {
                System.out.println("Encerrando tentativa de registro do produto...");
            }
        }

        leitor.close();
    }
}