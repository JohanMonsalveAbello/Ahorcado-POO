package ahorcado;

public class AhorcadoDibujo {

    public static String mostrar(int errores) {
        
        return switch (errores) {
            case 0 -> """
                        _______
                       |/      |
                       |
                       |
                       |
                      _|___
                      """;

            case 1 -> """
                        _______
                       |/      |
                       |      ( )
                       |
                       |
                      _|___
                      """;

            case 2 -> """
                        _______
                       |/      |
                       |      ( )
                       |       |
                       |
                      _|___
                      """;

            case 3 -> """
                        _______
                       |/      |
                       |      ( )
                       |      /|
                       |
                      _|___
                      """;

            case 4 -> """
                        _______
                       |/      |
                       |      ( )
                       |      /|\\
                       |
                      _|___
                      """;

            case 5 -> """
                        _______
                       |/      |
                       |      ( )
                       |      /|\\
                       |      /
                      _|___
                      """;

            case 6 -> """
                        _______
                       |/      |
                       |      ( )
                       |      /|\\
                       |      / \\
                      _|___
                      """;

            case 7 -> """
                        _______
                       |/      |
                       |     (x_x)
                       |      /|\\
                       |      / \\
                      _|___
                      """;

            default -> "";
        };
    }
}
