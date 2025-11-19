public class VerificarFibonacci {
    private int num;

    public VerificarFibonacci(int num) {
        this.num = num;
    }

    public boolean esFibonacci() {
        int a = 0, b = 1;
        while (b < num) {
            int temp = a;
            a = b;
            b = temp + b;
        }
        return b == num || num == 0;
    }

    public static void main(String[] args) {
        VerificarFibonacci fibonacci = new VerificarFibonacci(45);  // Cambia el valor para probar
        System.out.println(fibonacci.esFibonacci() ? "Es un número Fibonacci." : "No es un número Fibonacci.");
    }
}
