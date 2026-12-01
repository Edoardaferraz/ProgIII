package biblioteca;

public class Professor extends Usuario {
    private static final long serialVersionUID = 1L;
    private String departamento;

    public Professor(String cpf, String nome, String email, String departamento) {
        super(cpf, nome, email);
        setDepartamento(departamento);
    }

    @Override
    public int getLimiteEmprestimosSimultaneos() {
        return 5;
    }

    @Override
    public int getDiasPrazoPadrao() {
        return 21;
    }

    @Override
    public double getValorMultaPorDia() {
        return 2.00;
    }

    @Override
    public String getCategoriaUsuario() {
        return "Professor";
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamento do professor é obrigatório.");
        }
        this.departamento = departamento.trim();
    }
}