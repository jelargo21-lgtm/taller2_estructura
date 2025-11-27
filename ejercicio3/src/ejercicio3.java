import java.util.HashMap; // Importa la clase HashMap, que implementa una tabla hash (clave→valor)
import java.util.Map;     // Importa la interfaz Map para tipar la colección como un mapa
import java.util.Scanner; // Importa Scanner para leer entrada desde la consola

public class ejercicio3 { // Declara la clase pública llamada ejercicio3

    public static void main(String[] args) { //  main: punto de entrada del programa

        // Justificación:
        // Use HashMap (Map) porque necesitaba asociar una clave (nombre)
        // con un valor (edad). HashMap permite búsquedas, inserciones y eliminaciones
        // rápidas por clave en tiempo promedio O(1), por eso es ideal para consultas por nombre.

        Scanner sc = new Scanner(System.in);              // Crea un Scanner para leer datos desde la consola
        Map<String, Integer> directorio = new HashMap<>(); // Crea un HashMap que mapeará nombre -> edad

        int opcion = 0; // Variable para almacenar la opción seleccionada en el menú

        // Iniciamos el ciclo do-while para mostrar el menú hasta que el usuario decida salir
        do {
            System.out.println("\n=== CONSULTA DE EDADES (HashMap) ==="); // Muestra título del menú
            System.out.println("1. Agregar o actualizar persona");       // Opción 1: agregar o actualizar un registro
            System.out.println("2. Consultar edad por nombre");           // Opción 2: consultar la edad dado el nombre
            System.out.println("3. Eliminar persona");                    // Opción 3: eliminar un registro
            System.out.println("4. Ver todo el directorio");              // Opción 4: listar todos los registros
            System.out.println("5. Salir");                               // Opción 5: salir del programa
            System.out.print("Elige una opción: ");                       // Pide que el usuario ingrese la opción

            opcion = sc.nextInt(); // ojo Lee la opción elegida como entero
            sc.nextLine();         // Consume el salto de línea que queda después de nextInt()

            switch (opcion) { // Evalúa la opción ingresada por el usuario

                case 1: // Caso 1: agregar o actualizar una persona en el directorio
                    System.out.print("Ingrese el nombre: "); // Pide el nombre al usuario
                    String nombre = sc.nextLine().trim();   // Lee la línea y elimina espacios al inicio y final
                    if (nombre.isEmpty()) {                  // Verifica que el nombre no esté vacío
                        System.out.println("Nombre no válido. Intenta de nuevo."); // Mensaje si está vacío
                        break; // Termina este caso y vuelve al menú
                    }
                    System.out.print("Ingrese la edad: "); // Pide la edad al usuario
                    int edad = sc.nextInt();               // Lee la edad como entero
                    sc.nextLine();                         // Limpia el salto de línea del buffer
                    directorio.put(nombre, edad);          // Inserta o actualiza la entrada nombre->edad en el HashMap
                    System.out.println("✔ Registro guardado: " + nombre + " → " + edad + " años"); // Confirmación
                    break; // Sale del case 1

                case 2: // Caso 2: consultar la edad por nombre (operación principal solicitada)
                    System.out.print("Ingrese el nombre a consultar: "); // Pide el nombre a consultar
                    String consulta = sc.nextLine().trim();              // Lee y limpia la entrada
                    if (consulta.isEmpty()) {                            // Valida que no esté vacío
                        System.out.println("Ingrese un nombre válido."); // Mensaje si la entrada es vacía
                        break; // Vuelve al menú
                    }
                    if (directorio.containsKey(consulta)) {              // Comprueba si el nombre existe como clave
                        int edadEncontrada = directorio.get(consulta);  // Obtiene la edad asociada a la clave
                        System.out.println(consulta + " tiene " + edadEncontrada + " años."); // Muestra resultado
                    } else {
                        System.out.println("No se encontró a " + consulta + " en el directorio."); // Si no existe
                    }
                    break; // Sale del case 2

                case 3: // Caso 3: eliminar una persona del directorio
                    System.out.print("Ingrese el nombre a eliminar: "); // Pide el nombre a eliminar
                    String eliminar = sc.nextLine().trim();             // Lee la entrada y la limpia
                    if (eliminar.isEmpty()) {                           // Valida que no sea cadena vacía
                        System.out.println("Ingrese un nombre válido."); // Mensaje si vacío
                        break; // Vuelve al menú
                    }
                    Integer eliminado = directorio.remove(eliminar); // remove() borra la clave y devuelve el valor previo
                    if (eliminado != null) {                   // Si returned value no es null, la eliminación fue exitosa
                        System.out.println("✔ " + eliminar + " eliminado. Tenía " + eliminado + " años."); // Confirmación
                    } else {
                        System.out.println("No se encontró a " + eliminar + " en el directorio."); // Si no existía
                    }
                    break; // Sale del case 3

                case 4: // Caso 4: mostrar todo el contenido del directorio
                    if (directorio.isEmpty()) {                         // Comprueba si el mapa está vacío
                        System.out.println("El directorio está vacío."); // Mensaje si no hay registros
                    } else {
                        System.out.println("Directorio completo (Nombre : Edad):"); // Encabezado de la lista
                        for (Map.Entry<String, Integer> entry : directorio.entrySet()) { // Recorre cada par clave→valor
                            System.out.println(" - " + entry.getKey() + " : " + entry.getValue() + " años"); // Imprime cada registro
                        }
                    }
                    break; // Sale del case 4

                case 5: // Caso 5: salir del programa
                    System.out.println("Saliendo..."); // Mensaje de salida
                    break; // Sale del case 5

                default: // Si la opción ingresada no coincide con ninguna válida
                    System.out.println("Opción inválida. Por favor, elige un número entre 1 y 5."); // Mensaje de error
            }

            // Fin del switch. El do-while repetirá hasta que opcion sea 5.

        } while (opcion != 5); // Condición de repetición del menú: salir cuando el usuario elija 5

        sc.close(); // Cierra el Scanner para liberar recursos del sistema
    } // Fin del recurso main

} // Fin de la clase ejercicio3

