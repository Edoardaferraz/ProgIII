import java.util.HashSet;
import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        HashSet<String> inscritos = new HashSet<>();

        while (true) {
            System.out.print("Digite o nome do participante (ou 'fim' para encerrar): ");
            String nomeDigitado = leitor.nextLine();

            if ("fim".equals(nomeDigitado)) {
                break;
            }

            boolean adicionado = inscritos.add(nomeDigitado);
            if (adicionado) {
                System.out.println("  -> " + nomeDigitado + " registrado com sucesso.");
            } else {
                System.out.println("  -> " + nomeDigitado + " já havia sido registrado (duplicata ignorada).");
            }
        }

        System.out.println("\nParticipantes únicos confirmados:");
        for (String participante : inscritos) {
            System.out.println("  * " + participante);
        }

        System.out.println("Total de participantes distintos: " + inscritos.size());

        System.out.print("\nInforme um nome para verificar a inscrição: ");
        String nomeConsulta = leitor.nextLine();

        if (inscritos.contains(nomeConsulta)) {
            System.out.println("Resultado: " + nomeConsulta + " está inscrito no evento.");
        } else {
            System.out.println("Resultado: " + nomeConsulta + " não consta na lista de inscritos.");
        }

        leitor.close();
    }
}