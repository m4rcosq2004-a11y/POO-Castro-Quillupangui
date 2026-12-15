package repaso.epn.ec;

import java.util.Scanner;
import java.util.Locale;

public class AccesoMetro {
    //Pida el saldo actual y si es mayor o igual a 0.25 se resta al saldo y
	// si es menor que salga "Saldo insuficiente, recargue su tarjeta"
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		teclado.useLocale(Locale.US);
		System.out.println("Ingrese su saldo actual:");
		double saldo = teclado.nextDouble();
		
		if (saldo>=0.25) {
			saldo=saldo-0.25;
			System.out.println("Su saldo actual es: " + saldo);
			System.out.println("Pase Adelante");
		}
		else {
			System.out.println("Saldo Insuficiente, recargue su tarjeta, saldo actual = " + saldo);
		}
	}
}
