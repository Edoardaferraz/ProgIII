import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Informe o caminho do arquivo de texto: ");
        String caminhoArquivo = leitor.nextLine();

        int totalLinhas = 0;
        int totalPalavras = 0;
        int totalCaracteres = 0;
        String linhaMaisLonga = "";

        try (BufferedReader leitorLinhas = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linhaAtual;
            while ((linhaAtual = leitorLinhas.readLine()) != null) {
                totalLinhas++;
                totalCaracteres += linhaAtual.length();

                String linhaSemBordas = linhaAtual.trim();
                if (!linhaSemBordas.isEmpty()) {
                    String[] palavrasLinha = linhaSemBordas.split("\\s+");
                    totalPalavras += palavrasLinha.length;
                }

                if (linhaAtual.length() > linhaMaisLonga.length()) {
                    linhaMaisLonga = linhaAtual;
                }
            }

            System.out.println("\n=== Estatísticas do Arquivo ===");
            System.out.println("Quantidade de linhas: " + totalLinhas);
            System.out.println("Quantidade de palavras: " + totalPalavras);
            System.out.println("Quantidade de caracteres: " + totalCaracteres);
            System.out.println("Linha com mais caracteres (" + linhaMaisLonga.length() + "): " + linhaMaisLonga);
        } catch (IOException erroLeitura) {
            System.out.println("Erro ao ler o arquivo: " + erroLeitura.getMessage());
        } finally {
            leitor.close();
        }
    }
}