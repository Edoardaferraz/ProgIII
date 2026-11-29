import java.util.Scanner;

public class exercicio7 {
    static int totalAceitos = 0;
    static int totalRejeitados = 0;

    static void validarNome(String nomeEstudante) throws IllegalArgumentException {
        if (nomeEstudante == null || nomeEstudante.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do estudante não pode ficar em branco.");
        }
    }

    static int validarIdade(String idadeTexto) throws IllegalArgumentException {
        int idadeValor = Integer.parseInt(idadeTexto.trim());
        if (idadeValor < 0) {
            throw new IllegalArgumentException("Idade inválida: não é permitido informar idade negativa.");
        }
        return idadeValor;
    }

    static double validarNota(String notaTexto) throws IllegalArgumentException {
        double notaValor = Double.parseDouble(notaTexto.trim());
        if (notaValor < 0 || notaValor > 10) {
            throw new IllegalArgumentException("Nota inválida: o valor deve estar entre 0 e 10.");
        }
        return notaValor;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String novaEntrada = "s";

        while (novaEntrada.equalsIgnoreCase("s")) {
            System.out.println("\n=== Novo Cadastro de Estudante ===");
            System.out.print("Nome completo: ");
            String nomeEstudante = leitor.nextLine();

            System.out.print("Idade: ");
            String idadeTexto = leitor.nextLine();

            System.out.print("Nota (0 a 10): ");
            String notaTexto = leitor.nextLine();

            try {
                validarNome(nomeEstudante);
                int idadeValidada = validarIdade(idadeTexto);
                double notaValidada = validarNota(notaTexto);

                System.out.println("Status: ACEITO -> " + nomeEstudante.trim() +
                        " | Idade: " + idadeValidada +
                        " | Nota: " + notaValidada);
                totalAceitos++;
            } catch (NumberFormatException erroNumero) {
                System.out.println("Status: REJEITADO -> Idade e nota precisam ser valores numéricos válidos.");
                totalRejeitados++;
            } catch (IllegalArgumentException erroRegra) {
                System.out.println("Status: REJEITADO -> " + erroRegra.getMessage());
                totalRejeitados++;
            } finally {
                System.out.println("Finalizando tentativa de cadastro.");
            }

            System.out.print("Registrar outro estudante? (s/n): ");
            novaEntrada = leitor.nextLine().trim();
        }

        System.out.println("\n=== Resumo Final ===");
        System.out.println("Cadastros aceitos: " + totalAceitos);
        System.out.println("Cadastros rejeitados: " + totalRejeitados);

        leitor.close();
    }
}