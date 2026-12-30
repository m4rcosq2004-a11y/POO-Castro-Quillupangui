package epn.edu.ec.punto_luz;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

// Clase principal con menu interactivo por consola
public class Main {

    static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: ingrese un numero entero.");
                sc.next();
            }
        }
    }

    static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Error: ingrese un numero decimal (use punto).");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {
        GestorLugares gestor = new GestorLugares();
        gestor.cargarArchivos();

        try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.US);
            int opcion;
            do {
                System.out.println("\n=========== PUNTO LUZ CAMPUS ===========");
                System.out.println("1. Listar todos los lugares (por cercania)");
                System.out.println("2. Filtrar lugares (enchufes, WiFi, tipo)");
                System.out.println("3. Listar lugares con planta electrica");
                System.out.println("4. Registrar reporte de luz");
                System.out.println("5. Registrar nuevo lugar");
                System.out.println("0. Salir");
                opcion = leerEntero(sc, "Opcion: ");

                switch (opcion) {
                    case 1 -> mostrarLista(gestor, gestor.getListaLugares());
                    case 2 -> menuFiltrar(gestor, sc);
                    case 3 -> mostrarLista(gestor, gestor.filtrarConPlanta());
                    case 4 -> menuRegistrarReporte(gestor, sc);
                    case 5 -> menuAgregarLugar(gestor, sc);
                    case 0 -> System.out.println("Gracias por usar PuntoLuz Campus.");
                    default -> System.out.println("Opcion invalida.");
                }
            } while (opcion != 0);
        }
    }

    private static void mostrarLista(GestorLugares gestor, ArrayList<Lugar> lista) {
        if (lista.isEmpty()) {
            System.out.println("No se encontraron lugares.");
            return;
        }
        gestor.ordenarPorDistancia(lista);
        System.out.println("\n--- RESULTADOS ---");
        for (Lugar l : lista) {
            String estado = gestor.estadoActual(l.getId());
            long min = gestor.antiguedadReporte(l.getId());
            String infoTiempo = (min < 0) ? "Sin reportes" : ("hace " + min + " min");
            System.out.printf(Locale.US, "%s | Dist: %.2f km | Estado: %s (%s)%n",
                    l.toString(), l.distancia(), estado, infoTiempo);
        }
    }

    private static void menuFiltrar(GestorLugares gestor, Scanner sc) {
        boolean enchufes = leerEntero(sc, "Requiere enchufes? (1: Si, 2: No): ") == 1;
        boolean wifi = leerEntero(sc, "Requiere WiFi? (1: Si, 2: No): ") == 1;
        int opTipo = leerEntero(sc, "Tipo (1: BIBLIOTECA, 2: CAFETERIA, 3: CENTRO_COMERCIAL, 4: TODOS): ");
        String tipo = "";
        if (opTipo == 1) {
            tipo = Biblioteca.TIPO;
        } else if (opTipo == 2) {
            tipo = Cafeteria.TIPO;
        } else if (opTipo == 3) {
            tipo = CentroComercial.TIPO;
        }
        mostrarLista(gestor, gestor.filtrar(enchufes, wifi, tipo));
    }

    private static void menuRegistrarReporte(GestorLugares gestor, Scanner sc) {
        int id = leerEntero(sc, "ID del lugar a reportar: ");
        int opEst = leerEntero(sc, "Estado (1: CON_LUZ, 2: SIN_LUZ, 3: DESCONOCIDO): ");
        String estado = Reporte.ESTADO_DESCONOCIDO;
        if (opEst == 1) {
            estado = Reporte.ESTADO_CON_LUZ;
        } else if (opEst == 2) {
            estado = Reporte.ESTADO_SIN_LUZ;
        }
        int min = leerEntero(sc, "Hace cuantos minutos lo verifico?: ");

        if (gestor.registrarReporte(id, estado, min)) {
            System.out.println("Reporte registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar (verifique ID y minutos >= 0).");
        }
    }

    private static void menuAgregarLugar(GestorLugares gestor, Scanner sc) {
        int opTipo = leerEntero(sc, "Tipo (1: Biblioteca, 2: Cafeteria, 3: Centro Comercial): ");
        int id = leerEntero(sc, "ID del nuevo lugar: ");
        sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        double lat = leerDouble(sc, "Latitud (ej. -0.2105): ");
        double lon = leerDouble(sc, "Longitud (ej. -78.4880): ");
        boolean ench = leerEntero(sc, "Tiene enchufes? (1: Si, 2: No): ") == 1;
        boolean wifi = leerEntero(sc, "Tiene WiFi? (1: Si, 2: No): ") == 1;

        try {
            Lugar nuevo;
            if (opTipo == 1) {
                int puestos = leerEntero(sc, "Capacidad de puestos: ");
                boolean carnet = leerEntero(sc, "Requiere carnet? (1: Si, 2: No): ") == 1;
                nuevo = new Biblioteca(id, nombre, lat, lon, ench, wifi, puestos, carnet);
            } else if (opTipo == 2) {
                double consumo = leerDouble(sc, "Consumo minimo ($): ");
                boolean planta = leerEntero(sc, "Tiene planta electrica? (1: Si, 2: No): ") == 1;
                nuevo = new Cafeteria(id, nombre, lat, lon, ench, wifi, consumo, planta);
            } else {
                int locales = leerEntero(sc, "Numero de locales: ");
                boolean planta = leerEntero(sc, "Tiene planta electrica? (1: Si, 2: No): ") == 1;
                nuevo = new CentroComercial(id, nombre, lat, lon, ench, wifi, locales, planta);
            }

            if (gestor.agregarLugar(nuevo)) {
                System.out.println("Lugar registrado: " + nuevo);
            } else {
                System.out.println("Error: ya existe un lugar con ese ID.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Datos invalidos: " + e.getMessage());
        }
    }
}
