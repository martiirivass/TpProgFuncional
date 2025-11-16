import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Rogelio", 8.5, "Matemática"),
                new Alumno("Olivia", 6.0, "Historia"),
                new Alumno("Rúben", 9.0, "Matemática"),
                new Alumno("Verónica", 7.5, "Historia"),
                new Alumno("Mariana", 5.5, "Lengua"),
                new Alumno("Martín", 10.0, "Lengua"),
                new Alumno("Carina", 7.0, "Historia")
        );

        // 1. Nombres de los alumnos aprobados en mayúsculas y ordenados
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Alumnos aprobados (en mayúsculas y ordenados): " + aprobados);

        // 2. Calcular el promedio general de notas
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);

        System.out.println("Promedio general de notas: " + promedio);

        // 3. Agrupar alumnos por curso
        Map<String, List<Alumno>> porCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));

        System.out.println("Alumnos agrupados por curso:");
        porCurso.forEach((curso, lista) -> {
            System.out.println(curso + ": " + lista);
        });

        // 4. Obtener los 3 mejores promedios (alumnos con mayor nota)
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Top 3 mejores notas: " + top3);
    }
}