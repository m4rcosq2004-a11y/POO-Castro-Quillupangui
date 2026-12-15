package repaso.epn.ec;

public class TiendaCelulares {
    public static void main(String[] args) {
        Celular celUsado = new Celular("Samsung", 45);
        Celular celNuevo = new Celular("Xiaomi");

        // Probamos gastar batería
        celUsado.usarApp(40); // Gasta 20%, le queda 25%
        celUsado.mostrarInfo();

        // Probamos cargar más de la cuenta para ver la regla del 100%
        celNuevo.cargar(50);  // Aunque tenía 100 + 50, la regla lo frena en 100%

        // Usamos el GETTER para tomar una decisión en el main
        if (celUsado.getBateria() < 30) {
            System.out.println("Alerta: El " +celUsado.getMarca()+ " necesita cargador pronto.");
        }
    }
}