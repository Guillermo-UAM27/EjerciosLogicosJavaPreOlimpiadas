public class MultiplicacionMatrices {
    private int[][] matrizA;
    private int[][] matrizB;

    public MultiplicacionMatrices(int[][] matrizA, int[][] matrizB) {
        this.matrizA = matrizA;
        this.matrizB = matrizB;
    }

    public int[][] multiplicar() {
        int filasA = matrizA.length;
        int columnasA = matrizA[0].length;
        int columnasB = matrizB[0].length;
        int[][] resultado = new int[filasA][columnasB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasB; j++) {
                for (int k = 0; k < columnasA; k++) {
                    resultado[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        int[][] matrizA = {
                {1, 2},
                {3, 4}
        };
        int[][] matrizB = {
                {5, 6},
                {7, 8}
        };

        MultiplicacionMatrices multiplicacion = new MultiplicacionMatrices(matrizA, matrizB);
        int[][] resultado = multiplicacion.multiplicar();

        System.out.println("Resultado de la multiplicación de matrices:");
        for (int[] fila : resultado) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
