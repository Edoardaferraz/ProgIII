package biblioteca;

public class Tese extends ItemAcervo {
    private static final long serialVersionUID = 1L;
    private String instituicao;

    public Tese(String codigo, String titulo, String autor, String categoria, String instituicao) {
        super(codigo, titulo, autor, categoria);
        setInstituicao(instituicao);
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 21;
    }

    @Override
    public String getTipoItem() {
        return "Tese";
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        if (instituicao == null || instituicao.trim().isEmpty()) {
            throw new IllegalArgumentException("A instituição da tese é obrigatória.");
        }
        this.instituicao = instituicao.trim();
    }
}