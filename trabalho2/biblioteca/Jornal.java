package biblioteca;

public class Jornal extends ItemAcervo {
    private static final long serialVersionUID = 1L;
    private String dataPublicacao;

    public Jornal(String codigo, String titulo, String autor, String categoria, String dataPublicacao) {
        super(codigo, titulo, autor, categoria);
        setDataPublicacao(dataPublicacao);
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 4;
    }

    @Override
    public String getTipoItem() {
        return "Jornal";
    }

    public String getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(String dataPublicacao) {
        if (dataPublicacao == null || dataPublicacao.trim().isEmpty()) {
            throw new IllegalArgumentException("A data de publicação do jornal é obrigatória.");
        }
        this.dataPublicacao = dataPublicacao.trim();
    }
}