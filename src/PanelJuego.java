import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;


public class PanelJuego extends JPanel {

    private final BaseJuego juego;
    private final Runnable alTerminar;

    private final JLabel jPalabra = new JLabel("", SwingConstants.CENTER);
    private final JLabel jIntentos = new JLabel();
    private final JLabel jAcertadas = new JLabel("Acertadas: ");
    private final JLabel jerroneas = new JLabel("erroneas: ");
    private final JLabel jMensaje = new JLabel(" ");
    private final JTextField Letra = new JTextField(2);
    private final Animacion panelAhorcado = new Animacion();

    public PanelJuego(BaseJuego juego, Runnable alTerminar) {
        this.juego = juego;
        this.alTerminar = alTerminar;
        construirInterfaz();
        actualizarVista();
    }

    private void construirInterfaz() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        jPalabra.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));

        JPanel panelSuperior = new JPanel(new GridLayout(2, 1));
        panelSuperior.add(jPalabra);
        panelSuperior.add(jIntentos);
        add(panelSuperior, BorderLayout.NORTH);

        add(panelAhorcado, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(3, 1, 5, 5));

        JPanel panelEntrada = new JPanel(new FlowLayout());
        JButton btnIngresar = new JButton("Ingresar letra.");
        panelEntrada.add(new JLabel("Letra:"));
        panelEntrada.add(Letra);
        panelEntrada.add(btnIngresar);
        btnIngresar.addActionListener(e -> procesarEntrada());
        Letra.addActionListener(e -> procesarEntrada());

        panelInferior.add(panelEntrada);

        JPanel panelLetras = new JPanel(new GridLayout(1, 2));
        panelLetras.add(jAcertadas);
        panelLetras.add(jerroneas);
        panelInferior.add(panelLetras);

        jMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        panelInferior.add(jMensaje);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void procesarEntrada() {
        String texto = Letra.getText().trim();
        Letra.setText("");
        Letra.requestFocusInWindow();

        if (texto.isEmpty()) {
            mostrarMensaje("Escribe una letra antes de ingresar.", true);
            return;
        }

        if(texto.length()!=1){
            mostrarMensaje("Solo se permite ingresar 1 letra.", true);
            return;
        }

        char letra = texto.charAt(0);

        try {
            juego.jugarPartida(letra);
            mostrarMensaje("letra '" + Character.toUpperCase(letra) + "' procesada.", false);
        } catch (LetraInvalidaException | LetraRepetidaException ex) {
            mostrarMensaje(ex.getMessage(), true);
        }

        actualizarVista();
        verificarFinDePartida();
    }

    private void actualizarVista() {
        StringBuilder visual = new StringBuilder();
        for (char c : juego.getPalabraVisual().toCharArray()) {
            visual.append(c).append(' ');
        }
        jPalabra.setText(visual.toString().trim());

        jIntentos.setText("Intentos restantes: " + juego.getIntentosDisponibles()
                + " / " + juego.getCantidadIntentos());

        String acertadas = juego.getLetrasAcertadas();
        String erroneas = juego.getLetrasErradas();
        jAcertadas.setText("acertadas: " + (acertadas.isEmpty() ? " " : acertadas));
        jerroneas.setText("erroneas: " + (erroneas.isEmpty() ? " " : erroneas));

        panelAhorcado.seterroresA(juego.getEtapaActual());
    }

    private void mostrarMensaje(String texto, boolean esError) {
        jMensaje.setText(texto);
        jMensaje.setForeground(esError ? Color.RED : Color.DARK_GRAY);
    }

    private void verificarFinDePartida() {
        if (juego.determinarGanador()) {
            Letra.setEnabled(false);
            new DialogoResultado(this, true, alTerminar).setVisible(true);
        } else if (juego.determinarPerdedor()) {
            Letra.setEnabled(false);
            new DialogoResultado(this, false, alTerminar).setVisible(true);
        }
    }
}
