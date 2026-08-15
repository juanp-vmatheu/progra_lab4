public class JuegoPalabraFija extends BaseJuego {

    public JuegoPalabraFija(String palabra) throws PalabraInvalidaException {
        super();
        if (!AdministradorPalabras.esPalabraValida(AdministradorPalabras.normalizar(palabra))) {
            throw new PalabraInvalidaException(palabra);
        }
        establecerPalabra(palabra);
    }

    public void establecerPalabra(String palabra) {
        palabraSecreta = AdministradorPalabras.normalizar(palabra);
        palabraVisual = "";
        for (int i = 0; i < palabraSecreta.length(); i++) {
            palabraVisual = palabraVisual + "_";
        }
        intentosDisponibles = cantidadIntentos;
        letras.clear();
    }

    public void jugarPartida(char letra) throws LetraInvalidaException, LetraRepetidaException {
        if (!Character.isLetter(letra)) {
            throw new LetraInvalidaException(letra);
        }
        String texto = AdministradorPalabras.normalizar(String.valueOf(letra));
        char mayuscula = texto.charAt(0);
        if (letras.contains(mayuscula)) {
            throw new LetraRepetidaException(mayuscula);
        }
        letras.add(mayuscula);
        if (verificarLetra(mayuscula)) {
            actualizarPalabra(mayuscula);
        } else {
            intentosDisponibles--;
        }
    }

    public void actualizarPalabra(char letra) {
        String nueva = "";
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                nueva = nueva + letra;
            } else {
                nueva = nueva + palabraVisual.charAt(i);
            }
        }
        palabraVisual = nueva;
    }

    public boolean verificarLetra(char letra) {
        return palabraSecreta.indexOf(letra) >= 0;
    }

    public boolean determinarGanador() {
        return palabraVisual.equals(palabraSecreta);
    }

    public boolean determinarPerdedor() {
        return intentosDisponibles <= 0;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public String getPalabraVisual() {
        return palabraVisual;
    }

    public int getIntentosDisponibles() {
        return intentosDisponibles;
    }

    public String getLetrasAcertadas() {
        String acertadas = "";
        for (int i = 0; i < letras.size(); i++) {
            char letra = letras.get(i);
            if (verificarLetra(letra)) {
                acertadas = acertadas + letra + " ";
            }
        }
        return acertadas.trim();
    }

    public String getLetrasErradas() {
        String erradas = "";
        for (int i = 0; i < letras.size(); i++) {
            char letra = letras.get(i);
            if (!verificarLetra(letra)) {
                erradas = erradas + letra + " ";
            }
        }
        return erradas.trim();
    }

    public int getEtapaActual() {
        return cantidadIntentos - intentosDisponibles;
    }

    public String getDibujoActual() {
        if (dibujoEtapas.isEmpty()) {
            return "";
        }
        return dibujoEtapas.get(getEtapaActual());
    }
}
