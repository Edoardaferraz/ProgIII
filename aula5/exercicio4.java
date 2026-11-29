import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        String[] participantes = {"Mariana", "Lucas", "Camila", "Rafael", "Beatriz"};
        Scanner entrada = new Scanner(System.in);

        for (int rodada = 1; rodada <= 4; rodada++) {
            System.out.println("\n--- Consulta " + rodada + " (índices de 0 a " + (participantes.length - 1) + ") ---");
            System.out.print("Informe o índice desejado: ");
            int posicao = entrada.nextInt();

            try {
                System.out.println("Participante encontrado: " + participantes[posicao]);
            } catch (ArrayIndexOutOfBoundsException erroIndice) {
                System.out.println("Atenção: o índice " + posicao + " está fora dos limites do vetor.");
            }
        }

        entrada.close();
    }
}