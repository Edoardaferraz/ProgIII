package biblioteca;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BibliotecaService implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String ARQUIVO_DADOS = "biblioteca_dados.ser";

    private Map<String, ItemAcervo> acervo;
    private Map<String, Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public BibliotecaService() {
        this.acervo = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.emprestimos = new ArrayList<>();
    }

    // --- RF01: Acervo ---

    public void cadastrarItem(ItemAcervo item) throws RegraNegocioException {
        if (item == null) {
            throw new IllegalArgumentException("Item inválido.");
        }
        if (acervo.containsKey(item.getCodigo())) {
            throw new RegraNegocioException("Já existe um item com o código: " + item.getCodigo());
        }
        acervo.put(item.getCodigo(), item);
    }

    public void editarItem(String codigo, String titulo, String autor, String categoria) throws RegraNegocioException {
        ItemAcervo item = buscarItemPorCodigo(codigo);
        item.setTitulo(titulo);
        item.setAutor(autor);
        item.setCategoria(categoria);
    }

    public void excluirItem(String codigo) throws RegraNegocioException {
        ItemAcervo item = buscarItemPorCodigo(codigo);
        boolean ativo = emprestimos.stream()
                .anyMatch(e -> e.isAtivo() && e.getItem().getCodigo().equals(item.getCodigo()));
        if (ativo) {
            throw new RegraNegocioException("Não é possível excluir um item com empréstimo ativo.");
        }
        acervo.remove(item.getCodigo());
    }

    public ItemAcervo buscarItemPorCodigo(String codigo) throws RegraNegocioException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new RegraNegocioException("Informe o código do item.");
        }
        ItemAcervo item = acervo.get(codigo.trim());
        if (item == null) {
            throw new RegraNegocioException("Item não encontrado: " + codigo.trim());
        }
        return item;
    }

    public List<ItemAcervo> pesquisarItens(String termo, String tipoFiltro, boolean apenasDisponiveis) {
        return acervo.values().stream()
                .filter(item -> item.correspondeBusca(termo))
                .filter(item -> tipoFiltro == null || tipoFiltro.equals("Todos") || item.getTipoItem().equalsIgnoreCase(tipoFiltro))
                .filter(item -> !apenasDisponiveis || item.isDisponivel())
                .sorted(Comparator.comparing(ItemAcervo::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // --- RF02: Usuários ---

    public void cadastrarUsuario(Usuario usuario) throws RegraNegocioException {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário inválido.");
        }
        if (usuarios.containsKey(usuario.getCpf())) {
            throw new RegraNegocioException("Já existe um usuário com o CPF: " + usuario.getCpf());
        }
        usuarios.put(usuario.getCpf(), usuario);
    }

    public void editarUsuario(String cpf, String nome, String email) throws RegraNegocioException {
        Usuario usuario = buscarUsuarioPorCpf(cpf);
        usuario.setNome(nome);
        usuario.setEmail(email);
    }

    public void excluirUsuario(String cpf) throws RegraNegocioException {
        Usuario usuario = buscarUsuarioPorCpf(cpf);
        if (contarEmprestimosAtivosUsuario(usuario.getCpf()) > 0) {
            throw new RegraNegocioException("Usuário possui empréstimos ativos.");
        }
        if (usuario.getMultaPendente() > 0) {
            throw new RegraNegocioException("Usuário possui multa pendente.");
        }
        usuarios.remove(usuario.getCpf());
    }

    public Usuario buscarUsuarioPorCpf(String cpf) throws RegraNegocioException {
        if (cpf == null) {
            throw new RegraNegocioException("Informe o CPF.");
        }
        String cpfLimpo = cpf.replaceAll("\\D", "");
        Usuario usuario = usuarios.get(cpfLimpo);
        if (usuario == null) {
            throw new RegraNegocioException("Usuário não encontrado: " + cpf);
        }
        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios.values().stream()
                .sorted(Comparator.comparing(Usuario::getNome, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public void quitarMultaUsuario(String cpf) throws RegraNegocioException {
        Usuario usuario = buscarUsuarioPorCpf(cpf);
        if (usuario.getMultaPendente() <= 0) {
            throw new RegraNegocioException("Usuário não possui multas pendentes.");
        }
        usuario.quitarMultas();
    }

    // --- RF03 a RF06: Empréstimo, Devolução, Renovação e Fila de Espera ---

    public int contarEmprestimosAtivosUsuario(String cpf) {
        String cpfLimpo = cpf == null ? "" : cpf.replaceAll("\\D", "");
        return (int) emprestimos.stream()
                .filter(e -> e.isAtivo() && e.getUsuario().getCpf().equals(cpfLimpo))
                .count();
    }

    public Emprestimo registrarEmprestimo(String cpfUsuario, String codigoItem) throws RegraNegocioException {
        return realizarEmprestimo(codigoItem, cpfUsuario, LocalDate.now());
    }

    public Emprestimo realizarEmprestimo(String codigoItem, String cpfUsuario, LocalDate dataEmprestimo)
            throws RegraNegocioException {
        ItemAcervo item = buscarItemPorCodigo(codigoItem);
        Usuario usuario = buscarUsuarioPorCpf(cpfUsuario);

        if (usuario.getMultaPendente() > 0) {
            throw new RegraNegocioException(String.format(
                    "Empréstimo bloqueado: %s possui multa pendente de R$ %.2f.",
                    usuario.getNome(), usuario.getMultaPendente()
            ));
        }

        int ativos = contarEmprestimosAtivosUsuario(usuario.getCpf());
        if (ativos >= usuario.getLimiteEmprestimosSimultaneos()) {
            throw new LimiteEmprestimoExcedidoException(String.format(
                    "Limite de empréstimos excedido para %s (%d/%d).",
                    usuario.getNome(), ativos, usuario.getLimiteEmprestimosSimultaneos()
            ));
        }

        if (!item.isDisponivel()) {
            throw new ItemIndisponivelException(String.format(
                    "Item \"%s\" indisponível. Fila de espera: %d.",
                    item.getTitulo(), item.tamanhoFilaEspera()
            ));
        }

        LocalDate dataBase = dataEmprestimo != null ? dataEmprestimo : LocalDate.now();
        int prazo = Math.min(item.calcularPrazoEmprestimo(), usuario.getDiasPrazoPadrao());

        Emprestimo emprestimo = new Emprestimo(item, usuario, dataBase, prazo);
        item.registrarNovoEmprestimo();
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public double registrarDevolucao(String idEmprestimo) throws RegraNegocioException {
        Emprestimo emp = buscarEmprestimoPorId(idEmprestimo);
        return emp.finalizarDevolucao(LocalDate.now());
    }

    public void renovarEmprestimo(String idEmprestimo) throws RegraNegocioException {
        Emprestimo emp = buscarEmprestimoPorId(idEmprestimo);
        emp.renovar();
    }

    public void reservarItem(String cpfUsuario, String codigoItem) throws RegraNegocioException {
        ItemAcervo item = buscarItemPorCodigo(codigoItem);
        Usuario usuario = buscarUsuarioPorCpf(cpfUsuario);
        item.adicionarNaFila(usuario.getCpf());
    }

    private Emprestimo buscarEmprestimoPorId(String idEmprestimo) throws RegraNegocioException {
        if (idEmprestimo == null || idEmprestimo.trim().isEmpty()) {
            throw new RegraNegocioException("Informe o ID do empréstimo.");
        }
        String alvo = idEmprestimo.trim();
        return emprestimos.stream()
                .filter(e -> e.getId().equalsIgnoreCase(alvo))
                .findFirst()
                .orElseThrow(() -> new RegraNegocioException("Empréstimo não encontrado: " + alvo));
    }

    public List<Emprestimo> listarEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    // --- RF07: Relatórios ---

    public List<Emprestimo> relatorioItensEmprestados() {
        return emprestimos.stream()
                .filter(Emprestimo::isAtivo)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> relatorioEmprestimosEmAtraso() {
        return emprestimos.stream()
                .filter(e -> e.isAtivo() && e.isAtrasado())
                .collect(Collectors.toList());
    }

    public List<Emprestimo> relatorioHistoricoPorUsuario(String cpf) throws RegraNegocioException {
        Usuario usuario = buscarUsuarioPorCpf(cpf);
        return emprestimos.stream()
                .filter(e -> e.getUsuario().getCpf().equals(usuario.getCpf()))
                .collect(Collectors.toList());
    }

    public List<ItemAcervo> relatorioItensMaisEmprestados() {
        return acervo.values().stream()
                .sorted(Comparator.comparingInt(ItemAcervo::getTotalEmprestimos).reversed()
                        .thenComparing(ItemAcervo::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // --- RF08: Persistência em Arquivo (.ser) ---

    public void salvarDados() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(this);
        }
    }

    public static BibliotecaService carregarDados() throws IOException, ClassNotFoundException {
        File arquivo = new File(ARQUIVO_DADOS);
        if (!arquivo.exists()) {
            return new BibliotecaService();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            Object obj = ois.readObject();
            if (obj instanceof BibliotecaService) {
                return (BibliotecaService) obj;
            }
            throw new IOException("Arquivo de dados inválido.");
        }
    }
}