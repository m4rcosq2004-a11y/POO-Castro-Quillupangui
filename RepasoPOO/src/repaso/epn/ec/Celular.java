package repaso.epn.ec;

public class Celular {
    private String marca;
    private int bateria;

    // Constructor 1
    public Celular(String marca, int bateria) {
        this.marca = marca;
        this.bateria = bateria;
    }

    // Constructor 2
    public Celular(String marca) {
        this.marca = marca;
        this.bateria = 100;
    }

    // --- LO NUEVO ---

    // GETTER: Devuelve el valor de 'bateria' para poder leerlo desde otro archivo
    public int getBateria() {
        return this.bateria;
    }

    // MÉTODO CON REGLA: Gasta batería sin dejar que baje de 0
    public void usarApp(int minutos) {
        int gasto = minutos / 2; // Digamos que gasta 1% cada 2 minutos
        if (this.bateria - gasto >= 0) {
            this.bateria = this.bateria - gasto;
            System.out.println(this.marca + " usado por " + minutos + " min.");
        } else {
            this.bateria = 0;
            System.out.println(this.marca + " se quedó sin batería (0%).");
        }
    }

    // SETTER / MÉTODO CON REGLA: Carga batería sin pasarse de 100
    public void cargar(int porcentaje) {
        if (porcentaje > 0) {
            this.bateria = this.bateria + porcentaje;
            if (this.bateria > 100) {
                this.bateria = 100;
            }
            System.out.println(this.marca + " cargado. Nivel actual: " + this.bateria + "%");
        }
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + this.marca + " | Batería: " + this.bateria + "%");
    }
    
    public String getMarca() {
    	return this.marca;
    }
}