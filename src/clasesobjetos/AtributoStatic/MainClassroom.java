package clasesobjetos.AtributoStatic;

/**
 * TEMA 9B: Demostración práctica de cómo funciona un atributo 'static' compartido.
 */
public class MainClassroom {
    public static void main(String[] args) {

        // Creamos dos objetos distintos: cada uno tiene su propio 'studentName',
        // pero AMBOS miran al mismo 'schoolName' estático ("Escuela Técnica Nº 1").
        Classroom student1 = new Classroom("María");
        Classroom student2 = new Classroom("Juan");

        // Ambos muestran "Escuela Técnica Nº 1":
        student1.showInfo();
        student2.showInfo();

        // Cambiamos el atributo 'static' llamando al método directamente desde la CLASE 'Classroom'
        // (fíjate que no necesitamos hacer student1.setSchoolName, porque es global para toda la clase).
        Classroom.setSchoolName("Escuela 2");

        // ¡Magia de 'static'! Al cambiar esa única variable compartida,
        // ahora TANTO María como Juan pasan a mostrar "Escuela 2" automáticamente:
        student1.showInfo();
        student2.showInfo();
    }
}
