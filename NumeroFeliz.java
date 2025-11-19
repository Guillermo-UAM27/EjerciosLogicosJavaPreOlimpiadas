public class NumeroFeliz {
    private int num;

    public NumeroFeliz(int num) {
        this.num = num;
    }

    public boolean esFeliz() {
        int slow = num;
        int fast = num;

        while (fast != 1 && slow != fast) {
            slow = sumaDeCuadrados(slow);
            fast = sumaDeCuadrados(sumaDeCuadrados(fast));
        }

        return fast == 1;
    }

    private int sumaDeCuadrados(int n) {
        int suma = 0;
        while (n > 0) {
            int digito = n % 10;
            suma += digito * digito;
            n /= 10;
        }
        return suma;
    }

    public static void main(String[] args) {
        NumeroFeliz numeroFeliz = new NumeroFeliz(19);  // Cambia el valor para probar
        System.out.println(numeroFeliz.esFeliz() ? "Es un número feliz." : "No es un número feliz.");
    }
}
