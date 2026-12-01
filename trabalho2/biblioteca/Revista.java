package biblioteca;

public class Revista extends ItemAcervo {
    private static final long serialVersionUID = 1L;
    private int edicao;

    public Revista(String codigo, String titulo, String autor, String categoria, int edicao) {
        super(codigo, titulo, autor, categoria);
        setEdicao(edicao);
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }

    @Override
    public String getTipoItem() {
        return "Revista";
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        if (edicao <= 0) {
            throw new IllegalArgumentException("A edição da revista deve ser maior que zero.");
        }
        this.edicao = edicao;
    }
}