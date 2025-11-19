public class SumaDivisores {
    private int num;

    public SumaDivisores(int num) {
        this.num = num;
    }

    public int calcularSumaDivisores() {
        int suma = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                suma += i;
            }
        }
        return suma;
    }

    public static void main(String[] args) {
        SumaDivisores sumaDivisores = new SumaDivisores(12);  // Cambia el valor para probar
        System.out.println("La suma de los divisores es: " + sumaDivisores.calcularSumaDivisores());
    }
}
