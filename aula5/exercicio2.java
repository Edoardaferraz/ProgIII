import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.println("\n--- Tentativa " + tentativa + " ---");
            System.out.print("Digite um valor inteiro (em texto): ");
            String entradaTexto = leitor.nextLine();

            try {
                int valorConvertido = Integer.parseInt(entradaTexto);
                System.out.println("Conversão concluída! Número inteiro: " + valorConvertido);
            } catch (NumberFormatException erroFormato) {
                System.out.println("Entrada inválida: \"" + entradaTexto + "\" não pode ser convertido para int.");
            } finally {
                System.out.println("Encerrando programa...");
            }
        }

        leitor.close();
    }
}