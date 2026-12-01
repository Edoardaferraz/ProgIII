package biblioteca;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public abstract class ItemAcervo implements Serializable, Pesquisavel {
    private static final long serialVersionUID = 1L;

    private String codigo;
    private String titulo;
    private String autor;
    private String categoria;
    private boolean disponivel;
    private int totalEmprestimos;
    private Queue<String> filaEspera;

    public ItemAcervo(String codigo, String titulo, String autor, String categoria) {
        setCodigo(codigo);
        setTitulo(titulo);
        setAutor(autor);
        setCategoria(categoria);
        this.disponivel = true;
        this.totalEmprestimos = 0;
        this.filaEspera = new LinkedList<>();
    }

    public abstract int calcularPrazoEmprestimo();

    public abstract String getTipoItem();

    @Override
    public boolean correspondeBusca(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return true;
        }
        String busca = termo.trim().toLowerCase();
        return codigo.toLowerCase().contains(busca)
                || titulo.toLowerCase().contains(busca)
                || autor.toLowerCase().contains(busca)
                || categoria.toLowerCase().contains(busca);
    }

    public void registrarNovoEmprestimo() {
        this.disponivel = false;
        this.totalEmprestimos++;
    }

    public void adicionarNaFila(String cpfUsuario) throws RegraNegocioException {
        if (disponivel) {
            throw new RegraNegocioException("O item já está disponível; realize o empréstimo diretamente.");
        }
        if (filaEspera.contains(cpfUsuario)) {
            throw new RegraNegocioException("Este usuário já está na fila de espera deste item.");
        }
        filaEspera.add(cpfUsuario);
    }

    public String proximoDaFila() {
        return filaEspera.poll();
    }

    public boolean temFilaEspera() {
        return !filaEspera.isEmpty();
    }

    public int tamanhoFilaEspera() {
        return filaEspera.size();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do item é obrigatório.");
        }
        this.codigo = codigo.trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do item é obrigatório.");
        }
        this.titulo = titulo.trim();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor do item é obrigatório.");
        }
        this.autor = autor.trim();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("A categoria do item é obrigatória.");
        }
        this.categoria = categoria.trim();
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public int getTotalEmprestimos() {
        return totalEmprestimos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemAcervo)) return false;
        ItemAcervo that = (ItemAcervo) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}