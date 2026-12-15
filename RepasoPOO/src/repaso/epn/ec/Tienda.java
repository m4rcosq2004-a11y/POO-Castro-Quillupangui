package repaso.epn.ec;

public class Tienda {
    public static void main(String[] args) {
        // Objeto de la clase Padre
        Producto cuaderno = new Producto("Cuaderno Universitario", 2.50);
        cuaderno.mostrarInfo();

        // Objeto de la clase Hija
        ProductoPerecible leche = new ProductoPerecible("Leche Entera", 1.10, 7);

        // ¡Mira esto! 'leche' puede usar mostrarInfo() y getNombre() aunque NO estén escritos en ProductoPerecible.java
        leche.mostrarInfo();
        System.out.println("La " + leche.getNombre() + " vence en " + leche.getDiasParaVencer() + " días.");
    }
}