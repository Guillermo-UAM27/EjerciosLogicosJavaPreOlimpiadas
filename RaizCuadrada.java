public class RaizCuadrada {
    private double num;

    public RaizCuadrada(double num) {
        this.num = num;
    }

    public double calcularRaiz() {
        double guess = num / 2;
        double epsilon = 0.0001;
        while (Math.abs(guess * guess - num) >= epsilon) {
            guess = (guess + num / guess) / 2;
        }
        return guess;
    }

    public static void main(String[] args) {
        RaizCuadrada raizCuadrada = new RaizCuadrada(16);  // Cambia el valor para probar
        System.out.println("La raíz cuadrada de n es: " + raizCuadrada.calcularRaiz());
    }
}
