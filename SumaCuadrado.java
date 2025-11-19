public class SumaCuadrado {
    private int n;

    public SumaCuadrado(int n) {
        this.n = n;
    }

    public int calcularSuma() {
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += i * i;
        }
        return suma;
    }

    public static void main(String[] args) {
        SumaCuadrado sumaCuadrados = new SumaCuadrado(5);  // Cambia el valor para probar
        System.out.println("La suma de los cuadrados de los primeros " + sumaCuadrados.n + " números es: " + sumaCuadrados.calcularSuma());
    }
}
