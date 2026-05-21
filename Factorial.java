public class Factorial {

    private int numero;
    private int factorial = 1;

    public void EstablecerNumero(int n) {
        numero = n;
    }

    public void CalcularFactorial() {

        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
        }

    }

    public int ObtenerFactorial() {
        return factorial;
    }

}