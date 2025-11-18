package ahorcado;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class JuegoAhorcado {

    private final Palabra palabra;
    private int errores;
    private final Set<Character> letrasUsadas;

    private boolean pistaCategoriaUsada = false;
    private boolean pistaLetraUsada = false;
    private boolean pistaTextoUsada = false;

    private final int MAX_ERRORES = 7;
    private int pistasDisponibles = 3;

    public JuegoAhorcado(Palabra palabra) {
        this.palabra = palabra;
        this.errores = 0;
        this.letrasUsadas = new HashSet<>();
    }

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        String secreto = palabra.getTexto();

        char[] progreso = new char[secreto.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = (Character.isLetter(secreto.charAt(i))) ? '_' : secreto.charAt(i);
        }

        System.out.println("\n¡Bienvenido al Ahorcado!");

        while (errores < MAX_ERRORES && !estaGanado(progreso)) {
            mostrarEstado(progreso);

            System.out.println("Ingresa letra o palabra completa. Escribe 'PISTA' para usar una pista (" + pistasDisponibles + " disponibles):");
            String entrada = sc.nextLine().trim().toUpperCase();

            if (entrada.isEmpty()) {
                System.out.println("Entrada vacía.");
                continue;
            }

            if (entrada.equals("PISTA")) {
                usarPista(progreso);
                continue;
            }

            // SOLO UNA LETRA
            if (entrada.length() == 1) {
                char letra = entrada.charAt(0);

                if (!Character.isLetter(letra)) {
                    System.out.println("Debes ingresar una letra.");
                    continue;
                }

                // PERMITIR repetir letra si aún quedan posiciones por revelar
                if (letrasUsadas.contains(letra)) {

                    boolean aunFaltan = false;
                    for (int i = 0; i < progreso.length; i++) {
                        if (progreso[i] == '_' && palabra.getTexto().charAt(i) == letra) {
                            aunFaltan = true;
                            break;
                        }
                    }

                    if (!aunFaltan) {
                        System.out.println("Ya usaste la letra '" + letra + "' y no quedan más por revelar.");
                        continue;
                    }
                }

                letrasUsadas.add(letra);

                if (procesarLetra(letra, progreso)) {
                    System.out.println("¡Letra correcta!");
                } else {
                    errores++;
                    System.out.println("Incorrecto. Errores: " + errores + "/" + MAX_ERRORES);
                }

            } else {
                // PALABRA COMPLETA
                if (entrada.equals(secreto)) {
                    System.arraycopy(secreto.toCharArray(), 0, progreso, 0, secreto.length());
                } else {
                    errores++;
                    System.out.println("Palabra incorrecta. Errores: " + errores + "/" + MAX_ERRORES);
                }
            }
        }

        if (estaGanado(progreso)) {
            System.out.println("\n¡Ganaste! La palabra era: " + secreto);
        } else {
            System.out.println("\nPerdiste. La palabra era: " + secreto);
            System.out.println(AhorcadoDibujo.mostrar(MAX_ERRORES));
        }
    }

    private boolean procesarLetra(char letra, char[] progreso) {
        boolean acierto = false;
        String secreto = palabra.getTexto();

        for (int i = 0; i < secreto.length(); i++) {
            if (secreto.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        return acierto;
    }

    private void mostrarEstado(char[] progreso) {
        System.out.println("\n" + AhorcadoDibujo.mostrar(errores));

        System.out.print("Palabra: ");
        for (char c : progreso) System.out.print(c + " ");
        System.out.println();

        System.out.println("Letras usadas: " + letrasUsadas);
        // La categoría ya NO se muestra aquí automáticamente
    }

    private boolean estaGanado(char[] progreso) {
        for (char c : progreso) if (c == '_') return false;
        return true;
    }

    private void usarPista(char[] progreso) {
        if (pistasDisponibles <= 0) {
            System.out.println("No tienes pistas.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("""
                Elige pista:
                1) Mostrar categoría
                2) Revelar letra
                3) Pista escrita
                """);

        String opcion = sc.nextLine().trim();

        switch (opcion) {
            case "1" -> {
                if (pistaCategoriaUsada) {
                    System.out.println("Ya usaste esta pista.");
                } else {
                    System.out.println("Categoría: " + palabra.getCategoria());
                    pistasDisponibles--;
                    pistaCategoriaUsada = true;
                }
            }

            case "2" -> {
                if (pistaLetraUsada) {
                    System.out.println("Ya usaste esta pista.");
                } else {
                    revelarLetraAleatoria(progreso);
                    pistasDisponibles--;
                    pistaLetraUsada = true;
                }
            }

            case "3" -> {
                if (pistaTextoUsada) {
                    System.out.println("Ya usaste esta pista.");
                } else {
                    System.out.println("Pista: " + palabra.getPista());
                    pistasDisponibles--;
                    pistaTextoUsada = true;
                }
            }

            default -> System.out.println("Opción inválida.");
        }
    }

    private void revelarLetraAleatoria(char[] progreso) {
        String secreto = palabra.getTexto();
        Random r = new Random();
        int intentos = 0;

        while (intentos < 200) {
            int idx = r.nextInt(secreto.length());
            char c = secreto.charAt(idx);

            if (Character.isLetter(c) && progreso[idx] == '_') {

                // Revelar TODAS las iguales
                for (int i = 0; i < secreto.length(); i++) {
                    if (secreto.charAt(i) == c) {
                        progreso[i] = c;
                    }
                }

                letrasUsadas.add(c);
                System.out.println("Se reveló la letra: " + c);
                return;
            }
            intentos++;
        }

        System.out.println("No quedan letras por revelar.");
    }
}
