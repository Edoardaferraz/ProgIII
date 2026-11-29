import java.util.ArrayList;
import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<String> catalogo = new ArrayList<>();
        int escolha = 0;

        while (escolha != 5) {
            System.out.println("\n=== Catálogo de Livros ===");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Pesquisar livro");
            System.out.println("4 - Remover livro");
            System.out.println("5 - Sair");
            System.out.print("Digite a opção: ");

            escolha = Integer.parseInt(leitor.nextLine());

            switch (escolha) {
                case 1:
                    System.out.print("Informe o título do livro: ");
                    String novoTitulo = leitor.nextLine();
                    catalogo.add(novoTitulo);
                    System.out.println("Resultado: livro \"" + novoTitulo + "\" adicionado ao catálogo.");
                    break;

                case 2:
                    if (catalogo.isEmpty()) {
                        System.out.println("Resultado: nenhum livro cadastrado até o momento.");
                    } else {
                        System.out.println("Lista de livros:");
                        for (int idx = 0; idx < catalogo.size(); idx++) {
                            System.out.println("  [" + idx + "] " + catalogo.get(idx));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Informe o título para pesquisa: ");
                    String tituloBusca = leitor.nextLine();
                    if (catalogo.contains(tituloBusca)) {
                        int posicaoEncontrada = catalogo.indexOf(tituloBusca);
                        System.out.println("Resultado: livro encontrado no índice " + posicaoEncontrada + ".");
                    } else {
                        System.out.println("Resultado: o título \"" + tituloBusca + "\" não consta no catálogo.");
                    }
                    break;

                case 4:
                    System.out.print("Informe o índice do livro para remover: ");
                    int indiceRemover = Integer.parseInt(leitor.nextLine());
                    if (indiceRemover >= 0 && indiceRemover < catalogo.size()) {
                        String livroRemovido = catalogo.remove(indiceRemover);
                        System.out.println("Resultado: \"" + livroRemovido + "\" foi removido do catálogo.");
                    } else {
                        System.out.println("Resultado: índice inválido.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o catálogo. Até mais!");
                    break;

                default:
                    System.out.println("Resultado: opção inválida, tente novamente.");
                    break;
            }
        }

        leitor.close();
    }
}