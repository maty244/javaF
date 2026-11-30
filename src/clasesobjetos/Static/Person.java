package clasesobjetos.Static;

/**
 * TEMA 10: Sobrecarga de Constructores y sobrescritura de 'toString()' (@Override).
 * (Esta estructura con atributos privados + constructor vacío + getters/setters se conoce mucho en Java como "POJO" o "JavaBean").
 */
public class Person {

    // Atributos privados (encapsulados):
    private String name;
    // 💡 TIP DE CONVENCIÓN: En camelCase de inglés suele escribirse 'lastName' (con la 'N' mayúscula).
    private String lastname;

    // 1. CONSTRUCTOR VACÍO (sin parámetros):
    // Permite crear una persona vacía 'new Person()' y cargarle los datos después con 'setName(...)'.
    public Person() {
    }

    // 2. CONSTRUCTOR CON PARÁMETROS (Sobrecarga de constructores):
    // Java permite tener varios constructores en la misma clase siempre que reciban distintos parámetros.
    // Este permite crear la persona ya completa en un solo paso: 'new Person("Mati", "Pérez")'.
    public Person(String name, String lastname) {
        this.name = name;
        this.lastname = lastname;
    }

    // Getters y Setters para acceder y modificar los atributos privados de forma controlada:
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    // '@Override' le indica a Java que estamos SOBRESCRIBIENDO un método heredado de la clase base 'Object'.
    // Sin 'toString()', hacer System.out.println(persona) imprimiría algo raro como "Person@6d06d69c".
    // Con 'toString()', Java imprime automáticamente este texto prolijo con los valores reales del objeto.
    // 💡 RETO: Crea una clase 'MainPerson' en esta carpeta para instanciar un 'Person' e imprimirlo con println.
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", lastname='" + lastname + '\'' +
                '}';
    }
}
