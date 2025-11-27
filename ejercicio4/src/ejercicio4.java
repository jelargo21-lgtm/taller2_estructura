import java.util.LinkedList; // Importa LinkedList, estructura ideal para inserciones frecuentes
import java.util.Scanner;    // Importa Scanner para leer datos del usuario

public class ejercicio4 { // Declaración de la clase principal del ejercicio

    public static void main(String[] args) { // recurso main: punto de entrada del programa

        // Justificación:
        // Use LinkedList porque en un editor de texto simple se insertan palabras
        // en posiciones intermedias constantemente.
        // En un ArrayList cada inserción mueve muchos elementos (ineficiente).
        // En LinkedList solo se ajustan nodos → inserciones rápidas y eficientes en posiciones intermedias.

        LinkedList<String> texto = new LinkedList<>(); // Creo una LinkedList que representa el texto palabra por palabra

        Scanner sc = new Scanner(System.in); // Scanner para leer entrada del usuario
        int opcion = 0; // Variable para el menú de opciones

        // Iniciamos un menú interactivo
        do {
            System.out.println("\n=== EDITOR DE TEXTO SIMPLE (LinkedList) ==="); // Título del programa
            System.out.println("1. Agregar palabra al final");  // Opción 1: agregar al final
            System.out.println("2. Insertar palabra en posición"); // Opción 2: insertar en el medio
            System.out.println("3. Eliminar palabra"); // Opción 3: borrar una palabra
            System.out.println("4. Mostrar texto completo"); // Opción 4: imprimir el texto
            System.out.println("5. Salir"); // Opción 5: terminar
            System.out.print("Seleccione una opción: "); // Mensaje pidiendo elección al usuario

            opcion = sc.nextInt(); // Leemos la opción elegida
            sc.nextLine();         // Consumimos el salto de línea que queda

            switch (opcion) { // Inicia evaluación de la opción

                case 1: // Caso 1: agregar palabra al final
                    System.out.print("Ingrese la palabra: "); // Solicita palabra
                    String palabraFinal = sc.nextLine(); // Lee la palabra
                    texto.add(palabraFinal); // Agrega al final de la LinkedList
                    System.out.println("✔ Palabra agregada al final."); // Confirmación
                    break; // Termina este caso

                case 2: // Caso 2: insertar palabra en una posición específica
                    System.out.print("Ingrese la palabra a insertar: "); // Pide palabra
                    String palabra = sc.nextLine(); // Lee palabra

                    System.out.print("Ingrese la posición donde insertar (0 en adelante): "); // Pide índice
                    int posicion = sc.nextInt(); // Lee posición
                    sc.nextLine();               // Limpia salto de línea

                    if (posicion < 0 || posicion > texto.size()) { // Valida que la posición sea válida
                        System.out.println("error Posición inválida."); // Error si fuera de rango
                    } else {
                        texto.add(posicion, palabra); // Inserta la palabra en la posición deseada
                        System.out.println("✔ Palabra insertada en la posición " + posicion); // Confirmación
                    }
                    break; // Termina este caso

                case 3: // Caso 3: eliminar palabra
                    System.out.print("Ingrese la posición a eliminar: "); // Pide índice
                    int posEliminar = sc.nextInt(); // Lee índice
                    sc.nextLine();                  // Limpia buffer

                    if (posEliminar < 0 || posEliminar >= texto.size()) { // Valida si existe esa posición
                        System.out.println("error Posición inválida."); // Error si fuera de rango
                    } else {
                        texto.remove(posEliminar); // Elimina nodo en esa posición
                        System.out.println("✔ Palabra eliminada."); // Confirmación
                    }
                    break; // Termina este caso

                case 4: // Caso 4: mostrar el texto completo
                    if (texto.isEmpty()) { // Verifica si la lista está vacía
                        System.out.println("El texto está vacío."); // Mensaje si no hay palabras
                    } else {
                        System.out.println("Texto actual: "); // Encabezado
                        for (String p : texto) { // Recorre cada palabra de la LinkedList
                            System.out.print(p + " "); // Imprime cada palabra seguida de un espacio
                        }
                        System.out.println(); // Salto de línea final
                    }
                    break; // Termina este caso

                case 5: // Caso 5: salir del programa
                    System.out.println("Saliendo del editor..."); // Mensaje de salida
                    break; // Fin de la ejecución

                default: // Cualquier otra opción no válida
                    System.out.println("error Opción no válida."); // Mensaje de error
            }

        } while (opcion != 5); // Repite el menú hasta que se elija salir

        sc.close(); // Cierra el Scanner para liberar recursos
    }
}
