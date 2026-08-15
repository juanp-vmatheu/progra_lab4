import java.util.ArrayList;
import java.util.Random;

public class AdministradorPalabras {

    private ArrayList<String> palabras;
    private Random azar;

    public AdministradorPalabras() {
        palabras = new ArrayList<String>();
        azar = new Random();
        cargarPalabrasIniciales();
    }

    public void agregarPalabra(String palabra) throws PalabraDuplicadaException, PalabraInvalidaException {
        String nueva = normalizar(palabra);
        if (!esPalabraValida(nueva)) {
            throw new PalabraInvalidaException(palabra);
        }
        if (palabras.contains(nueva)) {
            throw new PalabraDuplicadaException(nueva);
        }
        palabras.add(nueva);
    }

    public String obtenerPalabraAlAzar() {
        int posicion = azar.nextInt(palabras.size());
        return palabras.get(posicion);
    }

    public int getCantidad() {
        return palabras.size();
    }

    public ArrayList<String> getPalabras() {
        return palabras;
    }

    public static String normalizar(String texto) {
        if (texto == null) {
            return "";
        }
        String limpio = texto.trim().toUpperCase();
        limpio = limpio.replace('Á', 'A');
        limpio = limpio.replace('É', 'E');
        limpio = limpio.replace('Í', 'I');
        limpio = limpio.replace('Ó', 'O');
        limpio = limpio.replace('Ú', 'U');
        limpio = limpio.replace('Ü', 'U');
        return limpio;
    }

    public static boolean esPalabraValida(String palabra) {
        if (palabra == null || palabra.length() < 3) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            if (letra != 'Ñ' && (letra < 'A' || letra > 'Z')) {
                return false;
            }
        }
        return true;
    }

    private void cargarPalabrasIniciales() {
        palabras.add("PROGRAMACION");
        palabras.add("HERENCIA");
        palabras.add("ABSTRACTA");
        palabras.add("INTERFAZ");
        palabras.add("EXCEPCION");
        palabras.add("VENTANA");
        palabras.add("TECLADO");
        palabras.add("CAMPEON");
    }
}
