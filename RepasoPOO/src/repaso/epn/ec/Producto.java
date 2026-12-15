package repaso.epn.ec;

public class Producto {
    private String nombre;
    private double precio;

    // Constructor del Padre
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void mostrarInfo() {
        System.out.println("Producto: " + this.nombre + " | Precio: $" + this.precio);
    }
}