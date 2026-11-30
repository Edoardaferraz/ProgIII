import java.io.File;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Informe o caminho do arquivo ou diretório: ");
        String caminhoInformado = leitor.nextLine();

        File recurso = new File(caminhoInformado);

        if (!recurso.exists()) {
            System.out.println("O recurso informado não existe no sistema de arquivos.");
            leitor.close();
            return;
        }

        System.out.println("Caminho absoluto: " + recurso.getAbsolutePath());

        if (recurso.isFile()) {
            System.out.println("Tipo: Arquivo");
            System.out.println("Tamanho: " + recurso.length() + " bytes");
        } else if (recurso.isDirectory()) {
            System.out.println("Tipo: Diretório");
            File[] conteudos = recurso.listFiles();

            if (conteudos == null || conteudos.length == 0) {
                System.out.println("Diretório vazio ou sem permissão de leitura.");
            } else {
                System.out.println("Itens contidos no diretório:");
                for (File entrada : conteudos) {
                    String rotulo = entrada.isDirectory() ? "[DIR]" : "[ARQ]";
                    System.out.println("  " + rotulo + " " + entrada.getName());
                }
            }
        }

        leitor.close();
    }
}