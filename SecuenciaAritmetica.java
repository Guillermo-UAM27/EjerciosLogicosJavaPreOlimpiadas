public class SecuenciaAritmetica {
    private int primerTermino;
    private int diferenciaComún;
    private int n;

    public SecuenciaAritmetica(int primerTermino, int diferenciaComún, int n) {
        this.primerTermino = primerTermino;
        this.diferenciaComún = diferenciaComún;
        this.n = n;
    }

    public int calcularTermino() {
        return primerTermino + (n - 1) * diferenciaComún;
    }

    public static void main(String[] args) {
        SecuenciaAritmetica secuencia = new SecuenciaAritmetica(3, 5, 10);  // Cambia los valores para probar
        System.out.println("El 10-ésimo término de la secuencia es: " + secuencia.calcularTermino());
    }
}
