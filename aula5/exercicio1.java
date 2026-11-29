import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        for (int rodada = 1; rodada <= 3; rodada++) {
            System.out.println("\n--- Teste " + rodada + " ---");
            System.out.print("Informe o dividendo (inteiro): ");
            int dividendo = entrada.nextInt();

            System.out.print("Informe o divisor (inteiro): ");
            int divisor = entrada.nextInt();

            try {
                int quociente = dividendo / divisor;
                System.out.println("Resultado da divisão: " + quociente);
            } catch (ArithmeticException erroDivisao) {
                System.out.println("Aviso: divisão por zero não é permitida.");
            }
        }

        entrada.close();
    }
}