public class RaizCuadradaBiseccion {
    private double num;

    public RaizCuadradaBiseccion(double num) {
        this.num = num;
    }

    public double calcularRaiz() {
        double low = 0;
        double high = num;
        double epsilon = 0.0001;
        double mid = 0;

        while (high - low > epsilon) {
            mid = (low + high) / 2;
            if (mid * mid > num) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return mid;
    }

    public static void main(String[] args) {
        RaizCuadradaBiseccion raizCuadrada = new RaizCuadradaBiseccion(16);  // Cambia el valor para probar
        System.out.println("La raíz cuadrada es: " + raizCuadrada.calcularRaiz());
    }
}
