package epn.edu.ec.punto_luz;

import java.util.Locale;

public class Reporte {
    private final int idReporte;
    private final int idLugar;
    private final String estadoLuz; // "CON_LUZ", "SIN_LUZ", "DESCONOCIDO"

    public Reporte(int idReporte, int idLugar, String estadoLuz) {
        if (idReporte <= 0 || idLugar <= 0) {
            throw new IllegalArgumentException("Los IDs de reporte y lugar deben ser positivos");
        }
        if (estadoLuz == null || (!estadoLuz.equals("CON_LUZ") && 
                                  !estadoLuz.equals("SIN_LUZ") && 
                                  !estadoLuz.equals("DESCONOCIDO"))) {
            throw new IllegalArgumentException("Estado de luz no valido: " + estadoLuz);
        }

        this.idReporte = idReporte;
        this.idLugar = idLugar;
        this.estadoLuz = estadoLuz;
    }

    public int getIdReporte() { return idReporte; }
    public int getIdLugar() { return idLugar; }
    public String getEstadoLuz() { return estadoLuz; }

    @Override
    public String toString() {
        return String.format(Locale.US, "Reporte #%d [Lugar ID: %d] -> Estado: %s",
                idReporte, idLugar, estadoLuz);
    }
}