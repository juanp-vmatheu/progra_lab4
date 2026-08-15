public class LetraRepetidaException extends Exception {

    public LetraRepetidaException(char letra) {
        super("La letra '" + letra + "' ya fue ingresada.");
    }
}
