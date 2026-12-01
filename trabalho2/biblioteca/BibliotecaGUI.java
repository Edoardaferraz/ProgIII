package biblioteca;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class BibliotecaGUI extends JFrame {
    private BibliotecaService service;

    private DefaultTableModel modeloAcervo;
    private JTable tabelaAcervo;
    private JTextField txtBusca;
    private JComboBox<String> cmbTipoFiltro;
    private JCheckBox chkDisponiveis;

    private DefaultTableModel modeloUsuarios;
    private JTable tabelaUsuarios;

    private DefaultTableModel modeloEmprestimos;
    private JTable tabelaEmprestimos;

    private JTextArea areaRelatorio;
    private JTextField txtCpfHistorico;

    public BibliotecaGUI() {
        super("Sistema de Biblioteca - PROG3");
        carregarAoIniciar();
        configurarJanela();
        montarInterface();
        atualizarTabelas();
    }

    private void carregarAoIniciar() {
        try {
            service = BibliotecaService.carregarDados();
        } catch (IOException | ClassNotFoundException e) {
            service = new BibliotecaService();
        }
    }

    private void salvarAoFechar() {
        try {
            service.salvarDados();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar dados: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void configurarJanela() {
        setSize(980, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salvarAoFechar();
                dispose();
                System.exit(0);
            }
        });
    }

    private void montarInterface() {
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Acervo", criarAbaAcervo());
        abas.addTab("Usuários", criarAbaUsuarios());
        abas.addTab("Empréstimos", criarAbaEmprestimos());
        abas.addTab("Relatórios", criarAbaRelatorios());

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalvar = new JButton("Salvar Dados");
        btnSalvar.addActionListener(e -> {
            salvarAoFechar();
            JOptionPane.showMessageDialog(this, "Dados salvos em " + BibliotecaService.ARQUIVO_DADOS);
        });
        rodape.add(btnSalvar);

        setLayout(new BorderLayout());
        add(abas, BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
    }

    // --- Aba Acervo ---

    private JPanel criarAbaAcervo() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBusca = new JTextField(16);
        cmbTipoFiltro = new JComboBox<>(new String[]{"Todos", "Livro", "Revista", "Jornal", "Tese"});
        chkDisponiveis = new JCheckBox("Apenas disponíveis");

        JButton btnBuscar = new JButton("Pesquisar");
        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        btnBuscar.addActionListener(e -> atualizarTabelaAcervo());
        chkDisponiveis.addActionListener(e -> atualizarTabelaAcervo());
        btnCadastrar.addActionListener(e -> cadastrarItemDialog());
        btnEditar.addActionListener(e -> editarItemDialog());
        btnExcluir.addActionListener(e -> excluirItemSelecionado());

        topo.add(new JLabel("Busca:"));
        topo.add(txtBusca);
        topo.add(new JLabel("Tipo:"));
        topo.add(cmbTipoFiltro);
        topo.add(chkDisponiveis);
        topo.add(btnBuscar);
        topo.add(btnCadastrar);
        topo.add(btnEditar);
        topo.add(btnExcluir);

        modeloAcervo = new DefaultTableModel(
                new Object[]{"Código", "Tipo", "Título", "Autor", "Categoria", "Prazo (d)", "Status", "Fila"},
                0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabelaAcervo = new JTable(modeloAcervo);
        tabelaAcervo.setAutoCreateRowSorter(true);

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabelaAcervo), BorderLayout.CENTER);
        return painel;
    }

    private void cadastrarItemDialog() {
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Livro", "Revista", "Jornal", "Tese"});
        JTextField txtCodigo = new JTextField();
        JTextField txtTitulo = new JTextField();
        JTextField txtAutor = new JTextField();
        JTextField txtCategoria = new JTextField();
        JTextField txtExtra = new JTextField();
        JLabel lblExtra = new JLabel("ISBN:");

        cmbTipo.addActionListener(e -> {
            String tipo = (String) cmbTipo.getSelectedItem();
            if ("Livro".equals(tipo)) lblExtra.setText("ISBN:");
            else if ("Revista".equals(tipo)) lblExtra.setText("Edição:");
            else if ("Jornal".equals(tipo)) lblExtra.setText("Data Publicação:");
            else lblExtra.setText("Instituição:");
        });

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Tipo:"));
        form.add(cmbTipo);
        form.add(new JLabel("Código:"));
        form.add(txtCodigo);
        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(new JLabel("Autor:"));
        form.add(txtAutor);
        form.add(new JLabel("Categoria:"));
        form.add(txtCategoria);
        form.add(lblExtra);
        form.add(txtExtra);

        if (JOptionPane.showConfirmDialog(this, form, "Cadastrar Item", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String tipo = (String) cmbTipo.getSelectedItem();
            ItemAcervo item;
            if ("Livro".equals(tipo)) {
                item = new Livro(txtCodigo.getText(), txtTitulo.getText(), txtAutor.getText(), txtCategoria.getText(), txtExtra.getText());
            } else if ("Revista".equals(tipo)) {
                item = new Revista(txtCodigo.getText(), txtTitulo.getText(), txtAutor.getText(), txtCategoria.getText(), Integer.parseInt(txtExtra.getText().trim()));
            } else if ("Jornal".equals(tipo)) {
                item = new Jornal(txtCodigo.getText(), txtTitulo.getText(), txtAutor.getText(), txtCategoria.getText(), txtExtra.getText());
            } else {
                item = new Tese(txtCodigo.getText(), txtTitulo.getText(), txtAutor.getText(), txtCategoria.getText(), txtExtra.getText());
            }
            service.cadastrarItem(item);
            salvarAoFechar();
            atualizarTabelaAcervo();
            JOptionPane.showMessageDialog(this, "Item cadastrado com sucesso!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edição deve ser um número inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editarItemDialog() {
        int linha = tabelaAcervo.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um item na tabela.");
            return;
        }
        int modelRow = tabelaAcervo.convertRowIndexToModel(linha);
        String codigo = modeloAcervo.getValueAt(modelRow, 0).toString();
        String tituloAtual = modeloAcervo.getValueAt(modelRow, 2).toString();
        String autorAtual = modeloAcervo.getValueAt(modelRow, 3).toString();
        String catAtual = modeloAcervo.getValueAt(modelRow, 4).toString();

        JTextField txtTitulo = new JTextField(tituloAtual);
        JTextField txtAutor = new JTextField(autorAtual);
        JTextField txtCategoria = new JTextField(catAtual);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(new JLabel("Autor:"));
        form.add(txtAutor);
        form.add(new JLabel("Categoria:"));
        form.add(txtCategoria);

        if (JOptionPane.showConfirmDialog(this, form, "Editar Item (" + codigo + ")", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            service.editarItem(codigo, txtTitulo.getText(), txtAutor.getText(), txtCategoria.getText());
            salvarAoFechar();
            atualizarTabelaAcervo();
            JOptionPane.showMessageDialog(this, "Item atualizado!");
        } catch (IllegalArgumentException | RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void excluirItemSelecionado() {
        int linha = tabelaAcervo.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um item na tabela.");
            return;
        }
        int modelRow = tabelaAcervo.convertRowIndexToModel(linha);
        String codigo = modeloAcervo.getValueAt(modelRow, 0).toString();
        try {
            service.excluirItem(codigo);
            salvarAoFechar();
            atualizarTabelaAcervo();
            JOptionPane.showMessageDialog(this, "Item excluído!");
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void atualizarTabelaAcervo() {
        modeloAcervo.setRowCount(0);
        String termo = txtBusca != null ? txtBusca.getText() : "";
        String tipo = cmbTipoFiltro != null ? (String) cmbTipoFiltro.getSelectedItem() : "Todos";
        boolean disp = chkDisponiveis != null && chkDisponiveis.isSelected();

        for (ItemAcervo item : service.pesquisarItens(termo, tipo, disp)) {
            modeloAcervo.addRow(new Object[]{
                    item.getCodigo(),
                    item.getTipoItem(),
                    item.getTitulo(),
                    item.getAutor(),
                    item.getCategoria(),
                    item.calcularPrazoEmprestimo(),
                    item.isDisponivel() ? "Disponível" : "Indisponível",
                    item.tamanhoFilaEspera()
            });
        }
    }

    // --- Aba Usuários ---

    private JPanel criarAbaUsuarios() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnQuitar = new JButton("Quitar Multa");

        btnCadastrar.addActionListener(e -> cadastrarUsuarioDialog());
        btnEditar.addActionListener(e -> editarUsuarioDialog());
        btnExcluir.addActionListener(e -> excluirUsuarioSelecionado());
        btnQuitar.addActionListener(e -> quitarMultaSelecionada());

        topo.add(btnCadastrar);
        topo.add(btnEditar);
        topo.add(btnExcluir);
        topo.add(btnQuitar);

        modeloUsuarios = new DefaultTableModel(
                new Object[]{"CPF", "Categoria", "Nome", "E-mail", "Limite", "Ativos", "Multa (R$)"},
                0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabelaUsuarios = new JTable(modeloUsuarios);
        tabelaUsuarios.setAutoCreateRowSorter(true);

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabelaUsuarios), BorderLayout.CENTER);
        return painel;
    }

    private void cadastrarUsuarioDialog() {
        JComboBox<String> cmbCat = new JComboBox<>(new String[]{"Aluno", "Professor", "Visitante"});
        JTextField txtCpf = new JTextField();
        JTextField txtNome = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtExtra = new JTextField();
        JLabel lblExtra = new JLabel("Matrícula:");

        cmbCat.addActionListener(e -> {
            String cat = (String) cmbCat.getSelectedItem();
            if ("Aluno".equals(cat)) lblExtra.setText("Matrícula:");
            else if ("Professor".equals(cat)) lblExtra.setText("Departamento:");
            else lblExtra.setText("Telefone:");
        });

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Categoria:"));
        form.add(cmbCat);
        form.add(new JLabel("CPF:"));
        form.add(txtCpf);
        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("E-mail:"));
        form.add(txtEmail);
        form.add(lblExtra);
        form.add(txtExtra);

        if (JOptionPane.showConfirmDialog(this, form, "Cadastrar Usuário", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String cat = (String) cmbCat.getSelectedItem();
            Usuario u;
            if ("Aluno".equals(cat)) {
                u = new Aluno(txtCpf.getText(), txtNome.getText(), txtEmail.getText(), txtExtra.getText());
            } else if ("Professor".equals(cat)) {
                u = new Professor(txtCpf.getText(), txtNome.getText(), txtEmail.getText(), txtExtra.getText());
            } else {
                u = new Visitante(txtCpf.getText(), txtNome.getText(), txtEmail.getText(), txtExtra.getText());
            }
            service.cadastrarUsuario(u);
            salvarAoFechar();
            atualizarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
        } catch (IllegalArgumentException | RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void editarUsuarioDialog() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário.");
            return;
        }
        int modelRow = tabelaUsuarios.convertRowIndexToModel(linha);
        String cpf = modeloUsuarios.getValueAt(modelRow, 0).toString();
        String nomeAtual = modeloUsuarios.getValueAt(modelRow, 2).toString();
        String emailAtual = modeloUsuarios.getValueAt(modelRow, 3).toString();

        JTextField txtNome = new JTextField(nomeAtual);
        JTextField txtEmail = new JTextField(emailAtual);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("E-mail:"));
        form.add(txtEmail);

        if (JOptionPane.showConfirmDialog(this, form, "Editar Usuário (" + cpf + ")", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            service.editarUsuario(cpf, txtNome.getText(), txtEmail.getText());
            salvarAoFechar();
            atualizarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuário atualizado!");
        } catch (IllegalArgumentException | RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void excluirUsuarioSelecionado() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário.");
            return;
        }
        int modelRow = tabelaUsuarios.convertRowIndexToModel(linha);
        String cpf = modeloUsuarios.getValueAt(modelRow, 0).toString();
        try {
            service.excluirUsuario(cpf);
            salvarAoFechar();
            atualizarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuário excluído!");
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void quitarMultaSelecionada() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário.");
            return;
        }
        int modelRow = tabelaUsuarios.convertRowIndexToModel(linha);
        String cpf = modeloUsuarios.getValueAt(modelRow, 0).toString();
        try {
            service.quitarMultaUsuario(cpf);
            salvarAoFechar();
            atualizarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Multa quitada!");
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void atualizarTabelaUsuarios() {
        modeloUsuarios.setRowCount(0);
        for (Usuario u : service.listarUsuarios()) {
            modeloUsuarios.addRow(new Object[]{
                    u.getCpf(),
                    u.getCategoriaUsuario(),
                    u.getNome(),
                    u.getEmail(),
                    u.getLimiteEmprestimosSimultaneos(),
                    service.contarEmprestimosAtivosUsuario(u.getCpf()),
                    String.format("%.2f", u.getMultaPendente())
            });
        }
    }

    // --- Aba Empréstimos ---

    private JPanel criarAbaEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtCpf = new JTextField(12);
        JTextField txtCodigo = new JTextField(10);
        JTextField txtIdEmp = new JTextField(9);

        JButton btnEmprestar = new JButton("Emprestar");
        JButton btnReservar = new JButton("Reservar (Fila)");
        JButton btnDevolver = new JButton("Devolver");
        JButton btnRenovar = new JButton("Renovar");

        btnEmprestar.addActionListener(e -> {
            try {
                Emprestimo emp = service.registrarEmprestimo(txtCpf.getText(), txtCodigo.getText());
                salvarAoFechar();
                atualizarTabelas();
                JOptionPane.showMessageDialog(this, "Empréstimo #" + emp.getId() + " registrado. Devolução prevista: " + emp.getDataPrevistaDevolucao());
            } catch (RegraNegocioException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnReservar.addActionListener(e -> {
            try {
                service.reservarItem(txtCpf.getText(), txtCodigo.getText());
                salvarAoFechar();
                atualizarTabelaAcervo();
                JOptionPane.showMessageDialog(this, "Usuário adicionado à fila de espera!");
            } catch (RegraNegocioException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnDevolver.addActionListener(e -> {
            try {
                double multa = service.registrarDevolucao(txtIdEmp.getText());
                salvarAoFechar();
                atualizarTabelas();
                JOptionPane.showMessageDialog(this, multa > 0
                        ? String.format("Devolvido com multa de R$ %.2f", multa)
                        : "Devolvido sem multa.");
            } catch (RegraNegocioException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnRenovar.addActionListener(e -> {
            try {
                service.renovarEmprestimo(txtIdEmp.getText());
                salvarAoFechar();
                atualizarTabelaEmprestimos();
                JOptionPane.showMessageDialog(this, "Empréstimo renovado!");
            } catch (RegraNegocioException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        topo.add(new JLabel("CPF:"));
        topo.add(txtCpf);
        topo.add(new JLabel("Cód. Item:"));
        topo.add(txtCodigo);
        topo.add(btnEmprestar);
        topo.add(btnReservar);
        topo.add(new JLabel("ID Emp.:"));
        topo.add(txtIdEmp);
        topo.add(btnDevolver);
        topo.add(btnRenovar);

        modeloEmprestimos = new DefaultTableModel(
                new Object[]{"ID", "CPF", "Usuário", "Cód. Item", "Item", "Prevista", "Devolução", "Renovações", "Status"},
                0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabelaEmprestimos = new JTable(modeloEmprestimos);
        tabelaEmprestimos.setAutoCreateRowSorter(true);
        tabelaEmprestimos.getSelectionModel().addListSelectionListener(e -> {
            int row = tabelaEmprestimos.getSelectedRow();
            if (row >= 0) {
                int modelRow = tabelaEmprestimos.convertRowIndexToModel(row);
                txtIdEmp.setText(modeloEmprestimos.getValueAt(modelRow, 0).toString());
            }
        });

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabelaEmprestimos), BorderLayout.CENTER);
        return painel;
    }

    private void atualizarTabelaEmprestimos() {
        modeloEmprestimos.setRowCount(0);
        for (Emprestimo e : service.listarEmprestimos()) {
            modeloEmprestimos.addRow(new Object[]{
                    e.getId(),
                    e.getUsuario().getCpf(),
                    e.getUsuario().getNome(),
                    e.getItem().getCodigo(),
                    e.getItem().getTitulo(),
                    e.getDataPrevistaDevolucao(),
                    e.getDataDevolucaoReal() == null ? "-" : e.getDataDevolucaoReal().toString(),
                    e.getQuantidadeRenovacoes() + "/" + Emprestimo.MAX_RENOVACOES,
                    e.isAtivo() ? (e.isAtrasado() ? "Atrasado" : "Ativo") : "Devolvido"
            });
        }
    }

    // --- Aba Relatórios (RF07) ---

    private JPanel criarAbaRelatorios() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnEmprestados = new JButton("Itens Emprestados");
        JButton btnAtrasados = new JButton("Empréstimos em Atraso");
        JButton btnMaisEmprestados = new JButton("Itens Mais Emprestados");
        txtCpfHistorico = new JTextField(12);
        JButton btnHistorico = new JButton("Histórico por Usuário");

        btnEmprestados.addActionListener(e -> exibirItensEmprestados());
        btnAtrasados.addActionListener(e -> exibirEmprestimosAtraso());
        btnMaisEmprestados.addActionListener(e -> exibirItensMaisEmprestados());
        btnHistorico.addActionListener(e -> exibirHistoricoUsuario());

        topo.add(btnEmprestados);
        topo.add(btnAtrasados);
        topo.add(btnMaisEmprestados);
        topo.add(new JLabel("CPF:"));
        topo.add(txtCpfHistorico);
        topo.add(btnHistorico);

        areaRelatorio = new JTextArea();
        areaRelatorio.setEditable(false);
        areaRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 13));

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaRelatorio), BorderLayout.CENTER);
        return painel;
    }

    private void exibirItensEmprestados() {
        List<Emprestimo> lista = service.relatorioItensEmprestados();
        StringBuilder sb = new StringBuilder("=== ITENS EMPRESTADOS (ATIVOS) ===\n");
        if (lista.isEmpty()) sb.append("Nenhum item emprestado no momento.\n");
        for (Emprestimo e : lista) {
            sb.append(String.format("ID: %s | Item: %s (%s) | Usuário: %s | Prevista: %s\n",
                    e.getId(), e.getItem().getTitulo(), e.getItem().getCodigo(), e.getUsuario().getNome(), e.getDataPrevistaDevolucao()));
        }
        areaRelatorio.setText(sb.toString());
    }

    private void exibirEmprestimosAtraso() {
        List<Emprestimo> lista = service.relatorioEmprestimosEmAtraso();
        StringBuilder sb = new StringBuilder("=== EMPRÉSTIMOS EM ATRASO ===\n");
        if (lista.isEmpty()) sb.append("Nenhum empréstimo em atraso.\n");
        for (Emprestimo e : lista) {
            long dias = e.getDiasAtraso();
            double multa = e.getUsuario().calcularMulta(dias);
            sb.append(String.format("ID: %s | %s -> %s | Atraso: %d dia(s) | Multa: R$ %.2f\n",
                    e.getId(), e.getItem().getTitulo(), e.getUsuario().getNome(), dias, multa));
        }
        areaRelatorio.setText(sb.toString());
    }

    private void exibirHistoricoUsuario() {
        try {
            List<Emprestimo> lista = service.relatorioHistoricoPorUsuario(txtCpfHistorico.getText());
            StringBuilder sb = new StringBuilder("=== HISTÓRICO DO USUÁRIO ===\n");
            if (lista.isEmpty()) sb.append("Nenhum empréstimo registrado para este usuário.\n");
            for (Emprestimo e : lista) {
                sb.append(String.format("ID: %s | %s | Empréstimo: %s | Devolução: %s | Multa: R$ %.2f\n",
                        e.getId(),
                        e.getItem().getTitulo(),
                        e.getDataEmprestimo(),
                        e.getDataDevolucaoReal() == null ? "Em aberto" : e.getDataDevolucaoReal().toString(),
                        e.getMultaCobrada()));
            }
            areaRelatorio.setText(sb.toString());
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void exibirItensMaisEmprestados() {
        List<ItemAcervo> lista = service.relatorioItensMaisEmprestados();
        StringBuilder sb = new StringBuilder("=== ITENS MAIS EMPRESTADOS ===\n");
        if (lista.isEmpty()) sb.append("Nenhum item no acervo.\n");
        for (ItemAcervo item : lista) {
            sb.append(String.format("[%s] %s (%s) - %d empréstimo(s)\n",
                    item.getCodigo(), item.getTitulo(), item.getTipoItem(), item.getTotalEmprestimos()));
        }
        areaRelatorio.setText(sb.toString());
    }

    private void atualizarTabelas() {
        atualizarTabelaAcervo();
        atualizarTabelaUsuarios();
        atualizarTabelaEmprestimos();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BibliotecaGUI().setVisible(true));
    }
}