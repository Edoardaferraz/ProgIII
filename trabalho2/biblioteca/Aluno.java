package biblioteca;

public class Aluno extends Usuario {
    private static final long serialVersionUID = 1L;
    private String matricula;

    public Aluno(String cpf, String nome, String email, String matricula) {
        super(cpf, nome, email);
        setMatricula(matricula);
    }

    @Override
    public int getLimiteEmprestimosSimultaneos() {
        return 4;
    }

    @Override
    public int getDiasPrazoPadrao() {
        return 14;
    }

    @Override
    public double getValorMultaPorDia() {
        return 1.50;
    }

    @Override
    public String getCategoriaUsuario() {
        return "Aluno";
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("A matrícula do aluno é obrigatória.");
        }
        this.matricula = matricula.trim();
    }
}