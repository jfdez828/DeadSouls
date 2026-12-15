package util;
import java.util.Scanner;

public class LectorConsola {
    private LectorConsola() {
        // Evita instanciar la clase de utilidades
    }

    public static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println(ColoresANSI.ANSI_RED + "Error: introduce un numero entero valido." + ColoresANSI.ANSI_RESET);
            scanner.next();
            System.out.print(mensaje);
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public static int leerEnteroEnRango(Scanner scanner, String mensaje, int min, int max) {
        int valor;
        do {
            valor = leerEntero(scanner, mensaje);
            if (valor < min || valor > max) {
                System.out.println(ColoresANSI.ANSI_RED + "Error: el numero debe estar entre " + min + " y " + max + "." + ColoresANSI.ANSI_RESET);
            }
        } while (valor < min || valor > max);
        return valor;
    }

    public static double leerDecimal(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println(ColoresANSI.ANSI_RED + "Error: introduce un numero decimal valido." + ColoresANSI.ANSI_RESET);
            scanner.next();
            System.out.print(mensaje);
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    public static String leerTexto(Scanner scanner, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println(ColoresANSI.ANSI_RED + "Error: el texto no puede estar vacio." + ColoresANSI.ANSI_RESET);
            }
        } while (texto.isEmpty());
        return texto;
    }

    public static boolean leerSiNo(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje + " (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                return true;
            }
            if (respuesta.equals("n") || respuesta.equals("no")) {
                return false;
            }
            System.out.println(ColoresANSI.ANSI_RED + "Error: responde con 's' o 'n'." + ColoresANSI.ANSI_RESET);
        }
    }
}
