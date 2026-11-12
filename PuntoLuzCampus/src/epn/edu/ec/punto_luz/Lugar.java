package epn.edu.ec.punto_luz;

import java.util.Locale;

public class Lugar {
    private int id;
    private String nombre;
    private String tipo; // "CAFETERIA", "BIBLIOTECA", "CENTRO_COMERCIAL", "OTRO"
    private double latitud;
    private double longitud;
    private boolean tieneEnchufes;
    private boolean tieneWifi;

    public Lugar(int id, String nombre, String tipo, double latitud, double longitud, boolean tieneEnchufes, boolean tieneWifi) {
        setId(id);
        setNombre(nombre);
        setTipo(tipo);
        setLatitud(latitud);
        setLongitud(longitud);
        setTieneEnchufes(tieneEnchufes);
        setTieneWifi(tieneWifi);
    }

    // --- GETTERS ---
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }
    public boolean isTieneEnchufes() { return tieneEnchufes; }
    public boolean isTieneWifi() { return tieneWifi; }

    // --- SETTERS CON VALIDACIÓN (RF-07) ---
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID del lugar debe ser positivo: " + id);
        }
        this.id = id;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del lugar no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de lugar no puede estar vacio");
        }
        this.tipo = tipo;
    }

    public void setLatitud(double latitud) {
        if (latitud < -90 || latitud > 90) {
            throw new IllegalArgumentException("Latitud fuera de rango (-90 a 90): " + latitud);
        }
        this.latitud = latitud;
    }

    public void setLongitud(double longitud) {
        if (longitud < -180 || longitud > 180) {
            throw new IllegalArgumentException("Longitud fuera de rango (-180 a 180): " + longitud);
        }
        this.longitud = longitud;
    }

    public void setTieneEnchufes(boolean tieneEnchufes) {
        this.tieneEnchufes = tieneEnchufes;
    }

    public void setTieneWifi(boolean tieneWifi) {
        this.tieneWifi = tieneWifi;
    }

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
