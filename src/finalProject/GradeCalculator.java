package finalProject;

import java.util.Scanner;

/**
 * TEMA 6 (PROYECTO INTEGRADOR): Calculadora de Promedio de Calificaciones.
 * Combina todo lo aprendido: variables, tipos de datos, Scanner, condicionales y bucle 'do-while'.
 */
public class GradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variable bandera ('flag') que decidirá si el usuario quiere cargar otro estudiante o salir.
        boolean repeat;

        // Usamos 'do-while' porque queremos pedir los datos de al menos UN estudiante sí o sí,
        // y recién al final preguntar si desea repetir el proceso.
        do {
            System.out.println("Ingrese la edad");
            int age = scanner.nextInt();

            System.out.println("Ingrese tres calificaciones");
            int grade1 = scanner.nextInt();
            int grade2 = scanner.nextInt();
            int grade3 = scanner.nextInt();

            // Sumamos las tres notas enteras.
            int sum = grade1 + grade2 + grade3;

            // 💡 DATO CLAVE DE JAVA (¡muy importante en exámenes!):
            // Se divide por '3.0' (double) y NO por '3' (int).
            // Si hicieras 'sum / 3', Java haría DIVISIÓN ENTERA y borraría los decimales (ej: 17 / 3 daría 5.0 en vez de 5.666...).
            // Al poner '3.0', fuerzas a Java a hacer división con decimales exactos.
            double average = sum / 3.0;

            // 💡 MEJORA PARA PRACTICAR: Podrías mostrar también el promedio calculado (ej: con String.format("%.2f", average)).
            if (average >= 6) {
                System.out.println("Aprobado " + "Edad: " + age);
            } else {
                System.out.println("Desaprobado " + "Edad: " + age);
            }

            // Preguntamos si quiere repetir el ciclo:
            System.out.println("¿Desea ingresar nuevos datos? (1 para si, 0 para no)");
            int option = scanner.nextInt();

            // Truco limpio: 'option == 1' evalúa a 'true' si ingresó 1, o 'false' si ingresó cualquier otro número.
            // Ese resultado booleano se guarda directo en 'repeat' sin necesitar otro 'if-else'.
            repeat = option == 1;

        } while (repeat); // Mientras 'repeat' sea 'true', vuelve arriba al 'do'.

        System.out.println("Programa finalizado");
        scanner.close();
    }
}
