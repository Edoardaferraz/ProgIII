import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class exercicio7 {
    static double calcularMedia(List<Double> listaNotas) {
        if (listaNotas == null || listaNotas.isEmpty()) {
            return 0.0;
        }
        double somaNotas = 0.0;
        for (double nota : listaNotas) {
            somaNotas += nota;
        }
        return somaNotas / listaNotas.size();
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Map<String, List<Double>> registroTurma = new HashMap<>();
        int escolha = 0;

        while (escolha != 6) {
            System.out.println("\n=== Registro de Notas ===");
            System.out.println("1 - Cadastrar aluno e notas");
            System.out.println("2 - Exibir média de cada aluno");
            System.out.println("3 - Listar alunos e médias");
            System.out.println("4 - Consultar aluno");
            System.out.println("5 - Remover aluno");
            System.out.println("6 - Sair");
            System.out.print("Digite a opção: ");

            escolha = Integer.parseInt(leitor.nextLine());

            switch (escolha) {
                case 1:
                    System.out.print("Informe o nome do aluno: ");
                    String nomeEstudante = leitor.nextLine();
                    registroTurma.putIfAbsent(nomeEstudante, new ArrayList<>());

                    String adicionarMais = "s";
                    while (adicionarMais.equalsIgnoreCase("s")) {
                        System.out.print("Informe uma nota para " + nomeEstudante + ": ");
                        double notaInformada = Double.parseDouble(leitor.nextLine());
                        registroTurma.get(nomeEstudante).add(notaInformada);

                        System.out.print("Deseja adicionar outra nota? (s/n): ");
                        adicionarMais = leitor.nextLine();
                    }
                    System.out.println("Registro de " + nomeEstudante + " salvo com sucesso.");
                    break;

                case 2:
                    if (registroTurma.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado ainda.");
                    } else {
                        System.out.println("Médias por aluno:");
                        for (String estudante : registroTurma.keySet()) {
                            double mediaCalculada = calcularMedia(registroTurma.get(estudante));
                            System.out.printf("  - %s: média %.2f%n", estudante, mediaCalculada);
                        }
                    }
                    break;

                case 3:
                    if (registroTurma.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado ainda.");
                    } else {
                        System.out.println("Listagem completa:");
                        for (String estudante : registroTurma.keySet()) {
                            List<Double> notasEstudante = registroTurma.get(estudante);
                            double mediaCalculada = calcularMedia(notasEstudante);
                            System.out.printf("  - %s | Notas: %s | Média: %.2f%n",
                                    estudante, notasEstudante, mediaCalculada);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Informe o nome do aluno para consulta: ");
                    String nomeBusca = leitor.nextLine();
                    if (registroTurma.containsKey(nomeBusca)) {
                        List<Double> notasEncontradas = registroTurma.get(nomeBusca);
                        double mediaEncontrada = calcularMedia(notasEncontradas);
                        System.out.printf("Aluno: %s | Notas: %s | Média: %.2f%n",
                                nomeBusca, notasEncontradas, mediaEncontrada);
                    } else {
                        System.out.println("Aviso: o aluno \"" + nomeBusca + "\" não está cadastrado.");
                    }
                    break;

                case 5:
                    System.out.print("Informe o nome do aluno para remover: ");
                    String nomeRemover = leitor.nextLine();
                    if (registroTurma.containsKey(nomeRemover)) {
                        registroTurma.remove(nomeRemover);
                        System.out.println("Aluno \"" + nomeRemover + "\" removido. Dados atualizados:");
                        if (registroTurma.isEmpty()) {
                            System.out.println("  (nenhum aluno restante na turma)");
                        } else {
                            for (String estudante : registroTurma.keySet()) {
                                List<Double> notasRestantes = registroTurma.get(estudante);
                                double mediaRestante = calcularMedia(notasRestantes);
                                System.out.printf("  - %s | Notas: %s | Média: %.2f%n",
                                        estudante, notasRestantes, mediaRestante);
                            }
                        }
                    } else {
                        System.out.println("Aviso: o aluno \"" + nomeRemover + "\" não foi encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Encerrando o registro de notas. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Escolha de 1 a 6.");
                    break;
            }
        }

        leitor.close();
    }
}