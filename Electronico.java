public class Electronico extends Producto {
    private int mesesGarantia;

    public Electronico(String id, String nombre, double precioBase, int mesesGarantia) {
        super(id, nombre, precioBase);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        return this.precioBase * 1.16; // Suma 16% de IVA
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Electrónico] ID: " + id + " | " + nombre + " | Garantía: " + mesesGarantia + " meses | Total: $" + calcularPrecioFinal());
    }
}
