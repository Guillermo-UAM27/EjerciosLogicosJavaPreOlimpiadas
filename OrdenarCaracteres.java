import java.util.Arrays;

public class OrdenarCaracteres {
    private String texto;

    public OrdenarCaracteres(String texto) {
        this.texto = texto;
    }

    public String ordenar() {
        char[] array = texto.toCharArray();
        Arrays.sort(array);
        return new String(array);
    }

    public static void main(String[] args) {
        OrdenarCaracteres ordenarCaracteres = new OrdenarCaracteres("java");  // Cambia el valor para probar
        System.out.println("Texto ordenado: " + ordenarCaracteres.ordenar());
    }
}
