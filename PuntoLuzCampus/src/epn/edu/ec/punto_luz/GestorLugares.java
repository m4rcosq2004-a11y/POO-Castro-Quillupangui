package epn.edu.ec.punto_luz;

import java.io.*;
import java.util.ArrayList;

public class GestorLugares {
    private ArrayList<Lugar> listaLugares;
    private ArrayList<Reporte> listaReportes;
    private int contadorReportes;

    public static final double EPN_LAT = -0.2104;
    public static final double EPN_LON = -78.4889;

    private static final String ARCHIVO_LUGARES = "lugares.txt";
    private static final String ARCHIVO_REPORTES = "reportes.txt";

    public GestorLugares() {
        this.listaLugares = new ArrayList<>();
        this.listaReportes = new ArrayList<>();
        this.contadorReportes = 1;
    }

    public ArrayList<Lugar> getListaLugares() {
        return listaLugares;
    }

    public void cargarArchivos() {
        cargarLugares();
        cargarReportes();
    }

    private void cargarLugares() {
        File f = new File(ARCHIVO_LUGARES);
        if (!f.exists()) {
            crearDatosInicialesLugares();
        }
        listaLugares.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_LUGARES))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 7) {
                    int id = Integer.parseInt(partes[0].trim());
                    String nombre = partes[1].trim();
                    String tipo = partes[2].trim();
                    double lat = Double.parseDouble(partes[3].trim());
                    double lon = Double.parseDouble(partes[4].trim());
                    boolean enchufes = Boolean.parseBoolean(partes[5].trim());
                    boolean wifi = Boolean.parseBoolean(partes[6].trim());
                    listaLugares.add(new Lugar(id, nombre, tipo, lat, lon, enchufes, wifi));
                }
            }
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo de lugares: " + e.getMessage());
        }
    }

    private void cargarReportes() {
        File f = new File(ARCHIVO_REPORTES);
        if (!f.exists()) return;
        listaReportes.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_REPORTES))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    int idRep = Integer.parseInt(partes[0].trim());
                    int idLug = Integer.parseInt(partes[1].trim());
                    String est = partes[2].trim();
                    listaReportes.add(new Reporte(idRep, idLug, est));
                    if (idRep >= contadorReportes) {
                        contadorReportes = idRep + 1;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo de reportes: " + e.getMessage());
        }
    }

    public void guardarLugaresEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_LUGARES))) {
            for (int i = 0; i < listaLugares.size(); i++) {
                Lugar l = listaLugares.get(i);
                pw.println(l.getId() + ";" + l.getNombre() + ";" + l.getTipo() + ";" +
                           l.getLatitud() + ";" + l.getLongitud() + ";" +
                           l.isTieneEnchufes() + ";" + l.isTieneWifi());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar lugares: " + e.getMessage());
        }
    }

    public void guardarReportesEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_REPORTES))) {
            for (int i = 0; i < listaReportes.size(); i++) {
                Reporte r = listaReportes.get(i);
                pw.println(r.getIdReporte() + ";" + r.getIdLugar() + ";" + r.getEstadoLuz());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar reportes: " + e.getMessage());
        }
    }

    public boolean agregarLugar(int id, String nombre, String tipo, double latitud, double longitud, boolean tieneEnchufes, boolean tieneWifi) {
        if (buscarPorId(id) != null) {
            return false;
        }
        try {
            Lugar nuevo = new Lugar(id, nombre, tipo, latitud, longitud, tieneEnchufes, tieneWifi);
            listaLugares.add(nuevo);
            guardarLugaresEnArchivo();
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Datos de lugar invalidos: " + e.getMessage());
            return false;
        }
    }

    public boolean registrarReporte(int idLugar, String estado) {
        Lugar lug = buscarPorId(idLugar);
        if (lug == null) {
            return false;
        }
        try {
            Reporte nuevo = new Reporte(contadorReportes++, idLugar, estado);
            listaReportes.add(nuevo);
            guardarReportesEnArchivo();
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error en datos del reporte: " + e.getMessage());
            return false;
        }
    }

    public String estadoActual(int idLugar) {
        Reporte ultimo = obtenerUltimoReporte(idLugar);
        if (ultimo == null) {
            return "DESCONOCIDO";
        }
        return ultimo.getEstadoLuz();
    }

    private Reporte obtenerUltimoReporte(int idLugar) {
        Reporte ultimo = null;
        for (int i = 0; i < listaReportes.size(); i++) {
            Reporte r = listaReportes.get(i);
            if (r.getIdLugar() == idLugar) {
                ultimo = r;
            }
        }
        return ultimo;
    }

    public ArrayList<Lugar> filtrar(boolean soloEnchufes, boolean soloWifi, String tipoFiltro) {
        ArrayList<Lugar> resultado = new ArrayList<>();
        for (int i = 0; i < listaLugares.size(); i++) {
            Lugar l = listaLugares.get(i);
            if (soloEnchufes && !l.isTieneEnchufes()) continue;
            if (soloWifi && !l.isTieneWifi()) continue;
            if (tipoFiltro != null && !tipoFiltro.isEmpty() && !l.getTipo().equalsIgnoreCase(tipoFiltro)) continue;
            resultado.add(l);
        }
        return resultado;
    }

    public void ordenarPorDistancia(ArrayList<Lugar> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                double d1 = lista.get(j).distancia(EPN_LAT, EPN_LON);
                double d2 = lista.get(j + 1).distancia(EPN_LAT, EPN_LON);
                if (d1 > d2) {
                    Lugar temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }

    public Lugar buscarPorId(int id) {
        for (int i = 0; i < listaLugares.size(); i++) {
            Lugar l = listaLugares.get(i);
            if (l.getId() == id) return l;
        }
        return null;
    }

    private void crearDatosInicialesLugares() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_LUGARES))) {
            pw.println("1;Biblioteca EPN;BIBLIOTECA;-0.2100;-78.4890;true;true");
            pw.println("2;Cafeteria El Giron;CAFETERIA;-0.2115;-78.4875;true;true");
            pw.println("3;Mall El Jardin;CENTRO_COMERCIAL;-0.1870;-78.4850;true;true");
            pw.println("4;Cafe Libro;CAFETERIA;-0.2090;-78.4900;false;true");
            pw.println("5;Centro Cultural EPN;BIBLIOTECA;-0.2108;-78.4880;true;false");
        } catch (IOException e) {
            System.out.println("Error al crear datos iniciales: " + e.getMessage());
        }
    }
}
