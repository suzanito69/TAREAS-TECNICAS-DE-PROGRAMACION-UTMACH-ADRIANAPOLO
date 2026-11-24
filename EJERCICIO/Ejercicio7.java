/**
 * @author [ADRIAN STALIN APOLO OROSCO]
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double numero;
        int cantidad = 0;
        double suma = 0;

        System.out.println("Ingrese un número positivo (o un negativo para terminar):");
        numero = entrada.nextDouble();

        while (numero >= 0) {
            cantidad++;
            suma += numero;

            System.out.println("Ingrese otro número positivo (o un negativo para terminar):");
            numero = entrada.nextDouble();
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        entrada.close();
    }
}