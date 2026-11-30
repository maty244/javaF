// ✏️ Nombre de carpeta/paquete corregido: antes decía 'clasesobejtos.Sting'.
package clasesobjetos.String;

/**
 * TEMA 11B: Caja de herramientas — Métodos más importantes de 'String' y bucle 'for-each'.
 *
 * Recuerda cómo numera Java las posiciones (índices) de "Hola, mundo!":
 * Posición:  0   1   2   3   4   5   6   7   8   9  10  11
 * Carácter: 'H' 'o' 'l' 'a' ',' ' ' 'm' 'u' 'n' 'd' 'o' '!'
 * (¡Siempre se empieza a contar desde 0, incluidos espacios y signos!)
 */
public class StringMetodos {
    public static void main(String[] args) {

        // 1. length(): cuenta cuántos caracteres en total tiene el texto (incluyendo coma, espacio y '!').
        String text = "Hola, mundo!";
        System.out.println("Longitud: " + text.length()); // 12

        // 2. charAt(int index): devuelve el carácter (char) ubicado en esa posición empezando desde 0.
        // Posición 0 = 'H', posición 1 = 'o', posición 2 = 'l'.
        System.out.println("Carácter en la posición 2: " + text.charAt(2)); // 'l'

        // 3. substring(inicio, fin): recorta un pedazo de texto.
        // ⚠️ DATO CLAVE: el índice inicial (0) SÍ se incluye, pero el final (5) NO se incluye (toma 0, 1, 2, 3 y 4).
        System.out.println("Subcadena: " + text.substring(0, 5)); // "Hola,"

        // 4. toUpperCase() y toLowerCase(): devuelven copias del texto todo en MAYÚSCULAS o minúsculas.
        System.out.println("Mayúsculas: " + text.toUpperCase()); // "HOLA, MUNDO!"
        System.out.println("Minúsculas: " + text.toLowerCase()); // "hola, mundo!"

        // 5. equals(Object obj): compara si dos textos son idénticos respetando mayúsculas y minúsculas.
        String text1 = "Hola";
        String text2 = "hola";
        System.out.println("¿Son iguales? " + text1.equals(text2)); // false (porque 'H' != 'h')

        // 6. equalsIgnoreCase(String str): compara si dicen lo mismo IGNORANDO diferencias de mayúsculas/minúsculas.
        // Súper útil para correos electrónicos o respuestas del usuario como "SI" / "si" / "Si".
        System.out.println("¿Son iguales (ignorando mayúsculas)? " + text1.equalsIgnoreCase(text2)); // true

        // 7. contains(CharSequence s): devuelve 'true' si esa palabra o fragmento aparece dentro del texto.
        System.out.println("¿Contiene 'mundo'? " + text.contains("mundo")); // true

        // 8. replace(viejo, nuevo): devuelve un nuevo texto cambiando todas las apariciones de 'o' por 'a'.
        System.out.println("Reemplazado: " + text.replace('o', 'a')); // "Hala, munda!"

        // 9. trim(): elimina los espacios en blanco sobrantes al INICIO y al FINAL (no toca los del medio).
        // Muy usado al leer formularios donde el usuario dejó espacios sin querer.
        String textWithSpaces = "   Hola, mundo!   ";
        System.out.println("Sin espacios en los bordes: " + textWithSpaces.trim()); // "Hola, mundo!"

        // 10. split(separador): corta un texto cada vez que encuentra una coma "," y guarda los pedazos
        // dentro de un ARREGLO (array) de Strings: String[].
        String csvText = "Uno,Dos,Tres";
        String[] parts = csvText.split(",");

        // Ejemplo de cómo también puedes crear un arreglo manualmente con llaves { }:
        String[] parts2 = {"Uno", "Dos", "Tres", "Cuatro"};

        System.out.println("Dividido:");

        // Bucle 'for-each' (se lee: "por cada 'String part' dentro del arreglo 'parts'"):
        // Es la forma más limpia de recorrer arreglos o listas de principio a fin sin usar índices.
        for (String part : parts) {
            System.out.println(part);
        }

        // Salida en consola:
        // Uno
        // Dos
        // Tres
    }
}
