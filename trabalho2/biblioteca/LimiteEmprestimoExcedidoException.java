package biblioteca;

public class LimiteEmprestimoExcedidoException extends RegraNegocioException {
    private static final long serialVersionUID = 1L;

    public LimiteEmprestimoExcedidoException(String mensagem) {
        super(mensagem);
    }
}