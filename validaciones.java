package validaciones;

import java.util.Scanner;

public class validaciones {
    public static void main(String[] args) {
        // Inicializamos el scanner para capturar datos de la consola
        Scanner entrada = new Scanner(System.in);
        
        /* SISTEMA DE INGRESO DE EDADES CON VALIDACIÓN */

        // --- Bloque para el nombre ---
        System.out.println("Ingrese su nombre: ");
        String nombre = entrada.nextLine();
    
        // Validación: Mientras el nombre esté vacío o solo tenga espacios, repite la petición
        while (nombre.isBlank()) {
            System.err.println("Error: El nombre no puede quedar vacío. Inténtelo de nuevo:");
            nombre = entrada.nextLine();
        }
        
        // --- Bloque para la edad ---
        System.out.println("Ingrese su edad: ");
        int edad = entrada.nextInt();

        // Validación de rango: La edad debe ser coherente (entre 0 y 130 años)
        while (edad < 0 || edad > 130) {
            System.err.println("Error: Edad no válida. Ingrese un valor entre 0 y 130:");
            edad = entrada.nextInt();
        }

        // --- Salida de datos finales ---
        System.out.println("\n--- Datos registrados correctamente ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);

    }
}
