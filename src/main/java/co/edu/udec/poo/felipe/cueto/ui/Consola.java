package co.edu.udec.poo.felipe.cueto.ui;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Consola {
    private final Scanner scanner = new Scanner(System.in);

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    public LocalDate leerFecha(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje + " (aaaa-mm-dd): ");
            try {
                return LocalDate.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha invalida. Use el formato aaaa-mm-dd.");
            }
        }
    }

    public LocalTime leerHora(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje + " (hh:mm): ");
            try {
                return LocalTime.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Hora invalida. Use el formato hh:mm.");
            }
        }
    }

    public <T> T elegir(String titulo, List<T> opciones) {
        if (opciones.isEmpty()) {
            System.out.println("No hay elementos disponibles para: " + titulo);
            return null;
        }
        System.out.println(titulo);
        for (int i = 0; i < opciones.size(); i++) {
            System.out.println((i + 1) + ". " + opciones.get(i));
        }
        while (true) {
            int numero = leerEntero("Seleccione una opcion (0 para cancelar): ");
            if (numero == 0) {
                return null;
            }
            if (numero >= 1 && numero <= opciones.size()) {
                return opciones.get(numero - 1);
            }
            System.out.println("Opcion fuera de rango.");
        }
    }

    public <T> void listar(String titulo, List<T> elementos) {
        System.out.println();
        System.out.println("--- " + titulo + " ---");
        if (elementos.isEmpty()) {
            System.out.println("(sin resultados)");
        } else {
            for (T elemento : elementos) {
                System.out.println("- " + elemento);
            }
        }
    }

    public void mensaje(String texto) {
        System.out.println(texto);
    }
}