package bucles;

/**
 * TEMA 4: Bucles / Ciclos ('for', 'while' y 'do-while').
 * Sirven para repetir bloques de código sin tener que copiar y pegar líneas.
 */
public class Bucle {
    public static void main(String[] args) {

        // =========================================================================
        // 1. BUCLE 'for': Úsalo cuando SABES de antemano cuántas veces o en qué rango vas a repetir.
        // =========================================================================
        final int MAX_COUNT = 5;

        // Estructura del 'for' separada por punto y coma (;):
        // 1° Inicialización: 'int currentNumber = 2' (empieza en 2, se ejecuta una sola vez al inicio).
        // 2° Condición: 'currentNumber <= MAX_COUNT' (mientras sea <= 5, sigue dando vueltas).
        // 3° Actualización: 'currentNumber += 2' (al terminar cada vuelta, suma 2: pasa de 2 a 4, y luego a 6).
        for (int currentNumber = 2; currentNumber <= MAX_COUNT; currentNumber += 2) {
            System.out.println("Valor: " + currentNumber); // Imprime 2 y luego 4
        }
        System.out.println("sale"); // Cuando llega a 6, 6 <= 5 es falso y sale del bucle

        // =========================================================================
        // 2. BUCLE 'while': Evalúa la condición ANTES de entrar. Si empieza siendo falsa, se ejecuta 0 veces.
        // =========================================================================
        int counter = 0;    // CONTADOR: lleva la cuenta de cuántas vueltas damos (sube de 1 en 1).
        int acumulador = 0; // ACUMULADOR: va sumando valores variables en cada vuelta (como una alcancía).

        while (counter < 5) { // Repite para counter = 0, 1, 2, 3 y 4
            System.out.println("Counter: " + counter);
            acumulador = acumulador + counter; // 💡 TIP: También se puede abreviar como 'acumulador += counter;'
            counter++; // Equivale a 'counter = counter + 1;'. ¡Sin esto tendrías un bucle infinito!
        }
        // Suma total acumulada: 0 + 0 + 1 + 2 + 3 + 4 = 10
        System.out.println("Acumulador: " + acumulador);

        // =========================================================================
        // 3. BUCLE 'do-while': Primero HACE ('do') y al final PREGUNTA ('while').
        // Garantiza que el código adentro se ejecute AL MENOS UNA VEZ, aunque la condición sea falsa.
        // =========================================================================
        int counter2 = 30;
        do {
            // Aunque counter2 es 30 (mayor que 5), entra esta primera vez e imprime 30:
            System.out.println("Counter 2: " + counter2);
            counter2++; // Sube a 31
        } while (counter2 < 5); // Recién aquí revisa: ¿31 < 5? Falso -> termina el bucle.
    }
}
