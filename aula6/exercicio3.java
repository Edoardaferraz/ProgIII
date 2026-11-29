import java.util.HashMap;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        HashMap<String, Integer> cadastroIdades = new HashMap<>();

        for (int indice = 1; indice <= 5; indice++) {
            System.out.print("Informe o nome da " + indice + "ª pessoa: ");
            String nomePessoa = leitor.nextLine();

            System.out.print("Informe a idade de " + nomePessoa + ": ");
            int idadePessoa = Integer.parseInt(leitor.nextLine());

            cadastroIdades.put(nomePessoa, idadePessoa);
        }

        System.out.print("\nDigite um nome para consultar a idade: ");
        String nomeConsulta = leitor.nextLine();
        if (cadastroIdades.containsKey(nomeConsulta)) {
            System.out.println("Idade de " + nomeConsulta + ": " + cadastroIdades.get(nomeConsulta) + " anos.");
        } else {
            System.out.println("O nome \"" + nomeConsulta + "\" não está cadastrado.");
        }

        System.out.print("\nDigite um nome para remover do cadastro: ");
        String nomeRemocao = leitor.nextLine();
        if (cadastroIdades.containsKey(nomeRemocao)) {
            cadastroIdades.remove(nomeRemocao);
            System.out.println("Registro de " + nomeRemocao + " removido com sucesso.");
        } else {
            System.out.println("Não foi possível remover: \"" + nomeRemocao + "\" não encontrado.");
        }

        System.out.println("\nMapa atualizado: " + cadastroIdades);

        leitor.close();
    }
}