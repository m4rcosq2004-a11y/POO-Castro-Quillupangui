package epn.edu.ec.punto_luz;

import java.util.ArrayList;

// Clase de pruebas para validar encapsulamiento, herencia, polimorfismo y requerimientos
public class PruebaPuntoLuz {
    static int ok = 0;
    static int fallas = 0;

    static void verificar(String caso, boolean condicion) {
        if (condicion) {
            ok++;
            System.out.println("OK    " + caso);
        } else {
            fallas++;
            System.out.println("FALLA " + caso);
        }
    }

    public static void main(String[] args) {
        // --- 1. Pruebas de Encapsulamiento (setters booleanos y constructores) ---
        Biblioteca bib = new Biblioteca(1, "Biblioteca EPN", -0.2100, -78.4890, true, true, 180, true);
        boolean okValido = bib.setNombre("Biblioteca Central EPN") && bib.setCapacidadPuestos(200);
        verificar("1. Setters validos en Biblioteca devuelven true y actualizan",
                okValido && bib.getNombre().equals("Biblioteca Central EPN") && bib.getCapacidadPuestos() == 200);

        boolean rechazoNombre = !bib.setNombre("   ") && bib.getNombre().equals("Biblioteca Central EPN");
        boolean rechazoLat = !bib.setLatitud(95.0) && bib.getLatitud() == -0.2100;
        boolean rechazoPuestos = !bib.setCapacidadPuestos(0) && bib.getCapacidadPuestos() == 200;
        verificar("2. Setters invalidos en Lugar/Biblioteca devuelven false sin cambiar estado",
                rechazoNombre && rechazoLat && rechazoPuestos);

        Cafeteria cafe = new Cafeteria(2, "Cafeteria El Giron", -0.2115, -78.4875, true, true, 2.50, true);
        boolean rechazoConsumo = !cafe.setConsumoMinimo(-1.0) && cafe.getConsumoMinimo() == 2.50;
        verificar("3. setConsumoMinimo(-1.0) en Cafeteria devuelve false y conserva 2.50", rechazoConsumo);

        Reporte rep = new Reporte(1, 1, Reporte.ESTADO_CON_LUZ, 15);
        boolean rechazoRep = !rep.setEstadoLuz("INTERMITENTE") && rep.getEstadoLuz().equals("CON_LUZ")
                && !rep.setMinutosTranscurridos(-5) && rep.getMinutosTranscurridos() == 15;
        verificar("4. Reporte rechaza estado invalido y minutos negativos devolviendo false", rechazoRep);

        // --- 2. Pruebas de Abstraccion, Herencia y Polimorfismo ---
        CentroComercial mall = new CentroComercial(3, "Mall El Jardin", -0.1869, -78.4860, true, true, 160, true);
        Lugar[] lugares = { bib, cafe, mall };
        verificar("5. Un arreglo Lugar[] almacena Biblioteca, Cafeteria y CentroComercial",
                lugares[0].getTipo().equals("BIBLIOTECA")
                && lugares[1].getTipo().equals("CAFETERIA")
                && lugares[2].getTipo().equals("CENTRO_COMERCIAL"));

        verificar("6. Polimorfismo en tienePlantaElectrica(): Biblioteca=false, Cafeteria=true, Mall=true",
                !lugares[0].tienePlantaElectrica()
                && lugares[1].tienePlantaElectrica()
                && lugares[2].tienePlantaElectrica());

        verificar("7. Sobrecarga distancia() a EPN y toString() sobrescrito con super",
                bib.distancia() < 0.1 && bib.distancia(-0.2100, -78.4890) == 0.0
                && cafe.toString().contains("Consumo min: $2.50")
                && mall.toString().contains("Locales: 160"));

        // --- 3. Pruebas de GestorLugares y Requerimientos (RF-01 a RF-07) ---
        GestorLugares gestor = new GestorLugares();
        gestor.cargarArchivos();
        ArrayList<Lugar> todos = gestor.getListaLugares();
        gestor.ordenarPorDistancia(todos);
        verificar("8. Carga inicial de 7 lugares y ordenamiento por cercania a la EPN",
                todos.size() >= 7 && todos.get(0).distancia() <= todos.get(todos.size() - 1).distancia());

        ArrayList<Lugar> conPlanta = gestor.filtrarConPlanta();
        verificar("9. filtrarConPlanta() (sin instanceof) devuelve solo lugares con planta",
                conPlanta.size() == 3);

        boolean rechazoIdInexistente = !gestor.registrarReporte(999, Reporte.ESTADO_CON_LUZ, 5);
        verificar("10. estadoActual/antiguedadReporte funcionan y se rechaza ID inexistente",
                gestor.estadoActual(1).equals("CON_LUZ")
                && gestor.antiguedadReporte(1) >= 0
                && rechazoIdInexistente);

        System.out.println("\n" + ok + " OK | " + fallas + " FALLA");
    }
}
