import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class exercicio2 {
    private static void construirTelaLogin() {
        JFrame janelaLogin = new JFrame("Acesso ao Sistema");
        janelaLogin.setLayout(new FlowLayout());

        JTextField campoLogin = new JTextField(15);
        JPasswordField campoSenha = new JPasswordField(15);
        JButton botaoEntrar = new JButton("Confirmar");

        botaoEntrar.addActionListener(evento ->
                JOptionPane.showMessageDialog(
                        janelaLogin,
                        "Olá, " + campoLogin.getText() + "! Acesso liberado."
                )
        );

        janelaLogin.add(new JLabel("Login:"));
        janelaLogin.add(campoLogin);
        janelaLogin.add(new JLabel("Senha:"));
        janelaLogin.add(campoSenha);
        janelaLogin.add(botaoEntrar);

        janelaLogin.setSize(280, 180);
        janelaLogin.setLocationRelativeTo(null);
        janelaLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaLogin.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(exercicio2::construirTelaLogin);
    }
}