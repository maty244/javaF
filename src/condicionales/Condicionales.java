package condicionales;

/**
 * TEMA 3: Condicionales ('if', operadores relacionales/lógicos y 'switch').
 */
public class Condicionales {
    public static void main(String[] args) {
        int age = 19;
        double average = 7.5;

        // Evaluamos condiciones y guardamos el resultado ('true' o 'false') en variables booleanas:
        // '>' pregunta si es estrictamente mayor. Como 19 > 16, 'isAdult' guarda 'true'.
        boolean isAdult = age > 16;
        // '>=' pregunta si es mayor o igual. Como 7.5 >= 7, 'hasPassingGrade' guarda 'true'.
        boolean hasPassingGrade = average >= 7;

        // 'if' ejecuta el bloque entre llaves { } SOLO si la condición dentro del paréntesis es 'true'.
        // Operador lógico '&&' (AND / Y): exige que AMBAS condiciones sean verdaderas al mismo tiempo.
        // (Dato extra: '||' significa OR / O, donde basta con que una sola sea verdadera).
        if (isAdult && hasPassingGrade) {
            System.out.println("El estudiante cumple con todos los requisitos");
        }

        // '==' compara si dos valores son iguales (no confundir con '=' que sirve para asignar).
        // ⚠️ OJO AQUÍ (detalle para corregir cuando practiques):
        // 1. Si 'isAdult == false', significa que NO es adulto, ¡pero el texto dice "Es un adulto"!
        // 2. En Java, en lugar de escribir 'isAdult == false', es mucho más limpio usar '!' (operador NOT):
        //    if (!isAdult) { System.out.println("No es un adulto"); }
        if (isAdult == false) {
            System.out.println("Es un adulto");
        }

        // Comentarios de bloque con /* ... */: Java ignora todo lo que esté adentro al ejecutar.
        // Abajo tienes un ejemplo de 'switch', ideal cuando evalúas varios valores exactos de una misma variable:
        /*
        int day = 30;

        switch (day) {
            case 1: // Si day == 1
                System.out.println("Lunes");
                break; // 'break' corta el switch aquí; si lo olvidas, seguirá ejecutando los casos de abajo ("fall-through").
            case 2: // Si day == 2
                System.out.println("Martes");
                break;
            case 3: // Si day == 3
                System.out.println("Miércoles");
                break;
            default: // Se ejecuta si 'day' no coincide con ningún 'case' anterior (como el 'else' final).
                System.out.println("El dato ingresado no es válido");
        }
        */
    }
}
