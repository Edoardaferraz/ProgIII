import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class exercicio4 {
    static int contagem = 0;

    private static void criarContador() {
        JFrame janelaContador = new JFrame("Contador Simples");
        janelaContador.setLayout(new FlowLayout());

        JLabel visorNumero = new JLabel("0");
        JButton btnIncrementar = new JButton("+1");
        JButton btnDecrementar = new JButton("-1");
        JButton btnResetar = new JButton("Zerar");

        btnDecrementar.setEnabled(false);

        btnIncrementar.addActionListener(evento -> {
            contagem++;
            visorNumero.setText(String.valueOf(contagem));
            btnDecrementar.setEnabled(contagem > 0);
        });

        btnDecrementar.addActionListener(evento -> {
            contagem--;
            visorNumero.setText(String.valueOf(contagem));
            btnDecrementar.setEnabled(contagem > 0);
        });

        btnResetar.addActionListener(evento -> {
            contagem = 0;
            visorNumero.setText("0");
            btnDecrementar.setEnabled(false);
        });

        janelaContador.add(visorNumero);
        janelaContador.add(btnIncrementar);
        janelaContador.add(btnDecrementar);
        janelaContador.add(btnResetar);

        janelaContador.setSize(250, 100);
        janelaContador.setLocationRelativeTo(null);
        janelaContador.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaContador.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(exercicio4::criarContador);
    }
}