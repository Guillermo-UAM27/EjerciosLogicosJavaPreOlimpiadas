public class SumatoriaConsecutiva {
    private int n;

    public SumatoriaConsecutiva(int n) {
        this.n = n;
    }

    public int calcularSumatoria() {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        SumatoriaConsecutiva sumatoria = new SumatoriaConsecutiva(10);  // Cambia el valor para probar
        System.out.println("La sumatoria de los primeros " + sumatoria.n + " números es: " + sumatoria.calcularSumatoria());
    }
}
