import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

public class VentanaPrincipal extends JFrame {

    private static final String CARD_MENU = "menu";
    private static final String CARD_JUEGO = "juego";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenedor = new JPanel(cardLayout);
    private final AdministradorPalabras administradora = new AdministradorPalabras();

    public VentanaPrincipal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);

        contenedor.add(menu(), CARD_MENU);
        add(contenedor, BorderLayout.CENTER);

        cardLayout.show(contenedor, CARD_MENU);
    }

    private JPanel menu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("AHORCADO", SwingConstants.CENTER);
        titulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel areabotones = new JPanel(new GridLayout(2, 1, 10, 10));
        JButton btfijo = new JButton("Palabra Fija");
        JButton btran = new JButton("Palabra Random");
        areabotones.add(btfijo);
        areabotones.add(btran);
        panel.add(areabotones, BorderLayout.CENTER);

        btfijo.addActionListener(e -> iniciarConPalabraFija());
        btran.addActionListener(e -> iniciarConPalabraAzar());

        return panel;
    }

    private void iniciarConPalabraFija() {
        String palabra = JOptionPane.showInputDialog(this,
                "Ingresa la palabra secreta para que el otro jugador adivine: ");

        if (palabra == null) {
            return;
        }
        if (palabra.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe una palabra.",
                    "Palabra vacia", JOptionPane.WARNING_MESSAGE);
            return;
        }


        try {
            BaseJuego juego = new JuegoPalabraFija(palabra.trim());
            mostrarJuego(juego);
        } catch (PalabraInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Palabra invalida", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void iniciarConPalabraAzar() {
        BaseJuego juego = new JuegoPalabraAzar(administradora);
        mostrarJuego(juego);
    }

    private void mostrarJuego(BaseJuego juego) {
        PanelJuego panelJuego = new PanelJuego(juego, this::mostrarMenu);

        for (Component componente : contenedor.getComponents()) {
            if (CARD_JUEGO.equals(componente.getName())) {
                contenedor.remove(componente);
                break;
            }
        }
        panelJuego.setName(CARD_JUEGO);
        contenedor.add(panelJuego, CARD_JUEGO);
        cardLayout.show(contenedor, CARD_JUEGO);
    }

    private void mostrarMenu() {
        cardLayout.show(contenedor, CARD_MENU);
    }
}
