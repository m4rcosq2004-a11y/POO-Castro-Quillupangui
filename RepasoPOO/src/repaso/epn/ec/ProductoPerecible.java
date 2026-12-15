package repaso.epn.ec;

// 'extends Producto' significa: ProductoPerecible ES UN Producto
public class ProductoPerecible extends Producto {
    // Solo agregamos el atributo propio de este hijo
    private int diasParaVencer;

    // Constructor del Hijo: recibe los datos del Padre + su dato propio
    public ProductoPerecible(String nombre, double precio, int diasParaVencer) {
        super(nombre, precio);// 1ra línea obligatoria: le pasa 'nombre' y 'precio' al Padre
        this.diasParaVencer = diasParaVencer; // Guarda lo suyo

    }

    public int getDiasParaVencer() {
        return this.diasParaVencer;
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("   -> Vence en: " + this.diasParaVencer + " días.");
    }
}