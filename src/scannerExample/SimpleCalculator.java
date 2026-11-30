package scannerExample;

import java.util.Scanner;

/**
 * TEMA 5B: Métodos (Funciones) y Modularización.
 * Hace lo mismo que 'NumberCompare.java', pero dividiendo el trabajo en métodos pequeños y reutilizables.
 * Así 'main' queda limpio y fácil de leer como un índice de pasos.
 */
public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reutilizamos el MISMO método 'getNumber' dos veces cambiando solo el mensaje (Principio DRY: No te repitas).
        // El valor que retorna 'getNumber' se guarda en 'first' y luego en 'second'.
        int first = getNumber(scanner, "Ingrese el primer número");

        int second = getNumber(scanner, "Ingrese el segundo número");

        // Llamamos a métodos 'void' pasando 'first' y 'second' como argumentos.
        printArithmeticOperations(first, second);

        compareNumber(first, second);

        // 💡 MEJORA: Igual que en NumberCompare, conviene cerrar el Scanner al terminar: scanner.close();
    }

    /**
     * Método CON retorno ('int'): pide un número al usuario y lo devuelve a quien lo llamó.
     * @param scanner Objeto lector de teclado.
     * @param message Texto que se mostrará en pantalla.
     * @return El número entero ingresado por el usuario.
     */
    public static int getNumber(Scanner scanner, String message) {
        System.out.println(message);
        int number = scanner.nextInt();
        return number; // 'return' envía el valor de vuelta hacia 'main' y termina este método.
    }

    /**
     * Método SIN retorno ('void'): solo ejecuta una acción (imprimir resultados), no devuelve ningún dato.
     */
    public static void printArithmeticOperations(int firstNumber, int secondNumber) {
        // 💡 DATO CLAVE: Los paréntesis en (firstNumber + secondNumber) son OBLIGATORIOS aquí.
        // Sin paréntesis, Java uniría texto con número ("... = " + 5 + 3 daría "... = 53" en vez de 8).
        System.out.println("La suma de a + b = " + (firstNumber + secondNumber));
        System.out.println("La diferencia de a - b = " + (firstNumber - secondNumber));
    }

    /**
     * Método 'void' encargado únicamente de comparar ambos números y mostrar cuál es mayor.
     */
    public static void compareNumber(int first, int second) {
        if (first > second) {
            System.out.println("El primer número es mayor");
        } else {
            System.out.println("el segundo número es mayor o igual");
        }
    }
}
