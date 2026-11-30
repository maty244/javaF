package scannerExample;

// 'import' trae herramientas de la librería estándar de Java para poder usarlas en nuestra clase.
// 'Scanner' sirve para leer datos que el usuario escribe por teclado.
import java.util.Scanner;

/**
 * TEMA 5A: Entrada de datos por teclado con 'Scanner' (versión secuencial todo en 'main').
 * Compara este archivo con 'SimpleCalculator.java' para ver cómo evoluciona usando métodos.
 */
public class NumberCompare {
    public static void main(String[] args) {

        // Creamos un objeto 'Scanner' conectado a 'System.in' (la entrada estándar = tu teclado).
        Scanner scanner = new Scanner(System.in);

        // Pedimos el primer número y 'scanner.nextInt()' pausa el programa hasta que escribas un entero y presiones Enter.
        System.out.println("Ingrese el primer número");
        int firstNumber = scanner.nextInt();

        // Pedimos y leemos el segundo número entero.
        System.out.println("Ingrese el segundo número");
        int secondNumber = scanner.nextInt();

        // Guardamos los resultados de las operaciones aritméticas en variables.
        int sum = firstNumber + secondNumber;
        int difference = firstNumber - secondNumber;

        System.out.println("La suma de a + b = " + sum);
        System.out.println("La diferencia de a - b = " + difference);

        // Estructura 'if - else' (si se cumple haz esto; si no, haz aquello):
        // 💡 MEJORA PARA PRACTICAR: ¿Qué pasa si ambos números son iguales? Ahora cae en el 'else'.
        // Podrías usar 'else if (secondNumber > firstNumber)' y dejar el 'else' final solo para cuando son iguales.
        if (firstNumber > secondNumber) {
            System.out.println("El primer número es mayor");
        } else {
            System.out.println("el segundo número es mayor o igual");
        }

        System.out.println("Fin de la app");

        // Buena práctica: cerramos el Scanner al terminar el programa para liberar recursos de memoria.
        scanner.close();
    }
}
