public class Palindromo {
    private String texto;

    public Palindromo(String texto) {
        this.texto = texto;
    }

    public boolean esPalindromo() {
        String textoLimpio = texto.replaceAll("\\s+", "").toLowerCase();
        StringBuilder invertido = new StringBuilder(textoLimpio);
        return textoLimpio.equals(invertido.reverse().toString());
    }

    public static void main(String[] args) {
        Palindromo palindromo = new Palindromo("Anita lava la tina");  // Cambia el valor para probar
        System.out.println(palindromo.esPalindromo() ? "Es un palíndromo" : "No es un palíndromo");
    }
}
