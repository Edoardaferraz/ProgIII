import java.util.HashMap;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        HashMap<String, Integer> controleEstoque = new HashMap<>();
        int escolha = 0;

        while (escolha != 6) {
            System.out.println("\n=== Controle de Estoque ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Consultar quantidade");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Exibir todos os produtos");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            escolha = Integer.parseInt(leitor.nextLine());

            switch (escolha) {
                case 1:
                    System.out.print("Informe o nome do produto: ");
                    String produtoNovo = leitor.nextLine();
                    System.out.print("Informe a quantidade disponível: ");
                    int qtdInicial = Integer.parseInt(leitor.nextLine());
                    controleEstoque.put(produtoNovo, qtdInicial);
                    System.out.println("Produto \"" + produtoNovo + "\" cadastrado com quantidade " + qtdInicial + ".");
                    break;

                case 2:
                    System.out.print("Informe o nome do produto para consulta: ");
                    String produtoConsulta = leitor.nextLine();
                    if (controleEstoque.containsKey(produtoConsulta)) {
                        System.out.println("Quantidade disponível de \"" + produtoConsulta + "\": " + controleEstoque.get(produtoConsulta));
                    } else {
                        System.out.println("Erro: o produto \"" + produtoConsulta + "\" não está cadastrado.");
                    }
                    break;

                case 3:
                    System.out.print("Informe o nome do produto para atualizar: ");
                    String produtoAtualizar = leitor.nextLine();
                    if (controleEstoque.containsKey(produtoAtualizar)) {
                        System.out.print("Informe a nova quantidade: ");
                        int novaQtd = Integer.parseInt(leitor.nextLine());
                        controleEstoque.put(produtoAtualizar, novaQtd);
                        System.out.println("Quantidade de \"" + produtoAtualizar + "\" atualizada para " + novaQtd + ".");
                    } else {
                        System.out.println("Erro: o produto \"" + produtoAtualizar + "\" não existe no estoque.");
                    }
                    break;

                case 4:
                    System.out.print("Informe o nome do produto para remover: ");
                    String produtoRemover = leitor.nextLine();
                    if (controleEstoque.containsKey(produtoRemover)) {
                        controleEstoque.remove(produtoRemover);
                        System.out.println("Produto \"" + produtoRemover + "\" removido do estoque.");
                    } else {
                        System.out.println("Erro: não foi possível remover, produto \"" + produtoRemover + "\" não encontrado.");
                    }
                    break;

                case 5:
                    if (controleEstoque.isEmpty()) {
                        System.out.println("O estoque está vazio.");
                    } else {
                        System.out.println("Produtos cadastrados no estoque:");
                        for (String item : controleEstoque.keySet()) {
                            System.out.println("  - " + item + ": " + controleEstoque.get(item) + " un.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Encerrando controle de estoque. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Digite um número de 1 a 6.");
                    break;
            }
        }

        leitor.close();
    }
}