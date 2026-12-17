// El paquete organiza las clases. Ambas clases pertenecen al mismo paquete.
package clasesobjetos.metodoStatic;

// Esta clase agrupa operaciones matemáticas que podemos reutilizar.
public class MathExample {
    // public: permite llamar al método desde otras clases.
    // static: el método pertenece a la clase; no necesitas crear un objeto con new.
    // int: el resultado que devuelve es un número entero.
    // add: nombre del método (significa "sumar").
    // number1 y number2: parámetros que reciben los valores de cada llamada.
    public static int add(int number1, int number2) {
        // return devuelve la suma a quien llamó al método y termina su ejecución.
        // Este método calcula; no imprime nada en la consola.
        return number1 + number2;
    }

    // Tiene la misma estructura, pero resta el segundo número al primero.
    // El orden importa: subtract(10, 20) devuelve -10.
    public static int subtract(int number1, int number2) {
        return number1 - number2;
    }

    // Otro ejemplo: calcular el precio de varias unidades del mismo producto.
    public static int multiply(int number1, int number2) {
        // En Java, el operador * significa multiplicación.
        return number1 * number2;
    }
}
