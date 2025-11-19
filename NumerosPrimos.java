public class NumerosPrimos {
    private int n;

    public NumerosPrimos(int n) {
        this.n = n;
    }

    public void generarPrimos() {
        boolean[] esPrimo = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            esPrimo[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {
            if (esPrimo[i]) {
                for (int j = i * i; j <= n; j += i) {
                    esPrimo[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            if (esPrimo[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        NumerosPrimos numerosPrimos = new NumerosPrimos(50);  // Cambia el valor para probar
        System.out.print("Números primos hasta n: ");
        numerosPrimos.generarPrimos();
    }
}
