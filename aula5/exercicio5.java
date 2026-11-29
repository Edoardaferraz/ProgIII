public class exercicio5 {

    public static void validarIdade(int valorIdade) throws Exception {
        if (valorIdade < 0) {
            throw new Exception("Idade inválida: o valor não pode ser negativo.");
        }
        System.out.println("Idade válida cadastrada: " + valorIdade + " anos.");
    }

    public static void executarValidacao(int valorIdade) {
        try {
            validarIdade(valorIdade);
        } catch (Exception erro) {
            System.out.println("Falha na validação -> " + erro.getMessage());
        }
    }

    public static void main(String[] args) {
        executarValidacao(22);
        executarValidacao(-3);
        executarValidacao(0);
    }
}