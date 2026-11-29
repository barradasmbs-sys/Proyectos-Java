public abstract class Producto implements Vendible {
    protected String id;
    protected String nombre;
    protected double precioBase;

    public Producto(String id, String nombre, double precioBase) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public abstract void mostrarDetalles();
}

