package epn.edu.ec.punto_luz;

import java.util.Locale;

public class Lugar {
    private final int id;
    private final String nombre;
    private final String tipo; // "CAFETERIA", "BIBLIOTECA", "CENTRO_COMERCIAL", "OTRO"
    private final double latitud;
    private final double longitud;
    private boolean tieneEnchufes;
    private boolean tieneWifi;

    public Lugar(int id, String nombre, String tipo, double latitud, double longitud, boolean tieneEnchufes, boolean tieneWifi) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID del lugar debe ser positivo: " + id);
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del lugar no puede estar vacio");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de lugar no puede estar vacio");
        }

        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.latitud = latitud;
        this.longitud = longitud;
        this.tieneEnchufes = tieneEnchufes;
        this.tieneWifi = tieneWifi;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }
    public boolean isTieneEnchufes() { return tieneEnchufes; }
    public boolean isTieneWifi() { return tieneWifi; }

    public double distancia(double latOrigen, double lonOrigen) {
        double dLat = this.latitud - latOrigen;
        double dLon = this.longitud - lonOrigen;
        return Math.sqrt(dLat * dLat + dLon * dLon);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%d] %-20s (%-16s) | Enchufes: %-3s | WiFi: %-3s",
                id, nombre, tipo, tieneEnchufes ? "Si" : "No", tieneWifi ? "Si" : "No");
    }
}