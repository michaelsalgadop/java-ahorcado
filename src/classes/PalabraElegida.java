package classes;

import java.util.ArrayList;

public class PalabraElegida extends Palabra{
    private ArrayList<Character> letrasAdivinadas = new ArrayList<Character>();
    private String palabraOculta;
    public PalabraElegida(String palabra) {
        super(palabra);
        this.setPalabraOculta(super.getPalabra(true));
    }
    public String getPalabraOculta() {
        return palabraOculta;
    }
    public void setPalabraOculta(String palabraOculta) {
        this.palabraOculta = palabraOculta;
    }
    public void agregarLetraAdivinada (char letra) {
        this.letrasAdivinadas.add(letra);
    }
    public ArrayList<Character> getLetrasAdivinadas () {
        return letrasAdivinadas;
    }
    public boolean comprobarLetra (char letra) {
        var letraAcertada = false;
        if (getLetrasAdivinadas().contains(letra)) {
            System.out.println("YA LA HAS PUESTO!");
        } else if (super.getPalabra().indexOf(letra) < 0) {
            System.out.println("HAS FALLADO!");
        } else {
            letraAcertada = true;
            agregarLetraAdivinada(letra);
        }
        return letraAcertada;
    }
    public void destaparLetra (char letra) {
        var letrasPalabraElegida = super.getPalabra().toCharArray();
        var arrayLetras = getPalabraOculta().toCharArray();
        for (int i = 0; i < letrasPalabraElegida.length; i++) {
            if (letrasPalabraElegida[i] == letra) {
                arrayLetras[i] = letra;
            }
        }
        setPalabraOculta(String.valueOf(arrayLetras));
    }
}
