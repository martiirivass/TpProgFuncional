import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Producto> productos = Arrays.asList(
                new Producto("Notebook", "Electrónica", 250.0, 5),
                new Producto("Mouse", "Electrónica", 50.0, 20),
                new Producto("Escritorio", "Muebles", 180.0, 10),
                new Producto("Silla", "Muebles", 120.0, 15),
                new Producto("Celular", "Electrónica", 400.0, 8),
                new Producto("Cafetera", "Hogar", 90.0, 12),
                new Producto("Heladera", "Hogar", 500.0, 3)
        );

        // 1. Listar productos con precio > 100, ordenados por precio descendente
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();

        System.out.println("Productos con precio > 100 (ordenados desc): " + caros);

        // 2. Agrupar productos por categoría y calcular el stock total
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));

        System.out.println("Stock total por categoría: " + stockPorCategoria);

        // 3. Generar String con nombre y precio, separados por ";"
        String reporte = productos.stream()
                .map(p -> p.getNombre() + " - $" + p.getPrecio())
                .collect(Collectors.joining("; "));

        System.out.println("Reporte productos (nombre-precio): " + reporte);

        // 4. Calcular precio promedio general
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);

        System.out.println("Promedio general de precios: " + promedioGeneral);

        // 4.b Promedio por categoría
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));

        System.out.println("Promedio de precios por categoría: " + promedioPorCategoria);
    }
}