import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class exercicio7 {
    private static void criarJanelaComMenu() {
        JFrame janelaPrincipal = new JFrame("Barra de Menus Swing");
        JTextField visorAcao = new JTextField();
        visorAcao.setEditable(false);

        JMenuBar menuSuperior = new JMenuBar();

        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemNovo = new JMenuItem("Novo");
        JMenu submenuAbrir = new JMenu("Abrir");
        JMenuItem itemRecente = new JMenuItem("Recente");
        JMenuItem itemDisco = new JMenuItem("Do disco");
        JMenuItem itemSair = new JMenuItem("Sair");

        submenuAbrir.add(itemRecente);
        submenuAbrir.add(itemDisco);
        menuArquivo.add(itemNovo);
        menuArquivo.add(submenuAbrir);
        menuArquivo.addSeparator();
        menuArquivo.add(itemSair);

        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        menuAjuda.add(itemSobre);

        menuSuperior.add(menuArquivo);
        menuSuperior.add(menuAjuda);

        itemNovo.addActionListener(evento -> visorAcao.setText("Novo"));
        itemRecente.addActionListener(evento -> visorAcao.setText("Abrir > Recente"));
        itemDisco.addActionListener(evento -> visorAcao.setText("Abrir > Do disco"));
        itemSobre.addActionListener(evento -> visorAcao.setText("Sobre"));
        itemSair.addActionListener(evento -> {
            int resposta = JOptionPane.showConfirmDialog(
                    janelaPrincipal,
                    "Tem certeza de que deseja encerrar?",
                    "Confirmar saída",
                    JOptionPane.YES_NO_OPTION
            );
            if (resposta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        janelaPrincipal.setJMenuBar(menuSuperior);
        janelaPrincipal.add(visorAcao, BorderLayout.NORTH);

        janelaPrincipal.setSize(350, 150);
        janelaPrincipal.setLocationRelativeTo(null);
        janelaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaPrincipal.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(exercicio7::criarJanelaComMenu);
    }
}