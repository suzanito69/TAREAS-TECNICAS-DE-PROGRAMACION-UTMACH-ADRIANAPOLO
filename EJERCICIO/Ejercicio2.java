/**
 * @author [ADRIAN STALIN APOLO OROSCO]
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int num1;
        int num2;

        System.out.println("Ingrese el primer número entero:");
        num1 = entrada.nextInt();

        System.out.println("Ingrese el segundo número entero:");
        num2 = entrada.nextInt();

        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        double division = (double) num1 / num2;
        int residuo = num1 % num2;

        System.out.println("\n--- RESULTADOS DE LAS OPERACIONES ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División: " + division);
        System.out.println("Residuo: " + residuo);

        entrada.close();
    }
}