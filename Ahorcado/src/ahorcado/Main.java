package ahorcado;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        Scanner sc = new Scanner(System.in);

        System.out.println("Banco de palabras cargado. Total: " + banco.tamaño());

        boolean salir = false;
        while (!salir) {
            Palabra p = banco.obtenerPalabraAleatoria();
            JuegoAhorcado juego = new JuegoAhorcado(p);
            juego.iniciar();

            System.out.println("\n¿Quieres jugar otra vez? (S/N)");
            String r = sc.nextLine().trim().toUpperCase();
            if (!r.equals("S")) salir = true;
        }
        System.out.println("Gracias por jugar. ¡Hasta luego!");
    }
}
