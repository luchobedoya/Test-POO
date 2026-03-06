package main.play.util;

import main.play.contenido.Genero;

import java.util.Scanner;

public class ScannerUtils {
    public static final Scanner SCANNER = new Scanner(System.in);
    public static String capturarTexto(String mensaje){
        System.out.println(mensaje + ":");
        return SCANNER.nextLine();
    }

    public static int capturarNumero(String numero) {
        System.out.println(numero + ":");
        //Solo permite ingresar enteros
        while(!SCANNER.hasNextInt()){
            System.out.println("Dato no aceptado!" + numero + " ");
            // para descartar la opcion ingresada
            SCANNER.next();
        }
        int datoNumerico = SCANNER.nextInt();
        SCANNER.nextLine();
        return datoNumerico;
    }

   /* public static double capturarDecimal(String numero) {
        System.out.println(numero + ":");
        double datoDouble;
        datoDouble = scanner.nextDouble();
        scanner.nextLine();
        return datoDouble;
    }*/

    /**
     * Captura un número decimal desde la entrada del usuario.
     * Acepta tanto punto como coma como separador decimal.
     * Valida que el valor ingresado sea un número decimal válido.
     *
     * @param message Mensaje a mostrar al usuario
     * @return El número decimal capturado
     */
    public static Double capturarDecimal(String message) {
        System.out.println(message + ": ");

        while (true) {
            String input = SCANNER.nextLine().trim().replace(",", ".");

            // Validar que no esté vacío
            if (input.isEmpty()) {
                System.out.println("El valor no puede estar vacío. Intente nuevamente: ");
                continue;
            }

            // Intentar convertir a double
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Dato no válido. Ingrese un número decimal: ");
            }
        }
    }

    public static Genero capturarGenero(String message) {
        System.out.println(message + ": ");
        while (true) {
            String generoInput = SCANNER.nextLine().trim();

            if (generoInput.isEmpty()) {
                System.out.println("El género no puede estar vacío. Intente nuevamente.");
                continue;
            }

            try {
                return Genero.valueOf(generoInput.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Género no válido. Intente nuevamente.");
            }
        }
    }
}
