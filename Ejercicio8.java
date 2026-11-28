/**
 * @author [ADRIAN STALIN APOLO OROSCO]
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String contrasena;

        System.out.println("Ingrese la contraseña:");
        contrasena = entrada.nextLine();

        while (!contrasena.equals("java2026")) {
            System.out.println("Contraseña incorrecta. Intente nuevamente:");
            contrasena = entrada.nextLine();
        }

        System.out.println("Acceso concedido.");

        entrada.close();
    }
}