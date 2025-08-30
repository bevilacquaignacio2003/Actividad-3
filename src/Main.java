public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso("Estructuras de Datos", "Prof. Carlos Ruiz");
        curso1.agregarEstudiante(new Estudiante("Juan", 20, "Ingeniería en Sistemas"));
        curso1.agregarEstudiante(new Estudiante("María", 22, "Diseño Gráfico"));
        curso1.agregarEstudiante(new Estudiante("Pedro", 21, "Medicina"));

        Curso curso2 = new Curso("Matemática Discreta", "Prof. Laura Fernández");
        curso2.agregarEstudiante(new Estudiante("Ana", 19, "Matemática"));
        curso2.agregarEstudiante(new Estudiante("Luis", 23, "Física"));

        System.out.println(curso1);
        System.out.println("-------------------------");
        System.out.println(curso2);
    }

}
