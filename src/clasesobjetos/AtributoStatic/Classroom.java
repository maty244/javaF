package clasesobjetos.AtributoStatic;

/**
 * TEMA 9A: Encapsulamiento ('private') y Atributos/Métodos 'static' vs. de Instancia.
 *
 * 💡 TIP DE DISEÑO: Como cada objeto representa a un alumno individual, en un sistema real
 * esta clase suele llamarse 'Student' (Estudiante).
 */
public class Classroom {

    // 1. ATRIBUTO DE INSTANCIA (NO tiene 'static'):
    // Cada objeto creado con 'new Classroom(...)' tendrá su PROPIO 'studentName' independiente.
    // 'private' (encapsulamiento) impide que otras clases lo toquen directo; obliga a usar getters/setters.
    private String studentName;

    // 2. ATRIBUTO ESTÁTICO ('static'):
    // Pertenece a la CLASE 'Classroom' en general, NO a un alumno individual.
    // Existe UNA SOLA copia en memoria compartida por todos los alumnos que crees.
    private static String schoolName = "Escuela Técnica Nº 1";

    // Constructor: recibe y guarda el nombre propio de este alumno.
    public Classroom(String studentName) {
        this.studentName = studentName;
    }

    // Método de instancia: puede leer tanto atributos propios ('studentName') como estáticos ('schoolName').
    public void showInfo() {
        System.out.println("Alumno: " + studentName + " | Escuela: " + schoolName);
    }

    // Getter y Setter normales (de instancia) para el nombre del alumno:
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // Getter y Setter ESTÁTICOS ('static') para el nombre de la escuela:
    // Se pueden llamar directamente con el nombre de la clase: Classroom.setSchoolName(...)
    public static String getSchoolName() {
        return schoolName;
    }

    public static void setSchoolName(String schoolName) {
        // ¡Muy buena práctica! En vez de 'this.schoolName' (que es para objetos),
        // usamos 'Classroom.schoolName' porque el atributo le pertenece a la clase.
        Classroom.schoolName = schoolName;
    }
}
