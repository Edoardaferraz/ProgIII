public class exercicio3 {
    public static double calcularRaiz(int valor) throws IllegalArgumentException {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido: números negativos não possuem raiz quadrada real.");
        }
        return Math.sqrt(valor);
    }

    public static void main(String[] args) {
        int[] valoresTeste = {0, 25, -9};

        for (int entrada : valoresTeste) {
            try {
                double raiz = calcularRaiz(entrada);
                System.out.println("Raiz quadrada de " + entrada + " -> " + raiz);
            } catch (IllegalArgumentException erroArgumento) {
                System.out.println("Falha ao calcular para " + entrada + ": " + erroArgumento.getMessage());
            }
        }
    }
}