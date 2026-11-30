// 💡 TIP DE CONVENCIÓN: En proyectos reales de Java, los nombres de paquetes van siempre todo en minúsculas (ej: clasesobjetos.houseclase).
package clasesobjetos.HouseClase;

/**
 * TEMA 7A: Clases, Objetos, Constructores, 'this' y Métodos (POO - Programación Orientada a Objetos).
 *
 * Una CLASE ('House') es como el PLANO o MOLDE de arquitectura.
 * A partir de este plano podremos construir muchas casas reales (OBJETOS) en 'HouseMain'.
 */
public class House {

    // 1. ATRIBUTOS (características o estado que tendrá cada casa):
    // ✏️ Ortografía inglés corregida: 'doors' (puertas lleva doble 'o', antes estaba como 'dors').
    // 💡 MEJORA FUTURA: En POO se acostumbra poner 'private' delante de cada atributo (ej: private int doors;)
    // para protegerlos, tal como ya hiciste muy bien en 'Classroom' y 'Person'.
    int doors;
    int windows;
    double size;

    // 2. CONSTRUCTOR: Es un bloque especial que sirve para INICIALIZAR los objetos al crearlos con 'new'.
    // Fíjate en sus dos reglas: se llama EXACTAMENTE igual que la clase ('House') y NO lleva 'void' ni tipo de retorno.
    public House(int doors, int windows, double size) {
        // 'this.doors' se refiere al atributo de ESTA casa; 'doors' (a la derecha) es el dato que llegó por parámetro.
        // Usamos 'this' para que Java no se confunda cuando ambos tienen el mismo nombre.
        this.doors = doors;
        this.windows = windows;
        this.size = size;
    }

    // 3. GETTERS Y SETTERS:
    // - 'get' (obtener): lee y devuelve el valor actual de un atributo.
    // - 'set' (establecer): permite cambiar el valor de un atributo después de haber creado el objeto.
    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public int getWindows() {
        return windows;
    }

    public void setWindows(int windows) {
        this.windows = windows;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    // 4. MÉTODOS DE COMPORTAMIENTO (qué acciones sabe hacer una casa):

    // Método que hace una tarea específica.
    // Lleva 'void' porque solo ejecuta una acción (imprimir) y NO retorna ningún dato.
    public void openDoor() {
        // ✏️ Ortografía corregida: 'está' lleva tilde cuando viene del verbo estar.
        System.out.println("La puerta está abierta");
    }

    // Método que calcula un resultado y promete devolver un 'double' usando 'return'.
    public double calculateArea() {
        // 💡 NOTA LÓGICA: Aquí multiplica tamaño por puertas como práctica de operación.
        // En un caso real, si tuvieras 'width' (ancho) y 'length' (largo), el área sería 'width * length'.
        return size * doors;
    }
}