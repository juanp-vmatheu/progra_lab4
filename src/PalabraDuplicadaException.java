public class PalabraDuplicadaException extends Exception {

    public PalabraDuplicadaException(String palabra) {
        super("La palabra " + palabra + " ya esta en la lista.");
    }
}
