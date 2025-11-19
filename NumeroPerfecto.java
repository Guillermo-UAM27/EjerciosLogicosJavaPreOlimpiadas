public class NumeroPerfecto {
    private int num;

    public NumeroPerfecto(int num) {
        this.num = num;
    }

    public boolean esPerfecto() {
        int sumaDivisores = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sumaDivisores += i;
            }
        }
        return sumaDivisores == num;
    }

    public static void main(String[] args) {
        NumeroPerfecto numeroPerfecto = new NumeroPerfecto(28);  // Cambia el valor para probar
        System.out.println(numeroPerfecto.esPerfecto() ? "Es un número perfecto." : "No es un número perfecto.");
    }
}
