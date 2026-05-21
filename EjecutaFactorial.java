import java.util.Scanner;

public class EjecutaFactorial {

    public static void main(String[] args) {

        int n;

        Scanner teclado = new Scanner(System.in);

        Factorial objFactorial = new Factorial();

        System.out.print("Ingrese Numero: ");
        n = teclado.nextInt();

        objFactorial.EstablecerNumero(n);
        objFactorial.CalcularFactorial();

        System.out.println("******** RESULTADOS ********");
        System.out.println("El factorial es: " +
                objFactorial.ObtenerFactorial());

    }

}