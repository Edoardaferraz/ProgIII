import java.util.HashSet;
import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        HashSet<String> conjuntoPalavras = new HashSet<>();

        while (true) {
            System.out.print("Informe uma palavra (ou digite 'fim' para encerrar): ");
            String termo = leitor.nextLine();
            if ("fim".equals(termo)) {
                break;
            }
            conjuntoPalavras.add(termo);
        }

        System.out.println("\nPalavras únicas registradas:");
        for (String termo : conjuntoPalavras) {
            System.out.println("  * " + termo);
        }

        if (conjuntoPalavras.contains("Java")) {
            System.out.println("\nA palavra \"Java\" está presente no conjunto.");
        } else {
            System.out.println("\nA palavra \"Java\" não foi digitada.");
        }

        System.out.println("Quantidade de palavras distintas: " + conjuntoPalavras.size());

        leitor.close();
    }
}