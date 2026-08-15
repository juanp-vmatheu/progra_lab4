public class LetraInvalidaException extends Exception {

    public LetraInvalidaException(char letra) {
        super("'" + letra + "' no es una letra valida. Ingrese una letra de la A a la Z.");
    }

    public LetraInvalidaException() {
        super("Debe ingresar una letra.");
    }
}
