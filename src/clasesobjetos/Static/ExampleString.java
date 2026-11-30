package clasesobjetos.Static;

/**
 * TEMA 11A: Cómo funciona 'String' en memoria (String Pool, '==' vs '.equals()' e Inmutabilidad).
 * ¡Pregunta clásica de entrevistas técnicas en Java!
 */
public class ExampleString {
    public static void main(String[] args) {
        // 'String' NO es un tipo primitivo: es una CLASE de Java que representa cadenas de texto.
        // Cuando escribes texto directo entre comillas dobles, creas un "literal de String".
        String name = "Gabriel";
        String name2 = "Gabriel";

        // Para ahorrar memoria, Java guarda los literales repetidos una sola vez en el "String Pool".
        // Ambas variables ('name' y 'name2') apuntan exactamente al MISMO objeto en memoria.
        // En objetos, '==' pregunta si apuntan a la MISMA dirección de memoria (no mira las letras).
        System.out.println("¿name y name2 son el mismo objeto? " + (name == name2)); // true

        // Al usar 'new String("Gabriel")', obligamos a Java a crear un objeto NUEVO fuera del String Pool.
        // Aunque tenga las mismas letras, 'name3' vive en otra dirección de memoria distinta.
        String name3 = new String("Gabriel");
        System.out.println("¿name3 y name son el mismo objeto? " + (name3 == name)); // false

        // 💡 REGLA DE ORO: '.equals(...)' compara letra por letra el CONTENIDO del texto.
        // Por eso en Java SIEMPRE comparamos Strings con '.equals()' y nunca con '=='.
        System.out.println("¿name3 y name tienen el mismo texto? " + name3.equals(name)); // true

        // 'toUpperCase()' fabrica y devuelve OTRO String nuevo con las letras en mayúsculas.
        // ✏️ Ortografía corregida: 'mayúsculas' lleva tilde.
        System.out.println("En mayúsculas: " + name.toUpperCase()); // GABRIEL

        // INMUTABILIDAD: Un 'String' en Java NUNCA cambia su contenido después de crearse.
        // Como arriba no guardamos el resultado en ninguna variable, 'name' sigue valiendo "Gabriel".
        System.out.println("Texto original: " + name); // Gabriel

        // Si queremos conservar el cambio, debemos guardar el nuevo String devuelto en una variable:
        String nombreMayusculas = name.toUpperCase();
        System.out.println("Resultado guardado: " + nombreMayusculas); // GABRIEL
    }
}
