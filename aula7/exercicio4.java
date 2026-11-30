import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Informe o caminho do arquivo de origem: ");
        String caminhoOrigem = leitor.nextLine();

        System.out.print("Informe o caminho do arquivo de destino: ");
        String caminhoDestino = leitor.nextLine();

        try (FileInputStream fluxoOrigem = new FileInputStream(caminhoOrigem);
             FileOutputStream fluxoDestino = new FileOutputStream(caminhoDestino)) {

            int byteLido;
            while ((byteLido = fluxoOrigem.read()) != -1) {
                fluxoDestino.write(byteLido);
            }

            System.out.println("Cópia concluída com sucesso de \"" + caminhoOrigem + "\" para \"" + caminhoDestino + "\".");
        } catch (FileNotFoundException erroCaminho) {
            System.out.println("Arquivo de origem não encontrado ou destino inválido: " + erroCaminho.getMessage());
        } catch (IOException erroIO) {
            System.out.println("Erro durante a leitura ou escrita dos bytes: " + erroIO.getMessage());
        } finally {
            leitor.close();
        }
    }
}