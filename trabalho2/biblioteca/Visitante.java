package biblioteca;

public class Visitante extends Usuario {
    private static final long serialVersionUID = 1L;
    private String telefone;

    public Visitante(String cpf, String nome, String email) {
        this(cpf, nome, email, "Não informado");
    }

    public Visitante(String cpf, String nome, String email, String telefone) {
        super(cpf, nome, email);
        setTelefone(telefone);
    }

    @Override
    public int getLimiteEmprestimosSimultaneos() {
        return 1;
    }

    @Override
    public int getDiasPrazoPadrao() {
        return 5;
    }

    @Override
    public double getValorMultaPorDia() {
        return 1.00;
    }

    @Override
    public String getCategoriaUsuario() {
        return "Visitante";
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone do visitante é obrigatório.");
        }
        this.telefone = telefone.trim();
    }
}