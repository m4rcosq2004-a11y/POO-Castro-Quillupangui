package epn.edu.ec.punto_luz;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        GestorLugares gestor = new GestorLugares();
        gestor.cargarArchivos();

        int opcion;
        do {
            System.out.println("\n========== PUNTO LUZ CAMPUS ==========");
            System.out.println("1. Listar todos los lugares (ordenados por cercania)");
            System.out.println("2. Filtrar lugares (enchufes, wifi, tipo)");
            System.out.println("3. Registrar reporte de luz");
            System.out.println("4. Registrar un nuevo lugar");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un numero de opcion valido: ");
                sc.next();
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarLugares(gestor, gestor.getListaLugares());
                    break;
                case 2:
                    menuFiltrar(gestor, sc);
                    break;
                case 3:
                    menuRegistrarReporte(gestor, sc);
                    break;
                case 4:
                    menuAgregarLugar(gestor, sc);
                    break;
                case 0:
                    System.out.println("¡Gracias por usar PuntoLuz Campus!");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarLugares(GestorLugares gestor, ArrayList<Lugar> lista) {
        if (lista.isEmpty()) {
            System.out.println("No se encontraron lugares.");
            return;
        }

        gestor.ordenarPorDistancia(lista);

        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < lista.size(); i++) {
            Lugar l = lista.get(i);
            String est = gestor.estadoActual(l.getId());

            String estadoFormateado = est.equals("DESCONOCIDO") ? "DESCONOCIDO (Sin reportes)" : est;

            System.out.printf(Locale.US, "[%d] %-20s (%-16s) | Enchufes: %-3s | WiFi: %-3s | Estado: %-11s%n",
                    l.getId(),
                    l.getNombre(),
                    l.getTipo(),
                    l.isTieneEnchufes() ? "Si" : "No",
                    l.isTieneWifi() ? "Si" : "No",
                    estadoFormateado);
        }
    }

    private static void menuFiltrar(GestorLugares gestor, Scanner sc) {
        int opEnchufes;
        do {
            System.out.print("¿Requiere enchufes? (1: Si, 2: No): ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese 1 o 2: ");
                sc.next();
            }
            opEnchufes = sc.nextInt();
        } while (opEnchufes != 1 && opEnchufes != 2);
        boolean enchufes = (opEnchufes == 1);

        int opWifi;
        do {
            System.out.print("¿Requiere WiFi? (1: Si, 2: No): ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese 1 o 2: ");
                sc.next();
            }
            opWifi = sc.nextInt();
        } while (opWifi != 1 && opWifi != 2);
        boolean wifi = (opWifi == 1);

        System.out.println("Filtrar por tipo (1: CAFETERIA, 2: BIBLIOTECA, 3: CENTRO_COMERCIAL, 4: TODOS): ");
        while (!sc.hasNextInt()) {
            System.out.print("Seleccione del 1 al 4: ");
            sc.next();
        }
        int opTipo = sc.nextInt();

        String tipo = "";
        if (opTipo == 1) tipo = "CAFETERIA";
        else if (opTipo == 2) tipo = "BIBLIOTECA";
        else if (opTipo == 3) tipo = "CENTRO_COMERCIAL";

        ArrayList<Lugar> filtrados = gestor.filtrar(enchufes, wifi, tipo);
        mostrarLugares(gestor, filtrados);
    }

    private static void menuRegistrarReporte(GestorLugares gestor, Scanner sc) {
        System.out.print("Ingrese el ID del lugar a reportar: ");
        while (!sc.hasNextInt()) {
            System.out.print("Debe ingresar un ID entero: ");
            sc.next();
        }
        int id = sc.nextInt();

        int opEstado;
        do {
            System.out.println("Seleccione estado (1: CON_LUZ, 2: SIN_LUZ, 3: DESCONOCIDO): ");
            while (!sc.hasNextInt()) {
                System.out.print("Seleccione 1, 2 o 3: ");
                sc.next();
            }
            opEstado = sc.nextInt();
        } while (opEstado < 1 || opEstado > 3);

        String estado = "DESCONOCIDO";
        if (opEstado == 1) estado = "CON_LUZ";
        else if (opEstado == 2) estado = "SIN_LUZ";

        boolean exito = gestor.registrarReporte(id, estado);
        if (exito) {
            System.out.println("¡Reporte registrado exitosamente!");
        } else {
            System.out.println("Error: No existe un lugar registrado con el ID " + id);
        }
    }

    private static void menuAgregarLugar(GestorLugares gestor, Scanner sc) {
        System.out.print("Ingrese ID del nuevo lugar: ");
        while (!sc.hasNextInt()) {
            System.out.print("Debe ingresar un entero: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese nombre del lugar: ");
        String nombre = sc.nextLine();

        System.out.println("Tipo (1: CAFETERIA, 2: BIBLIOTECA, 3: CENTRO_COMERCIAL, 4: OTRO): ");
        while (!sc.hasNextInt()) {
            System.out.print("Seleccione del 1 al 4: ");
            sc.next();
        }
        int opTipo = sc.nextInt();

        String tipo = "OTRO";
        if (opTipo == 1) tipo = "CAFETERIA";
        else if (opTipo == 2) tipo = "BIBLIOTECA";
        else if (opTipo == 3) tipo = "CENTRO_COMERCIAL";

        System.out.print("Ingrese latitud: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Ingrese un valor numerico decimal: ");
            sc.next();
        }
        double lat = sc.nextDouble();

        System.out.print("Ingrese longitud: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Ingrese un valor numerico decimal: ");
            sc.next();
        }
        double lon = sc.nextDouble();

        int opEnchufes;
        do {
            System.out.print("¿Tiene enchufes disponibles? (1: Si, 2: No): ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese 1 o 2: ");
                sc.next();
            }
            opEnchufes = sc.nextInt();
        } while (opEnchufes != 1 && opEnchufes != 2);
        boolean enchufes = (opEnchufes == 1);

        int opWifi;
        do {
            System.out.print("¿Tiene WiFi? (1: Si, 2: No): ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese 1 o 2: ");
                sc.next();
            }
            opWifi = sc.nextInt();
        } while (opWifi != 1 && opWifi != 2);
        boolean wifi = (opWifi == 1);

        boolean exito = gestor.agregarLugar(id, nombre, tipo, lat, lon, enchufes, wifi);
        if (exito) {
            System.out.println("¡Lugar registrado exitosamente en el archivo!");
        } else {
            System.out.println("Error: El ID ya existe o los datos ingresados no son validos.");
        }
    }
}