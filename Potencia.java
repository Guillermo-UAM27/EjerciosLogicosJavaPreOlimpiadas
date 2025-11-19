public class Potencia {
    private int base;
    private int exponente;

    public Potencia(int base, int exponente) {
        this.base = base;
        this.exponente = exponente;
    }

    public int calcularPotencia() {
        int resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Potencia potencia = new Potencia(2, 3);  // Cambia los valores para probar
        System.out.println("El resultado de " + potencia.base + " elevado a " + potencia.exponente + " es: " + potencia.calcularPotencia());
    }
}
