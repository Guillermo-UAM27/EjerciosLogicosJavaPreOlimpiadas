public class Factorial {
    private int num;

    public Factorial(int num) {
        this.num = num;
    }

    public int calcularFactorial() {
        int resultado = 1;
        for (int i = 1; i <= num; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Factorial factorial = new Factorial(5);  // Cambia el valor para probar
        System.out.println("El factorial de " + factorial.num + " es: " + factorial.calcularFactorial());
    }
}
