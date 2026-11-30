import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class exercicio1 {
    private static void montarInterface() {
        JFrame janela = new JFrame("Janela Inicial");
        JLabel mensagem = new JLabel("Bem-vindo!", SwingConstants.CENTER);
        JButton botaoSair = new JButton("Fechar");

        botaoSair.addActionListener(evento -> janela.dispose());

        janela.setLayout(new BorderLayout());
        janela.add(mensagem, BorderLayout.CENTER);
        janela.add(botaoSair, BorderLayout.SOUTH);

        janela.setSize(300, 150);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(exercicio1::montarInterface);
    }
}