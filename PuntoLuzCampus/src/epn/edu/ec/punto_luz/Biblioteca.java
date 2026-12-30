package epn.edu.ec.punto_luz;

import java.util.Locale;

// Subclase concreta: hereda de Lugar y agrega atributos propios de una biblioteca
public class Biblioteca extends Lugar {
    public static final String TIPO = "BIBLIOTECA";

    private int capacidadPuestos;
    private boolean requiereCarnet;

    public Biblioteca(int id, String nombre, double latitud, double longitud,
                      boolean tieneEnchufes, boolean tieneWifi,
                      int capacidadPuestos, boolean requiereCarnet) {
        super(id, nombre, latitud, longitud, tieneEnchufes, tieneWifi);
        if (capacidadPuestos <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0: " + capacidadPuestos);
        }
        this.capacidadPuestos = capacidadPuestos;
        this.requiereCarnet = requiereCarnet;
    }

    public int getCapacidadPuestos() {
        return capacidadPuestos;
    }

    public boolean isRequiereCarnet() {
        return requiereCarnet;
    }

    public boolean setCapacidadPuestos(int capacidadPuestos) {
        if (capacidadPuestos <= 0) {
            return false;
        }
        this.capacidadPuestos = capacidadPuestos;
        return true;
    }

    public void setRequiereCarnet(boolean requiereCarnet) {
        this.requiereCarnet = requiereCarnet;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String getInfoExtra() {
        return "Puestos: " + capacidadPuestos + " | Carnet: " + (requiereCarnet ? "Si" : "No");
    }

    @Override
    public String formatoArchivo() {
        return String.format(Locale.US, "%s;%d;%s;%.4f;%.4f;%b;%b;%d;%b",
                TIPO, getId(), getNombre(), getLatitud(), getLongitud(),
                isTieneEnchufes(), isTieneWifi(), capacidadPuestos, requiereCarnet);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + getInfoExtra();
    }
}
