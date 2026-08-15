public interface InterfazJuego {
    void establecerPalabra(String palabra);
    void jugarPartida(char letra) throws LetraInvalidaException, LetraRepetidaException;
}
