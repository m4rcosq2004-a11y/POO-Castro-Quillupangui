package ec.edu.epn.poo.lab7;

public class ProductoMayoreo extends ProductoFisico {
    private final int unidadesMayoreo;
    private final double descuentoMayoreo;

    public ProductoMayoreo(String nombre, double precio, int stock, int unidadesMayoreo, double descuentoMayoreo) {
        super(nombre, precio, stock);
        if (unidadesMayoreo < 2 || descuentoMayoreo <= 0 || descuentoMayoreo >= 1) {
            throw new IllegalArgumentException(
                    "Parámetros de mayoreo inválidos: " + unidadesMayoreo + ", " + descuentoMayoreo);
        }
        this.unidadesMayoreo = unidadesMayoreo;
        this.descuentoMayoreo = descuentoMayoreo;
    }

    public int getUnidadesMayoreo() {
        return unidadesMayoreo;
    }

    public double getDescuentoMayoreo() {
        return descuentoMayoreo;
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        double subtotal = super.calcularSubtotal(cantidad);
        if (cantidad >= unidadesMayoreo) {
            return subtotal * (1 - descuentoMayoreo);
        }
        return subtotal;
    }
}