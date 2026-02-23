package classes;

public class Palabra {
    private String palabra;
    public Palabra(String palabra) {
        this.setPalabra(palabra);;
    }
    public String getPalabra() {
        return getPalabra(false);
    }
    public String getPalabra(boolean ocultarPalabra) {
        return ocultarPalabra ? palabra.replaceAll("[A-Za-z]","-") : palabra;
    }
    public void setPalabra(String palabra) throws IllegalArgumentException{
        if (palabra.length() == 0) {
            throw new IllegalArgumentException("Palabra vacía");
        } else if (palabra.matches("\\d+")) {
            throw new IllegalArgumentException("Palabra debe contener letras");
        } else {
            this.palabra = palabra.toLowerCase();
        }
    }
}
