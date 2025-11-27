import java.util.LinkedList;   // Importar LinkedList porque será la clase que implementará la cola (Queue)
import java.util.Queue;        // Importar la interfaz Queue para manejar turnos
import java.util.Scanner;      // Importar Scanner para leer datos del usuario

public class ejercicio1 {

    public static void main(String[] args) {

        // ---- JUSTIFICACIÓN DE LA ESTRUCTURA ----
        // Usamos una Queue (cola) porque respeta el orden FIFO
        // es decir, el primero en llegar es el primero en ser atendido.
        // Esto simula exactamente el sistema de turnos en la vida real,
        //como en la fila que hacemos en los suoermercados, bancos,etc


        Scanner sc = new Scanner(System.in);  // Creo un objeto Scanner para leer entrada del usuario

        Queue<String> turnos = new LinkedList<>();
        // Creo una cola llamada "turnos"
        // LinkedList permite usarla como cola porque implementa la interfaz Queue

        int opcion;   // Variable para almacenar la opción del menú

        // Iniciamos un ciclo do-while para que el menú se repita hasta que el usuario elija salir
        do {
            // Mostramos el menú en pantalla
            System.out.println("\n=== SISTEMA DE TURNOS ===");
            System.out.println("1. Agregar un turno");
            System.out.println("2. Atender siguiente turno");
            System.out.println("3. Ver turnos en espera");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();  // se Lee la opción del usuario
            sc.nextLine();          // Limpiamos el buffer por si quedó un salto de línea

            // Iniciamos un switch para ejecutar la opción seleccionada por el usuario
            switch (opcion) {

                case 1:   // Opción para agregar un turno
                    System.out.print("Nombre del usuario: "); // Pedimos nombre
                    String nombre = sc.nextLine();            // Leemos el nombre
                    turnos.add(nombre);                       // Agregamos el nombre a la cola
                    System.out.println("✔ Turno agregado correctamente.");
                    break;

                case 2:   // Opción para atender el siguiente turno
                    if (turnos.isEmpty()) {                   // Verificamos si la cola está vacía
                        System.out.println("No hay turnos para atender.");  // Si no hay nadie, le avisamos
                    } else {
                        String atendido = turnos.poll();      // poll(): obtiene y elimina el primer elemento de la cola
                        System.out.println("▶ Atendiendo a: " + atendido); // Mostramos a quién atendemos
                    }
                    break;

                case 3:   // Opción para ver turnos pendientes
                    if (turnos.isEmpty()) {                    // Si la cola está vacía
                        System.out.println("No hay turnos en espera.");
                    } else {
                        System.out.println("Turnos en espera: " + turnos);  // Mostramos todos los turnos
                    }
                    break;

                case 4:   // Opción para salir del programa
                    System.out.println("Saliendo...");         // Mensaje de salida
                    break;

                default:   // Si el usuario ingresa un número inválido
                    System.out.println("Opción inválida.");    // Avisamos del error
            }

        } while (opcion != 4);  // Repetimos el menú hasta que la opción sea 4 (salir)

        sc.close();   // Cerramos el Scanner para liberar recursos
    }
}

