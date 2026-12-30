package epn.edu.ec.punto_luz;

// Clase encapsulada para los reportes colaborativos del estado de luz
public class Reporte {
    public static final String ESTADO_CON_LUZ = "CON_LUZ";
    public static final String ESTADO_SIN_LUZ = "SIN_LUZ";
    public static final String ESTADO_DESCONOCIDO = "DESCONOCIDO";

    private final int idReporte;
    private final int idLugar;
    private String estadoLuz;
    private long minutosTranscurridos;

    public Reporte(int idReporte, int idLugar, String estadoLuz, long minutosTranscurridos) {
        if (idReporte <= 0 || idLugar <= 0) {
            throw new IllegalArgumentException("Los IDs del reporte deben ser positivos.");
        }
        if (!esEstadoValido(estadoLuz)) {
            throw new IllegalArgumentException("Estado de luz invalido: " + estadoLuz);
        }
        if (minutosTranscurridos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos: " + minutosTranscurridos);
        }
        this.idReporte = idReporte;
        this.idLugar = idLugar;
        this.estadoLuz = estadoLuz.trim().toUpperCase();
        this.minutosTranscurridos = minutosTranscurridos;
    }

    // Sobrecarga de constructor: reporte recien creado (0 minutos)
    public Reporte(int idReporte, int idLugar, String estadoLuz) {
        this(idReporte, idLugar, estadoLuz, 0);
    }

    private boolean esEstadoValido(String estado) {
        if (estado == null) {
            return false;
        }
        String e = estado.trim().toUpperCase();
        return e.equals(ESTADO_CON_LUZ) || e.equals(ESTADO_SIN_LUZ) || e.equals(ESTADO_DESCONOCIDO);
    }

    public int getIdReporte() {
        return idReporte;
    }

    public int getIdLugar() {
        return idLugar;
    }

    public String getEstadoLuz() {
        return estadoLuz;
    }

    public long getMinutosTranscurridos() {
        return minutosTranscurridos;
    }

    // Setters con validacion booleana
    public boolean setEstadoLuz(String estadoLuz) {
        if (!esEstadoValido(estadoLuz)) {
            return false;
        }
        this.estadoLuz = estadoLuz.trim().toUpperCase();
        return true;
    }

    public boolean setMinutosTranscurridos(long minutos) {
        if (minutos < 0) {
            return false;
        }
        this.minutosTranscurridos = minutos;
        return true;
    }

    public String formatoArchivo() {
        return idReporte + ";" + idLugar + ";" + estadoLuz + ";" + minutosTranscurridos;
    }

    @Override
    public String toString() {
        return "Reporte #" + idReporte + " [Lugar " + idLugar + "] -> "
                + estadoLuz + " (hace " + minutosTranscurridos + " min)";
    }
}
