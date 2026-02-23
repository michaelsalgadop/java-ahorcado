package classes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Juego {
    private int numeroIntentos = 6;
    private Random random = new Random();
    final private ArrayList<Palabra> palabras = new ArrayList<Palabra>(Arrays.asList(new Palabra("ala"), new Palabra("pico"), new Palabra("nadar"))); 

    public boolean comprobarSiHaGanado(PalabraElegida palabraElegida) {
        return palabraElegida.getPalabra().equals(palabraElegida.getPalabraOculta());
    }
    
    public int getNumeroIntentos() {
        return numeroIntentos;
    }

    public void restarNumeroIntentos() {
        this.numeroIntentos--;
    }
    public PalabraElegida getPalabraElegida () {
        return new PalabraElegida(palabras.get(random.nextInt(palabras.size())).getPalabra());        
    }
    public void incluirPalabra (Palabra palabra) {
        if (!palabras.contains(palabra)) {
            palabras.add(palabra);
        }
    }
    public void printResultado(PalabraElegida palabraElegida) {
        System.out.println((comprobarSiHaGanado(palabraElegida) ? "Felicidades, has ganado!" : "Lo siento, vuelve a intentarlo!") + " La palabra era: " + palabraElegida.getPalabra());
    }
}
