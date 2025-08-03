import java.util.ArrayList;

public class Curso {
    String nombreCurso;
    Profesor profesor;
    ArrayList<Estudiante> estudiantes = new ArrayList<>();
    public Curso(String nombreCurso, Profesor profesor) {
        this.nombreCurso = nombreCurso;
        this.profesor = profesor;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarCurso() {
        System.out.println("Curso: " + nombreCurso);
        System.out.print("Profesor: ");
        profesor.mostrar();

        System.out.println("Estudiantes:");
        for (Estudiante e : estudiantes) {
            e.mostrar();
        }
    }
}
