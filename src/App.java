import java.util.Scanner;

import classes.Juego;
import classes.Palabra;
import classes.PalabraElegida;

public class App {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        var juego = new Juego();
        juego.incluirPalabra(new Palabra("Rotulo"));
        var palabraElegida = juego.getPalabraElegida();

        iniciarJuego(juego,palabraElegida);
        juego.printResultado(palabraElegida);
        scanner.close();
    }
    public static void iniciarJuego (Juego juego, PalabraElegida palabraElegida) {
        try {
            do {
                System.out.println(palabraElegida.getPalabraOculta());
                System.out.println("Elige una letra:");
                var letra = scanner.next().charAt(0);
                if (palabraElegida.comprobarLetra(letra)) {
                    palabraElegida.destaparLetra(letra);
                } else {
                    juego.restarNumeroIntentos();
                    System.out.println("Te quedan: " + juego.getNumeroIntentos() + " intentos.");
                }
            } while (juego.getNumeroIntentos() > 0 && !juego.comprobarSiHaGanado(palabraElegida));
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
