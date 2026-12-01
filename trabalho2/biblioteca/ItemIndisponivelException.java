package biblioteca;

public class ItemIndisponivelException extends RegraNegocioException {
    private static final long serialVersionUID = 1L;

    public ItemIndisponivelException(String mensagem) {
        super(mensagem);
    }
}