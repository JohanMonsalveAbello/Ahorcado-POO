package ahorcado;

public class Palabra {
    private final String texto;
    private final String categoria;
    private final String pista;

    public Palabra(String texto, String categoria, String pista) {
        this.texto = texto.toUpperCase();
        this.categoria = categoria.toUpperCase();
        this.pista = pista;
    }

    public String getTexto() { return texto; }
    public String getCategoria() { return categoria; }
    public String getPista() { return pista; }
}
