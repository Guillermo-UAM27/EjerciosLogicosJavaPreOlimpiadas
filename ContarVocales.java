public class ContarVocales {
    private String texto;

    public ContarVocales(String texto) {
        this.texto = texto;
    }

    public int contarVocales() {
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = Character.toLowerCase(texto.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        ContarVocales contarVocales = new ContarVocales("Hola Mundo");  // Cambia el valor para probar
        System.out.println("Número de vocales: " + contarVocales.contarVocales());
    }
}
