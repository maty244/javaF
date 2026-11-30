package clasesobjetos.HouseClase;

/**
 * TEMA 8: Clases Wrapper (Envoltorios), Autoboxing/Unboxing, 'null' y Alcance de Variables (Scope).
 *
 * Equivalencias más usadas entre primitivos y Wrappers:
 * int -> Integer | double -> Double | boolean -> Boolean | char -> Character | long -> Long
 */
public class ClaseWrapper {
    public static void main(String[] args) {
        // Imagina que estamos guardando datos de un videojuego.
        // 'int' es un tipo primitivo: guarda directamente un número entero en memoria rápida, sin métodos.
        int puntos = 10;

        // 'Integer' es la clase wrapper (envoltorio) de 'int'.
        // Guarda un entero como OBJETO y ofrece métodos útiles (convertir texto, saber el máximo entero, etc.).
        Integer monedas = Integer.valueOf(30);

        // Java también puede envolver el 'int' automáticamente. A esto se le
        // llama AUTOBOXING: es la forma corta y moderna de crear un 'Integer'.
        Integer vidas = 3;

        System.out.println("Puntos: " + puntos);
        System.out.println("Monedas: " + monedas);
        System.out.println("Vidas: " + vidas);

        // 'Integer.parseInt(...)' es un método estático que convierte un String numérico ("5") en un 'int' real (5)
        // para poder hacer cuentas matemáticas con él.
        String textoNivel = "5";
        int nivel = Integer.parseInt(textoNivel);
        System.out.println("Siguiente nivel: " + (nivel + 1)); // Suma 5 + 1 = 6

        // Gran ventaja de un Wrapper: puede guardar 'null' (significa ausencia de valor: "vacío / sin cargar").
        // Un 'int' primitivo NUNCA puede guardar 'null' (como mínimo valdría 0, que no es lo mismo que "sin puntaje").
        Integer mejorPuntaje = null;
        if (mejorPuntaje == null) {
            // ✏️ Ortografía corregida: 'Todavía' lleva tilde en la 'í'.
            System.out.println("Todavía no hay mejor puntaje.");
        }

        // ALCANCE DE VARIABLES (Scope):
        // Las llaves { } crean un bloque. Una variable declarada dentro de un bloque
        // SOLO existe ("vive") desde su declaración hasta la llave de cierre '}' de ese bloque.
        // 💡 DATO EXTRA: Al evaluar 'vidas > 0', Java saca automáticamente el 'int' dentro del 'Integer' (UNBOXING).
        if (vidas > 0) {
            // 'Double' es el wrapper de 'double', que guarda números decimales como objeto.
            Double velocidad = 2.5;
            System.out.println("Velocidad del jugador: " + velocidad);
            // Podemos usar 'vidas' aquí porque fue declarada AFUERA (antes) del bloque 'if'.
            System.out.println("Puedes jugar: te quedan " + vidas + " vidas.");
        }
        // Aquí afuera 'velocidad' ya dejó de existir porque su bloque 'if' se cerró arriba:
        // System.out.println(velocidad); // Esto daría un error de compilación.
    }
}
