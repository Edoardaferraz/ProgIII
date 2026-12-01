package biblioteca;

import java.io.Serializable;
import java.util.Objects;

public abstract class Usuario implements Serializable, Multavel {
    private static final long serialVersionUID = 1L;

    private String cpf;
    private String nome;
    private String email;
    private double multaPendente;

    public Usuario(String cpf, String nome, String email) {
        setCpf(cpf);
        setNome(nome);
        setEmail(email);
        this.multaPendente = 0.0;
    }

    public abstract int getLimiteEmprestimosSimultaneos();

    public abstract int getDiasPrazoPadrao();

    public abstract double getValorMultaPorDia();

    public abstract String getCategoriaUsuario();

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return diasAtraso * getValorMultaPorDia();
    }

    public static boolean validarCpf(String cpf) {
        if (cpf == null) return false;
        String numeros = cpf.replaceAll("\\D", "");
        if (numeros.length() != 11) return false;
        if (numeros.matches("(\\d)\\1{10}")) return false;

        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            soma1 += (numeros.charAt(i) - '0') * (10 - i);
        }
        int digito1 = 11 - (soma1 % 11);
        if (digito1 >= 10) digito1 = 0;

        int soma2 = 0;
        for (int i = 0; i < 10; i++) {
            soma2 += (numeros.charAt(i) - '0') * (11 - i);
        }
        int digito2 = 11 - (soma2 % 11);
        if (digito2 >= 10) digito2 = 0;

        return digito1 == (numeros.charAt(9) - '0') && digito2 == (numeros.charAt(10) - '0');
    }

    public static boolean validarEmail(String email) {
        if (email == null) return false;
        return email.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (!validarCpf(cpf)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        this.cpf = cpf.replaceAll("\\D", "");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!validarEmail(email)) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
        this.email = email.trim();
    }

    public double getMultaPendente() {
        return multaPendente;
    }

    public void adicionarMulta(double valor) {
        if (valor > 0) {
            this.multaPendente += valor;
        }
    }

    public void quitarMultas() {
        this.multaPendente = 0.0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(cpf, usuario.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
}