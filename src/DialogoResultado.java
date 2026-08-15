import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class DialogoResultado extends JDialog {

    public DialogoResultado(Component parent, boolean gano, Runnable alVolverAlMenu) {
        super(SwingUtilities.getWindowAncestor(parent), gano ? "Victoria" : "Fin de la partida", ModalityType.APPLICATION_MODAL);

        JLabel lblResultado = new JLabel(
                gano ? "Ganaste, completaste la palabra." : "Perdiste, se agotaron los intentos.",
                SwingConstants.CENTER);
        lblResultado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        lblResultado.setBorder(new EmptyBorder(20, 20, 20, 20));

        JButton btnVolver = new JButton("Jugar de nuevo");
        btnVolver.addActionListener(e -> {
            dispose();
            alVolverAlMenu.run();
        });

        JPanel panelBoton = new JPanel(new FlowLayout());
        panelBoton.add(btnVolver);

        setLayout(new BorderLayout());
        add(lblResultado, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);

        setSize(350, 200);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

}
