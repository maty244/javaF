// 'package' indica en qué carpeta/módulo está organizado este archivo dentro de 'src'.
package constantes;

/**
 * TEMA 2: Constantes ('final') y Conversión de Tipos en Operaciones.
 */
public class PracticaConstante {
    public static void main(String[] args) {

        // 'final' convierte una variable en CONSTANTE: una vez asignado su valor, Java prohíbe cambiarlo.
        // Si intentaras hacer 'TAX_RATE = 0.15;' más abajo, el código ni siquiera compilaría (daría error).
        // 💡 BUENA PRÁCTICA: Por convención, las constantes en Java se escriben en MAYÚSCULAS_CON_GUION_BAJO.
        final double TAX_RATE = 0.10; // Representa un 10% de impuesto

        // Salario bruto guardado como número entero ('int').
        int grossSalary = 3000;

        // Cálculo del salario neto:
        // 1. Primero se resuelve el paréntesis: (1 - 0.10) = 0.90
        // 2. Luego multiplica: 3000 * 0.90 = 2700.0
        // 💡 DATO CLAVE: Al multiplicar un 'int' por un 'double', Java convierte automáticamente el resultado
        // al tipo más grande/preciso ('double') para no perder los decimales.
        double netSalary = grossSalary * (1 - TAX_RATE);

        System.out.println("netSalary = " + netSalary);
    }
}
