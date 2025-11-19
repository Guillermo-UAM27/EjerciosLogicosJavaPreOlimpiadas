public class MCN {
    private int num1, num2;

    public MCN(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int calcularMCM() {
        return (num1 * num2) / calcularMCD();
    }

    private int calcularMCD() {
        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }
        return num1;
    }

    public static void main(String[] args) {
        MCN mcm = new MCN(15, 20);  // Cambia los valores para probar
        System.out.println("El MCM es: " + mcm.calcularMCM());
    }
}
