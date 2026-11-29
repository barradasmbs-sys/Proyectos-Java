import java.util.ArrayList;
import java.util.List;

// PROGRAMA PRINCIPAL
public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        // Aplicando Polimorfismo al guardar distintos objetos en la misma lista
        inventario.add(new Electronico("E01", "Laptop", 1200.0, 12));
        inventario.add(new Alimento("A01", "Leche", 2.50, 0.10));
        inventario.add(new Electronico("E02", "Celular", 500.0, 6));

        System.out.println("=== MI INVENTARIO POLIMÓRFICO ===");
        for (Producto prod : inventario) {
            prod.mostrarDetalles(); // Llama al método según el tipo de objeto real
        }
    }
}
