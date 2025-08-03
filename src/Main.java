public class Main {
    public static void main(String[] args) {
        Profesor profe = new Profesor("Mario López");
        Curso curso = new Curso("Lenguaje", profe);

        Estudiante e1 = new Estudiante("Ana Gómez");
        Estudiante e2 = new Estudiante("Luis Pérez");

        curso.agregarEstudiante(e1);
        curso.agregarEstudiante(e2);

        curso.mostrarCurso();
    }
}
