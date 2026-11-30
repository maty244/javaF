package clasesobjetos.HouseClase;

/**
 * TEMA 7B: Creación y uso de Objetos (Instanciación) a partir de la clase 'House'.
 */
public class HouseMain {
    public static void main(String[] args) {

        // 'new House(4, 2, 1)' llama al constructor y crea en memoria nuestra primera casa ('myHouse')
        // con 4 puertas, 2 ventanas y tamaño 1.0.
        House myHouse = new House(4, 2, 1);

        // Usamos el setter para modificar las puertas de 'myHouse': pasa de tener 4 puertas a tener 2.
        myHouse.setDoors(2);

        // Creamos un SEGUNDO objeto independiente ('myHouse2') con sus propios valores (1 puerta, 3 ventanas, tamaño 4.0).
        // Cambiar 'myHouse' no afecta en nada a 'myHouse2'.
        House myHouse2 = new House(1, 3, 4);

        // ✏️ Ortografía corregida: decía "la cada" en lugar de "la casa".
        // Leemos cuántas puertas tiene 'myHouse2' usando su getter: imprime 1.
        System.out.println("La cantidad de puertas de la casa es: " + myHouse2.getDoors());

        // Ejecutamos un método 'void' del objeto (imprime directamente el mensaje en consola).
        myHouse2.openDoor();

        // Creo una variable para guardar el resultado de la función del cálculo y le indico que es un 'double'.
        double area = myHouse2.calculateArea();

        // ✏️ Mensaje y ortografía corregidos: antes tenía copiado el texto de "cantidad de puertas de la cada",
        // pero aquí estamos mostrando la variable 'area'.
        System.out.println("El área calculada de la casa es: " + area);
    }
}
