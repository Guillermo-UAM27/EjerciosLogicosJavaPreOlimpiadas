public class FibonacciHastaN {
    private int n;

    public FibonacciHastaN(int n) {
        this.n = n;
    }

    public void imprimirFibonacci() {
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        for (int i = 2; i < n; i++) {
            int siguiente = a + b;
            System.out.print(siguiente + " ");
            a = b;
            b = siguiente;
        }
    }

    public static void main(String[] args) {
        FibonacciHastaN fibonacciHastaN = new FibonacciHastaN(10);  // Cambia el valor para probar
        fibonacciHastaN.imprimirFibonacci();
    }
}
