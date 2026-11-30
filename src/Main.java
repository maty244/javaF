/**
 * TEMA 1: Variables y Tipos de Datos Primitivos en Java.
 *
 * Todo programa en Java vive dentro de una 'class' (clase).
 * El nombre de la clase pública ('Main') DEBE coincidir exactamente con el nombre del archivo ('Main.java').
 */
public class Main {

    // 'main' es el punto de entrada: aquí empieza a ejecutarse tu programa línea por línea.
    public static void main(String[] args) {

        // 1. ENTEROS: 'long' guarda números enteros muy grandes (usa 64 bits de memoria).
        // 💡 TIP: Para una edad normal suele usarse 'int' (32 bits) o 'byte' (-128 a 127) para ahorrar memoria.
        // Si escribes un número gigante en un 'long', debes poner una 'L' al final (ej: 9000000000L).
        long age = 23;

        // 'System.out.println' imprime texto en consola y hace un salto de línea al final.
        // El signo '+' entre un texto (String) y una variable los UNE (a esto se le llama "concatenar").
        System.out.println("age = " + age);

        // 2. DECIMALES: 'float' guarda números con decimales de precisión simple (32 bits).
        // Lleva 'F' al final obligatoriamente porque Java asume por defecto que todo decimal es 'double' (64 bits).
        // 💡 TIP: En Java casi siempre se usa 'double' para decimales, o 'BigDecimal' si trabajas con dinero real.
        float price = 19.99F;

        // 3. DECLARACIÓN Y ASIGNACIÓN SEPARADAS:
        // Aquí declaramos dos variables enteras ('int') en una sola línea, aún sin darles valor.
        int xAxis, yAxis;
        // Luego les asignamos un valor usando el operador '=' (asignación, NO significa igualdad matemática).
        xAxis = 10;
        yAxis = 20;

        // 4. REASIGNACIÓN:
        // Como 'age' ya existe, NO volvemos a escribir su tipo ('long'). Solo cambiamos su valor de 23 a 30.
        age = 30;
        System.out.println("age = " + age);

        System.out.println("xAxis = " + xAxis);
        System.out.println("yAxis = " + yAxis);

        // 5. CARACTERES: 'char' guarda UN SOLO carácter (letra, número o símbolo) y SIEMPRE usa comillas simples ' '.
        // (Las comillas dobles " " en Java son exclusivas para textos largos de tipo String).
        char initial = 'G';
        System.out.println("initial = " + initial);

        // 6. BOOLEANOS: 'boolean' solo acepta dos valores posibles: 'true' (verdadero) o 'false' (falso).
        // Es fundamental para tomar decisiones con 'if' y controlar bucles.
        boolean isTeacher = true;

        // 💡 MEJORA PARA PRACTICAR: 'price' e 'isTeacher' se crearon pero aún no se imprimen en consola.
        // Prueba agregar abajo: System.out.println("price = " + price + ", isTeacher = " + isTeacher);
    }
}