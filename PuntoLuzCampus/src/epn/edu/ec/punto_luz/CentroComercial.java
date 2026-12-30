package epn.edu.ec.punto_luz;

import java.util.Locale;

// Subclase concreta: hereda de Lugar y agrega numero de locales y planta electrica
public class CentroComercial extends Lugar {
    public static final String TIPO = "CENTRO_COMERCIAL";

    private int numeroLocales;
    private boolean tienePlanta;

    public CentroComercial(int id, String nombre, double latitud, double longitud,
                           boolean tieneEnchufes, boolean tieneWifi,
                           int numeroLocales, boolean tienePlanta) {
        super(id, nombre, latitud, longitud, tieneEnchufes, tieneWifi);
        if (numeroLocales <= 0) {
            throw new IllegalArgumentException("El numero de locales debe ser mayor a 0: " + numeroLocales);
        }
        this.numeroLocales = numeroLocales;
        this.tienePlanta = tienePlanta;
    }

    public int getNumeroLocales() {
        return numeroLocales;
    }

    public boolean isTienePlanta() {
        return tienePlanta;
    }

    public boolean setNumeroLocales(int numeroLocales) {
        if (numeroLocales <= 0) {
            return false;
        }
        this.numeroLocales = numeroLocales;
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
        return "Locales: " + numeroLocales + " | Planta: " + (tienePlanta ? "Si" : "No");
    }

    @Override
    public String formatoArchivo() {
        return String.format(Locale.US, "%s;%d;%s;%.4f;%.4f;%b;%b;%d;%b",
                TIPO, getId(), getNombre(), getLatitud(), getLongitud(),
                isTieneEnchufes(), isTieneWifi(), numeroLocales, tienePlanta);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + getInfoExtra();
    }
}
