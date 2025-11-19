public class MCD {
    private int num1, num2;

    public MCD(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int calcularMCD() {
        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }
        return num1;
    }

    public static void main(String[] args) {
        MCD mcd = new MCD(56, 98);  // Cambia los valores para probar
        System.out.println("El MCD es: " + mcd.calcularMCD());
    }
}

