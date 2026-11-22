package ec.edu.epn.poo.lab6;

public class PruebaDigital {
    public static void main(String[] args) {
        ProductoDigital tarjeta = new ProductoDigital("Tarjeta Regalo", 10.00, "GIFT-2026");

        System.out.println(tarjeta);                  // Tarjeta Regalo ($10.00, stock 0)
        System.out.println(tarjeta.isAgotado());      // true
        System.out.println(tarjeta.vender(1));        // false
        tarjeta.reponer(1000);
        System.out.println(tarjeta.vender(1));        // true
        System.out.println(tarjeta);                  // Tarjeta Regalo ($10.00, stock 999)
    }
}