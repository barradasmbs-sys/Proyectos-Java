public class Alimento extends Producto {
    private double descuento;

    public Alimento(String id, String nombre, double precioBase, double descuento) {
        super(id, nombre, precioBase);
        this.descuento = descuento;
    }

    @Override
    public double calcularPrecioFinal() {
        return this.precioBase * (1 - descuento); // Aplica descuento
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Alimento] ID: " + id + " | " + nombre + " | Descuento: " + (descuento * 100) + "% | Total: $" + calcularPrecioFinal());
    }
}
