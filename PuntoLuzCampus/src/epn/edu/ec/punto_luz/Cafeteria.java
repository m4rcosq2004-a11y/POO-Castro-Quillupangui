package epn.edu.ec.punto_luz;

import java.util.Locale;

// Subclase concreta: hereda de Lugar y agrega consumo minimo y planta electrica
public class Cafeteria extends Lugar {
    public static final String TIPO = "CAFETERIA";

    private double consumoMinimo;
    private boolean tienePlanta;

    public Cafeteria(int id, String nombre, double latitud, double longitud,
                     boolean tieneEnchufes, boolean tieneWifi,
                     double consumoMinimo, boolean tienePlanta) {
        super(id, nombre, latitud, longitud, tieneEnchufes, tieneWifi);
        if (consumoMinimo < 0) {
            throw new IllegalArgumentException("El consumo minimo no puede ser negativo: " + consumoMinimo);
        }
        this.consumoMinimo = consumoMinimo;
        this.tienePlanta = tienePlanta;
    }

    public double getConsumoMinimo() {
        return consumoMinimo;
    }

    public boolean isTienePlanta() {
        return tienePlanta;
    }

    public boolean setConsumoMinimo(double consumoMinimo) {
        if (consumoMinimo < 0) {
            return false;
        }
        this.consumoMinimo = consumoMinimo;
        return true;
    }

    public void setTienePlanta(boolean tienePlanta) {
        this.tienePlanta = tienePlanta;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public boolean tienePlantaElectrica() {
        return tienePlanta;
    }

    @Override
    public String getInfoExtra() {
        return String.format(Locale.US, "Consumo min: $%.2f | Planta: %s",
                consumoMinimo, tienePlanta ? "Si" : "No");
    }

    @Override
    public String formatoArchivo() {
        return String.format(Locale.US, "%s;%d;%s;%.4f;%.4f;%b;%b;%.2f;%b",
                TIPO, getId(), getNombre(), getLatitud(), getLongitud(),
                isTieneEnchufes(), isTieneWifi(), consumoMinimo, tienePlanta);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + getInfoExtra();
    }
}
