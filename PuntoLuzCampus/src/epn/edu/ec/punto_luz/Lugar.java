package epn.edu.ec.punto_luz;

// Superclase abstracta: reune los datos y metodos comunes a todo lugar cercano a la EPN
public abstract class Lugar {
    public static final double EPN_LAT = -0.2104;
    public static final double EPN_LON = -78.4889;
    public static final double KM_POR_GRADO = 111.0;

    private final int id;
    private String nombre;
    private double latitud;
    private double longitud;
    private boolean tieneEnchufes;
    private boolean tieneWifi;

    // Constructor protected: solo las subclases pueden llamarlo con super(...)
    protected Lugar(int id, String nombre, double latitud, double longitud,
                    boolean tieneEnchufes, boolean tieneWifi) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo: " + id);
        }
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(";")) {
            throw new IllegalArgumentException("Nombre invalido: " + nombre);
        }
        if (latitud < -90 || latitud > 90) {
            throw new IllegalArgumentException("Latitud fuera de rango (-90 a 90): " + latitud);
        }
        if (longitud < -180 || longitud > 180) {
            throw new IllegalArgumentException("Longitud fuera de rango (-180 a 180): " + longitud);
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.latitud = latitud;
        this.longitud = longitud;
        this.tieneEnchufes = tieneEnchufes;
        this.tieneWifi = tieneWifi;
    }

    public final int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public boolean isTieneEnchufes() {
        return tieneEnchufes;
    }

    public boolean isTieneWifi() {
        return tieneWifi;
    }

    // Setters con validacion booleana: si el dato no cumple, devuelve false y no cambia nada
    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(";")) {
            return false;
        }
        this.nombre = nombre.trim();
        return true;
    }

    public boolean setLatitud(double latitud) {
        if (latitud < -90 || latitud > 90) {
            return false;
        }
        this.latitud = latitud;
        return true;
    }

    public boolean setLongitud(double longitud) {
        if (longitud < -180 || longitud > 180) {
            return false;
        }
        this.longitud = longitud;
        return true;
    }

    public void setTieneEnchufes(boolean tieneEnchufes) {
        this.tieneEnchufes = tieneEnchufes;
    }

    public void setTieneWifi(boolean tieneWifi) {
        this.tieneWifi = tieneWifi;
    }

    // Polimorfismo por sobrecarga: distancia a una coordenada o directo a la EPN
    public double distancia(double latOrigen, double lonOrigen) {
        double dx = this.latitud - latOrigen;
        double dy = this.longitud - lonOrigen;
        return Math.sqrt(dx * dx + dy * dy) * KM_POR_GRADO;
    }

    public double distancia() {
        return distancia(EPN_LAT, EPN_LON);
    }

    // Polimorfismo por sobrescritura: por defecto no tiene planta; las subclases comerciales lo redefinen
    public boolean tienePlantaElectrica() {
        return false;
    }

    // Metodos abstractos que cada subclase implementa a su manera
    public abstract String getTipo();

    public abstract String getInfoExtra();

    public abstract String formatoArchivo();

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " (" + getTipo() + ") | Enchufes: "
                + (tieneEnchufes ? "Si" : "No") + " | WiFi: " + (tieneWifi ? "Si" : "No");
    }
}
