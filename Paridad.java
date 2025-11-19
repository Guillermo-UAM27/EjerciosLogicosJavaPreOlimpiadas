public class Paridad {
    private int num;

    public Paridad(int num) {
        this.num = num;
    }

    public String verificarParidad() {
        return (num % 2 == 0) ? "Es par." : "Es impar.";
    }

    public static void main(String[] args) {
        Paridad paridad = new Paridad(7);  // Cambia el valor para probar
        System.out.println(paridad.verificarParidad());
    }
}

