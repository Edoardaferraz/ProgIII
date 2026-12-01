package biblioteca;

public class Livro extends ItemAcervo {
    private static final long serialVersionUID = 1L;
    private String isbn;

    public Livro(String codigo, String titulo, String autor, String categoria, String isbn) {
        super(codigo, titulo, autor, categoria);
        setIsbn(isbn);
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }

    @Override
    public String getTipoItem() {
        return "Livro";
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("O ISBN do livro é obrigatório.");
        }
        this.isbn = isbn.trim();
    }
}