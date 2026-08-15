public class PalabraInvalidaException extends Exception {

    public PalabraInvalidaException(String palabra) {
        super(palabra + " no es una palabra valida. Use solo letras y minimo 3 caracteres.");
    }
}
