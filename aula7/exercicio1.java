import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Informe o caminho do arquivo: ");
        String caminhoTexto = teclado.nextLine();

        try (FileInputStream entradaArquivo = new FileInputStream(caminhoTexto);
             InputStreamReader decodificadorChars = new InputStreamReader(entradaArquivo);
             BufferedReader leitorLinhas = new BufferedReader(decodificadorChars)) {

            System.out.println("\n--- Leitura do arquivo ---");
            String linha;
            while ((linha = leitorLinhas.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException erroLeitura) {
            System.out.println("Falha ao abrir ou ler o arquivo: " + erroLeitura.getMessage());
        } finally {
            teclado.close();
        }
    }
}