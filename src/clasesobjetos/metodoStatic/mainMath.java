package clasesobjetos.metodoStatic;

public class mainMath {
    // main es el punto de entrada de este programa.
    // public: Java puede acceder al método para iniciar el programa.
    // static: Java puede ejecutarlo sin crear un objeto de mainMath.
    // void: no devuelve un resultado.
    // String[] args: recibe argumentos de texto al ejecutar el programa.
    // En estos ejemplos no utilizamos args.
    public static void main(String[] args) {
        // 1. LLAMAR A UN MÉTODO STATIC
        // La forma de llamarlo es: NombreClase.nombreMetodo(argumentos).
        // No necesitamos escribir: MathExample calculadora = new MathExample();
        // 10 y 20 son argumentos: los valores que reciben number1 y number2.
        // add devuelve 30 y lo guardamos en la variable result.
        int result = MathExample.add(10, 20);
        // println muestra el mensaje y luego salta a la siguiente línea.
        // Al combinar texto y un número con +, se forma un mensaje de texto.
        System.out.println("Suma: 10 + 20 = " + result);

        // Reutilizamos result: reemplazamos su valor anterior (30) por -10.
        // No repetimos int porque la variable ya está declarada.
        result = MathExample.subtract(10, 20);
        System.out.println("Resta: 10 - 20 = " + result);

        // 2. EJEMPLO COTIDIANO: COMPRAR CUADERNOS
        // Usamos enteros para representar precios en pesos, sin decimales.
        int precioCuaderno = 1500;
        int cantidadCuadernos = 3;
        // También podemos pasar variables como argumentos.
        int totalCuadernos = MathExample.multiply(precioCuaderno, cantidadCuadernos);
        System.out.println("3 cuadernos de $1500 cuestan: $" + totalCuadernos);

        // Sumamos el precio de un lápiz al total de los cuadernos.
        int precioLapiz = 500;
        int totalCompra = MathExample.add(totalCuadernos, precioLapiz);
        System.out.println("Total con un lápiz de $500: $" + totalCompra);

        // Calculamos cuánto dinero sobra después de pagar.
        int dineroDisponible = 10000;
        int vuelto = MathExample.subtract(dineroDisponible, totalCompra);
        System.out.println("Si pagas con $10000, tu vuelto es: $" + vuelto);

        // 3. USAR DIRECTAMENTE EL RESULTADO
        // Primero se ejecuta add(4, 6); luego println muestra su resultado.
        System.out.println("Otra suma: 4 + 6 = " + MathExample.add(4, 6));

        // static NO significa que el resultado sea fijo: depende de los argumentos.
        // Cada llamada recibe sus propios valores y calcula un nuevo resultado.
        // Reto: cambia cantidadCuadernos a 4 y predice el total y el vuelto.
        // Después ejecuta el programa para comprobar tu respuesta.
    }
}
