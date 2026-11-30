import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Scanner;

public class exercicio7 {
    static final String CAMINHO_ARQUIVO = "alunos.txt";
    static Scanner leitor = new Scanner(System.in);

    static void cadastrarAluno() {
        System.out.print("Informe o nome do aluno: ");
        String nomeAluno = leitor.nextLine();

        System.out.print("Informe o curso: ");
        String cursoAluno = leitor.nextLine();

        System.out.print("Informe a nota: ");
        String notaTexto = leitor.nextLine();

        double notaValor;
        try {
            notaValor = Double.parseDouble(notaTexto.trim());
        } catch (NumberFormatException erroFormato) {
            System.out.println("Entrada inválida: a nota precisa ser numérica. Registro cancelado.");
            return;
        }

        try (PrintStream gravador = new PrintStream(new FileOutputStream(CAMINHO_ARQUIVO, true))) {
            gravador.println(nomeAluno + ";" + cursoAluno + ";" + notaValor);
            System.out.println("Dados de \"" + nomeAluno + "\" gravados em " + CAMINHO_ARQUIVO + ".");
        } catch (IOException erroEscrita) {
            System.out.println("Falha ao gravar no arquivo: " + erroEscrita.getMessage());
        }
    }

    static void listarRegistros() {
        File arquivoAlunos = new File(CAMINHO_ARQUIVO);
        if (!arquivoAlunos.exists()) {
            System.out.println("Aviso: o arquivo \"" + CAMINHO_ARQUIVO + "\" ainda não existe.");
            return;
        }
        if (arquivoAlunos.length() == 0) {
            System.out.println("Aviso: o arquivo \"" + CAMINHO_ARQUIVO + "\" está vazio.");
            return;
        }

        try (FileInputStream entradaBytes = new FileInputStream(arquivoAlunos);
             InputStreamReader leitorChars = new InputStreamReader(entradaBytes);
             BufferedReader leitorLinhas = new BufferedReader(leitorChars)) {

            System.out.println("\n--- Alunos Cadastrados ---");
            String linhaLida;
            while ((linhaLida = leitorLinhas.readLine()) != null) {
                String[] campos = linhaLida.split(";");
                if (campos.length >= 3) {
                    System.out.println("Aluno: " + campos[0] + " | Curso: " + campos[1] + " | Nota: " + campos[2]);
                }
            }
        } catch (IOException erroLeitura) {
            System.out.println("Falha ao ler o arquivo: " + erroLeitura.getMessage());
        }
    }

    static void exibirMediaNotas() {
        File arquivoAlunos = new File(CAMINHO_ARQUIVO);
        if (!arquivoAlunos.exists()) {
            System.out.println("Aviso: o arquivo \"" + CAMINHO_ARQUIVO + "\" ainda não existe.");
            return;
        }
        if (arquivoAlunos.length() == 0) {
            System.out.println("Aviso: o arquivo \"" + CAMINHO_ARQUIVO + "\" está vazio.");
            return;
        }

        double somaNotas = 0.0;
        int totalRegistros = 0;

        try (FileInputStream entradaBytes = new FileInputStream(arquivoAlunos);
             InputStreamReader leitorChars = new InputStreamReader(entradaBytes);
             BufferedReader leitorLinhas = new BufferedReader(leitorChars)) {

            String linhaLida;
            while ((linhaLida = leitorLinhas.readLine()) != null) {
                String[] campos = linhaLida.split(";");
                if (campos.length >= 3) {
                    somaNotas += Double.parseDouble(campos[2].trim());
                    totalRegistros++;
                }
            }

            if (totalRegistros == 0) {
                System.out.println("Nenhum registro válido encontrado para calcular a média.");
            } else {
                double mediaGeral = somaNotas / totalRegistros;
                System.out.printf("Média geral das notas (%d registros): %.2f%n", totalRegistros, mediaGeral);
            }
        } catch (IOException | NumberFormatException erroProcessamento) {
            System.out.println("Erro ao processar notas do arquivo: " + erroProcessamento.getMessage());
        }
    }

    public static void main(String[] args) {
        int escolha = 0;

        while (escolha != 4) {
            System.out.println("\n=== Cadastro de Alunos (Persistência) ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Calcular e exibir média das notas");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            escolha = Integer.parseInt(leitor.nextLine());

            switch (escolha) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    listarRegistros();
                    break;
                case 3:
                    exibirMediaNotas();
                    break;
                case 4:
                    System.out.println("Encerrando programa. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
                    break;
            }
        }

        leitor.close();
    }
}