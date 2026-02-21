import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class App {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        var haGanado = iniciarJuego();
        printResultado(haGanado);
    }
    public static boolean iniciarJuego () {
        String[] palabras = {"ala", "pico", "nadar"};
        String palabraElegida = getPalabraOculta(palabras);
        String palabraOculta = getPalabraOculta(palabraElegida);
        var letrasAdivinadas = new ArrayList<Character>();
        int numeroIntentos = 6;
        var haGanado = false;
        try {
            do {
                System.out.println(palabraOculta);
                System.out.println("Elige una letra:");
                var letra = scanner.next().charAt(0);
                if (comprobarLetra(palabraElegida,letrasAdivinadas, letra)) {
                    palabraOculta = destaparLetra(palabraElegida, palabraOculta, letra);
                } else {
                    --numeroIntentos;
                    System.out.println("Te quedan: " + numeroIntentos + " intentos.");
                }
                if (palabraElegida.equals(palabraOculta)) {
                    haGanado = true;
                }
            } while (numeroIntentos > 0 && !haGanado);
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
        System.out.println("La palabra era " + palabraElegida + ".");
        scanner.close();
        return haGanado;
    }
    public static String getPalabraOculta (String [] palabras) {
        return palabras[new Random().nextInt(palabras.length)];        
    }
    public static String getPalabraOculta (String palabra) {
        return palabra.replaceAll("[A-Za-z]","-");
    }
    public static boolean comprobarLetra (String palabraElegida, ArrayList<Character> letrasAdivinadas, char letra) {
        var letraAcertada = false;
        if (letrasAdivinadas.contains(letra)) {
            System.out.println("YA LA HAS PUESTO!");
        } else if (palabraElegida.indexOf(letra) < 0) {
            System.out.println("HAS FALLADO!");
        } else {
            letraAcertada = true;
            letrasAdivinadas.add(letra);
        }
        return letraAcertada;
    }
    public static String destaparLetra (String palabraElegida, String palabraOculta, char letra) {
        var letrasPalabraElegida = palabraElegida.toCharArray();
        var arrayLetras = palabraOculta.toCharArray();
        for (int i = 0; i < letrasPalabraElegida.length; i++) {
            if (letrasPalabraElegida[i] == letra) {
                arrayLetras[i] = letra;
            }
        }
        return String.valueOf(arrayLetras);
    }
    public static void printResultado (boolean haGanado) {
        System.out.println(haGanado ? "Felicidades, has ganado!" : "Lo siento, vuelve a intentarlo!");
    }
}
