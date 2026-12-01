package biblioteca;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

public class Emprestimo implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int MAX_RENOVACOES = 2;

    private String id;
    private ItemAcervo item;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucaoReal;
    private boolean devolvido;
    private double multaCobrada;
    private int quantidadeRenovacoes;

    public Emprestimo(ItemAcervo item, Usuario usuario, LocalDate dataEmprestimo, int diasPrazo) {
        if (item == null || usuario == null || dataEmprestimo == null || diasPrazo <= 0) {
            throw new IllegalArgumentException("Dados inválidos para o empréstimo.");
        }
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.item = item;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(diasPrazo);
        this.dataDevolucaoReal = null;
        this.devolvido = false;
        this.multaCobrada = 0.0;
        this.quantidadeRenovacoes = 0;
    }

    public boolean isAtivo() {
        return !devolvido;
    }

    public long getDiasAtraso() {
        return calcularDiasAtraso(LocalDate.now());
    }

    public boolean isAtrasado() {
        return getDiasAtraso() > 0;
    }

    public long calcularDiasAtraso(LocalDate dataReferencia) {
        LocalDate base = devolvido && dataDevolucaoReal != null ? dataDevolucaoReal : dataReferencia;
        if (base == null) {
            base = LocalDate.now();
        }
        return Math.max(0, ChronoUnit.DAYS.between(dataPrevistaDevolucao, base));
    }

    public double calcularMultaAtual(LocalDate dataReferencia) {
        long dias = calcularDiasAtraso(dataReferencia);
        return dias > 0 ? usuario.calcularMulta(dias) : 0.0;
    }

    public void renovar() throws RegraNegocioException {
        if (devolvido) {
            throw new RegraNegocioException("Empréstimo já devolvido não pode ser renovado.");
        }
        if (isAtrasado()) {
            throw new RegraNegocioException("Empréstimo em atraso não pode ser renovado.");
        }
        if (item.temFilaEspera()) {
            throw new RegraNegocioException("Item possui reserva/fila de espera e não pode ser renovado.");
        }
        if (quantidadeRenovacoes >= MAX_RENOVACOES) {
            throw new RegraNegocioException("Limite de " + MAX_RENOVACOES + " renovações atingido.");
        }
        quantidadeRenovacoes++;
        dataPrevistaDevolucao = dataPrevistaDevolucao.plusDays(usuario.getDiasPrazoPadrao());
    }

    public double finalizarDevolucao(LocalDate dataDevolucao) throws RegraNegocioException {
        if (devolvido) {
            throw new RegraNegocioException("Este empréstimo já foi devolvido.");
        }
        LocalDate dataFinal = dataDevolucao != null ? dataDevolucao : LocalDate.now();
        if (dataFinal.isBefore(dataEmprestimo)) {
            throw new RegraNegocioException("A data de devolução não pode ser anterior à data do empréstimo.");
        }

        this.dataDevolucaoReal = dataFinal;
        this.devolvido = true;
        this.multaCobrada = calcularMultaAtual(dataFinal);

        if (this.multaCobrada > 0) {
            usuario.adicionarMulta(this.multaCobrada);
        }

        item.setDisponivel(!item.temFilaEspera());
        return this.multaCobrada;
    }

    public String getId() {
        return id;
    }

    public ItemAcervo getItem() {
        return item;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public double getMultaCobrada() {
        return multaCobrada;
    }

    public int getQuantidadeRenovacoes() {
        return quantidadeRenovacoes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Emprestimo)) return false;
        Emprestimo that = (Emprestimo) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}