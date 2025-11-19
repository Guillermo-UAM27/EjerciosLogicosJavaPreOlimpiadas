public class OrdenarAlReves {
    private String texto;

    public OrdenarAlReves(String texto) {
        this.texto = texto;
    }

    public String invertirTexto() {
        StringBuilder invertido = new StringBuilder(texto);
        return invertido.reverse().toString();
    }

    public static void main(String[] args) {
        OrdenarAlReves ordenarAlReves = new OrdenarAlReves("Hola Mundo");  // Cambia el valor para probar
        System.out.println("Texto invertido: " + ordenarAlReves.invertirTexto());
    }
}
