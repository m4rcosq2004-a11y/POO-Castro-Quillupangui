package epn.edu.ec.punto_luz;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

// Clase gestora: administra lugares (polimorficamente) y reportes en memoria y archivos
public class GestorLugares {
    private static final String ARCHIVO_LUGARES = "lugares.txt";
    private static final String ARCHIVO_REPORTES = "reportes.txt";

    private ArrayList<Lugar> listaLugares;
    private ArrayList<Reporte> listaReportes;
    private int contadorReportes;

    public GestorLugares() {
        this.listaLugares = new ArrayList<>();
        this.listaReportes = new ArrayList<>();
        this.contadorReportes = 1;
    }

    public ArrayList<Lugar> getListaLugares() {
        return listaLugares;
    }

    public ArrayList<Reporte> getListaReportes() {
        return listaReportes;
    }

    public void cargarArchivos() {
        listaLugares.clear();
        listaReportes.clear();
        contadorReportes = 1;

        File fLugares = new File(ARCHIVO_LUGARES);
        if (!fLugares.exists()) {
            cargarDatosIniciales();
            guardarLugaresEnArchivo();
            guardarReportesEnArchivo();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fLugares))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                Lugar lugar = reconstruirLugar(linea);
                if (lugar != null) {
                    listaLugares.add(lugar);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ARCHIVO_LUGARES + ": " + e.getMessage());
        }

        File fReportes = new File(ARCHIVO_REPORTES);
        if (fReportes.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fReportes))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] p = linea.split(";");
                    if (p.length == 4) {
                        int idR = Integer.parseInt(p[0].trim());
                        int idL = Integer.parseInt(p[1].trim());
                        String est = p[2].trim();
                        long min = Long.parseLong(p[3].trim());
                        listaReportes.add(new Reporte(idR, idL, est, min));
                        if (idR >= contadorReportes) {
                            contadorReportes = idR + 1;
                        }
                    }
                }
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Error al leer " + ARCHIVO_REPORTES + ": " + e.getMessage());
            }
        }
    }

    private Lugar reconstruirLugar(String linea) {
        if (linea == null || linea.trim().isEmpty()) {
            return null;
        }
        String[] p = linea.split(";");
        if (p.length != 9) {
            return null;
        }
        try {
            String tipo = p[0].trim().toUpperCase();
            int id = Integer.parseInt(p[1].trim());
            String nombre = p[2].trim();
            double lat = Double.parseDouble(p[3].trim());
            double lon = Double.parseDouble(p[4].trim());
            boolean ench = Boolean.parseBoolean(p[5].trim());
            boolean wifi = Boolean.parseBoolean(p[6].trim());

            if (tipo.equals(Biblioteca.TIPO)) {
                int puestos = Integer.parseInt(p[7].trim());
                boolean carnet = Boolean.parseBoolean(p[8].trim());
                return new Biblioteca(id, nombre, lat, lon, ench, wifi, puestos, carnet);
            } else if (tipo.equals(Cafeteria.TIPO)) {
                double consumo = Double.parseDouble(p[7].trim());
                boolean planta = Boolean.parseBoolean(p[8].trim());
                return new Cafeteria(id, nombre, lat, lon, ench, wifi, consumo, planta);
            } else if (tipo.equals(CentroComercial.TIPO)) {
                int locales = Integer.parseInt(p[7].trim());
                boolean planta = Boolean.parseBoolean(p[8].trim());
                return new CentroComercial(id, nombre, lat, lon, ench, wifi, locales, planta);
            }
        } catch (IllegalArgumentException e) {
            return null;
        }
        return null;
    }

    // 7 lugares reales cercanos al campus EPN (evolucion del Avance 1)
    private void cargarDatosIniciales() {
        listaLugares.add(new Biblioteca(1, "Biblioteca EPN", -0.2100, -78.4890, true, true, 180, true));
        listaLugares.add(new Cafeteria(2, "Cafeteria El Giron", -0.2115, -78.4875, true, true, 2.50, true));
        listaLugares.add(new CentroComercial(3, "Mall El Jardin", -0.1869, -78.4860, true, true, 160, true));
        listaLugares.add(new Cafeteria(4, "Cafe Libro", -0.2072, -78.4835, false, true, 3.00, false));
        listaLugares.add(new Biblioteca(5, "Centro Cultural EPN", -0.2098, -78.4895, true, false, 90, false));
        listaLugares.add(new Biblioteca(6, "Biblioteca PUCE", -0.2092, -78.4918, true, true, 150, true));
        listaLugares.add(new Cafeteria(7, "Cafe Vaco y Vaca", -0.2065, -78.4842, true, true, 4.50, true));

        listaReportes.add(new Reporte(contadorReportes++, 1, Reporte.ESTADO_CON_LUZ, 15));
        listaReportes.add(new Reporte(contadorReportes++, 2, Reporte.ESTADO_CON_LUZ, 30));
        listaReportes.add(new Reporte(contadorReportes++, 3, Reporte.ESTADO_CON_LUZ, 10));
        listaReportes.add(new Reporte(contadorReportes++, 7, Reporte.ESTADO_SIN_LUZ, 25));
    }

    // Polimorfismo: cada subclase sabe como escribir su linea de archivo
    public void guardarLugaresEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_LUGARES))) {
            for (Lugar l : listaLugares) {
                pw.println(l.formatoArchivo());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + ARCHIVO_LUGARES + ": " + e.getMessage());
        }
    }

    public void guardarReportesEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_REPORTES))) {
            for (Reporte r : listaReportes) {
                pw.println(r.formatoArchivo());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar " + ARCHIVO_REPORTES + ": " + e.getMessage());
        }
    }

    // Polimorfismo: acepta Biblioteca, Cafeteria o CentroComercial como Lugar
    public boolean agregarLugar(Lugar nuevoLugar) {
        if (nuevoLugar == null || buscarPorId(nuevoLugar.getId()) != null) {
            return false;
        }
        listaLugares.add(nuevoLugar);
        guardarLugaresEnArchivo();
        return true;
    }

    // Sobrecarga de registrarReporte: con minutos o asumiendo 0 minutos (ahora)
    public boolean registrarReporte(int idLugar, String estado, long minutos) {
        if (buscarPorId(idLugar) == null) {
            return false;
        }
        try {
            Reporte nuevo = new Reporte(contadorReportes++, idLugar, estado, minutos);
            listaReportes.add(nuevo);
            guardarReportesEnArchivo();
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean registrarReporte(int idLugar, String estado) {
        return registrarReporte(idLugar, estado, 0);
    }

    public String estadoActual(int idLugar) {
        for (int i = listaReportes.size() - 1; i >= 0; i--) {
            if (listaReportes.get(i).getIdLugar() == idLugar) {
                return listaReportes.get(i).getEstadoLuz();
            }
        }
        return Reporte.ESTADO_DESCONOCIDO;
    }

    public long antiguedadReporte(int idLugar) {
        for (int i = listaReportes.size() - 1; i >= 0; i--) {
            if (listaReportes.get(i).getIdLugar() == idLugar) {
                return listaReportes.get(i).getMinutosTranscurridos();
            }
        }
        return -1;
    }

    public ArrayList<Lugar> filtrar(boolean soloEnchufes, boolean soloWifi, String tipoFiltro) {
        ArrayList<Lugar> resultado = new ArrayList<>();
        for (Lugar l : listaLugares) {
            if (soloEnchufes && !l.isTieneEnchufes()) {
                continue;
            }
            if (soloWifi && !l.isTieneWifi()) {
                continue;
            }
            if (tipoFiltro != null && !tipoFiltro.isEmpty()
                    && !l.getTipo().equalsIgnoreCase(tipoFiltro)) {
                continue;
            }
            resultado.add(l);
        }
        return resultado;
    }

    // Polimorfismo puro: llama a tienePlantaElectrica() sin usar instanceof
    public ArrayList<Lugar> filtrarConPlanta() {
        ArrayList<Lugar> resultado = new ArrayList<>();
        for (Lugar l : listaLugares) {
            if (l.tienePlantaElectrica()) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // Ordenamiento por burbuja segun distancia a la EPN (misma logica del Avance 1)
    public void ordenarPorDistancia(ArrayList<Lugar> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {
                if (lista.get(j).distancia() > lista.get(j + 1).distancia()) {
                    Lugar temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }

    public Lugar buscarPorId(int id) {
        for (Lugar l : listaLugares) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }
}
