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
        ArrayList letras = new ArrayList();
        ArrayList dibujoEtapas = new ArrayList();
    }
}
