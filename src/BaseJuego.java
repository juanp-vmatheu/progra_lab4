import java.util.ArrayList;
public abstract class BaseJuego implements InterfazJuego{
    protected String palabraSecreta;
    protected String palabraVisual;
    protected int intentosDisponibles;
    protected static final int cantidadIntentos=6;
    protected ArrayList<Character> letras;
    protected ArrayList<String> dibujoEtapas;

    public BaseJuego(){
        intentosDisponibles=cantidadIntentos;
        letras = new ArrayList<Character>();
        dibujoEtapas = new ArrayList<String>();
    }

    public abstract void actualizarPalabra (char letra);
    public abstract boolean verificarLetra(char letra);
    public abstract boolean determinarGanador();
    public abstract String getLetrasAcertadas();
    public abstract int getIntentosDisponibles();
    public abstract String getLetrasErradas();
    public abstract boolean determinarPerdedor();

    public int getCantidadIntentos(){
        return cantidadIntentos;
    }
    public String getPalabraVisual(){
        return palabraVisual;
    }
    public int getEtapaActual() {

        return cantidadIntentos - intentosDisponibles;
    }}

