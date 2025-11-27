import java.util.HashSet;   // Importar la clase HashSet, implementación de Set que evita duplicados
import java.util.Scanner;   // Importar Scanner para leer entrada desde la consola
import java.util.Set;       // Importar la interfaz Set para tipar la colección

public class ejercicio2 { // Declara la clase pública del programa

    public static void main(String[] args) { //  main: punto de entrada del programa

        // Justificación:
        // Use Set (HashSet) porque necesito almacenar nombres sin permitir repetidos.
        // HashSet no guarda elementos duplicados y permite búsquedas rápidas con contains().

        Scanner sc = new Scanner(System.in);           // Creo un Scanner para leer lo que digite el usuario
        Set<String> nombres = new HashSet<>();         // Creo un HashSet para almacenar los nombres sin duplicados

        int opcion = 0;                                // Variable para guardar la opción elegida en el menú

        // Bucle principal del menú; se repite hasta que el usuario elija salir (opción 5)
        do {
            System.out.println("\n=== GESTIÓN DE NOMBRES (SIN DUPLICADOS) ==="); // Muestra título del menú
            System.out.println("1. Agregar un nombre");                            // Opción 1: agregar
            System.out.println("2. Verificar si existe un nombre");               // Opción 2: verificar existencia
            System.out.println("3. Eliminar un nombre");                         // Opción 3: eliminar
            System.out.println("4. Ver todos los nombres");                     // Opción 4: listar todos
            System.out.println("5. Salir");                                    // Opción 5: salir
            System.out.print("Elige una opción: ");                           // Pide que el usuario elija una opción

            // Lee la opción como entero; si el usuario no ingresa un entero el programa lanzará una excepción
            opcion = sc.nextInt();        // Lee número de opción del usuario
            sc.nextLine();               // Consume el salto de línea que queda en el buffer después de nextInt()

            switch (opcion) {            // Inicia el switch para manejar las diferentes opciones
                case 1:                  // Caso 1: agregar un nombre al conjunto
                    System.out.print("Ingrese el nombre a agregar: "); // Pide el nombre al usuario
                    String nuevo = sc.nextLine().trim();              // Lee la línea y quita espacios al inicio/final
                    if (nuevo.isEmpty()) {                            // Comprueba que la cadena no esté vacía
                        System.out.println("No se permiten nombres vacíos."); // Informa que no se acepta vacío
                    } else {
                        boolean agregado = nombres.add(nuevo);        // add() intenta insertar; devuelve true si se agregó
                        if (agregado) {                               // Si add devolvió true, se insertó correctamente
                            System.out.println("✔ Nombre agregado: " + nuevo); // Confirma la inserción
                        } else {
                            System.out.println("✖ El nombre ya existe y no fue agregado: " + nuevo); // Indica duplicado
                        }
                    }
                    break; // Termina case 1 y regresa al menú

                case 2:  // Caso 2: verificar si un nombre ya existe en el conjunto
                    System.out.print("Ingrese el nombre a verificar: "); // Pide nombre a verificar
                    String consulta = sc.nextLine().trim();              // Lee la entrada del usuario y la limpia
                    if (consulta.isEmpty()) {                            // Valida que no esté vacío
                        System.out.println("Ingrese un nombre válido."); // Solicita un nombre válido
                    } else {
                        if (nombres.contains(consulta)) {                // contains() revisa existencia en O(1) aprox.
                            System.out.println("✔ El nombre sí existe: " + consulta); // Informa que existe
                        } else {
                            System.out.println("✖ El nombre no existe: " + consulta); // Informa que no existe
                        }
                    }
                    break; // Termina case 2

                case 3:  // Caso 3: eliminar un nombre del conjunto
                    System.out.print("Ingrese el nombre a eliminar: "); // Pide nombre a eliminar
                    String eliminar = sc.nextLine().trim();             // Lee y limpia la entrada
                    if (eliminar.isEmpty()) {                           // Valida entrada no vacía
                        System.out.println("Ingrese un nombre válido."); // Mensaje en caso de vacío
                    } else {
                        boolean removed = nombres.remove(eliminar);     // remove() borra el elemento si existe
                        if (removed) {                           // Si remove devuelve true, la eliminación fue exitosa
                            System.out.println("✔ Nombre eliminado: " + eliminar); // Confirma eliminación
                        } else {
                            System.out.println("✖ No se encontró el nombre: " + eliminar); // Indica que no existía
                        }
                    }
                    break; // Termina case 3

                case 4:  // Caso 4: mostrar todos los nombres almacenados
                    if (nombres.isEmpty()) {                           // Comprueba si el conjunto está vacío
                        System.out.println("No hay nombres guardados."); // Informa que está vacío
                    } else {
                        System.out.println("Nombres almacenados:");     // Encabezado antes de listar
                        for (String nombre : nombres) {                 // Recorre cada nombre en el Set (orden no garantizado)
                            System.out.println(" - " + nombre);         // Imprime cada nombre en una línea
                        }
                    }
                    break; // Termina case 4

                case 5:  // Caso 5: salir del programa
                    System.out.println("Saliendo del programa...");                 // Mensaje de salida
                    break; // Termina case 5

                default: // Si la opción ingresada no está en el menú
                    System.out.println("Opción inválida. Por favor elige un número entre 1 y 5."); // Mensaje de error
            }

            // Fin del switch; el do-while repetirá hasta que opcion sea 5

        } while (opcion != 5); // Condición que mantiene el menú activo hasta elegir salir

        sc.close(); // Cierra el Scanner para liberar recursos del sistema
    } // Fin del recurso main

} // Fin de la clase ejercicio2

