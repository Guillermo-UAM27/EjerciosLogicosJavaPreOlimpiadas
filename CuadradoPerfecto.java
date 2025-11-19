public class CuadradoPerfecto {
    private int numero;

    // Constructor con tipo de retorno adecuado
    public CuadradoPerfecto(int numero) {
        this.numero = numero;
    }

    // Método para calcular si es un cuadro perfecto
    public boolean esCuadroPerfecto() {
        int raiz = (int) Math.sqrt(numero);
        return raiz * raiz == numero;
    }

    public static void main(String[] args) {
        // Crear un objeto de la clase y probar el método
        CuadradoPerfecto cuadroPerfecto = new CuadradoPerfecto(25); // Cambia el valor si deseas probar otro número
        System.out.println(cuadroPerfecto.esCuadroPerfecto() ? "Es un cuadro perfecto" : "No es un cuadro perfecto");
    }
}
