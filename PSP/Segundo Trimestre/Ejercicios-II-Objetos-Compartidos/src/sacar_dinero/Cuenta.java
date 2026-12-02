package sacar_dinero;

import utils.Colors;

/**
 *
 * @author Mabel
 */
class Cuenta {
	private int saldo;

	Cuenta(int s) {
		saldo = s;
	}

	public int getSaldo() {
		return saldo;
	}

	public void restar(int cantidad) {
		saldo -= cantidad;
	}

	public void sumar(int cantidad) {
		saldo += cantidad;
	}

	//public synchronized void retirarDinero(int cant, String nom) {
	public synchronized void retirarDinero(int cant, String nom) {
		if (getSaldo() >= cant && cant > 0) {
			System.out.println(nom + ": SE VA A RETIRAR SALDO (ACTUAL ES: " + getSaldo() + ")");
			try {
				Thread.sleep(500);//para que el hilo se duerma mientras el otro hace operaciones.
			} catch (InterruptedException ex) {
			}

			restar(cant);

			System.out.println("\t" + nom + " retira =>" + cant + " ACTUAL(" + getSaldo() + ")");
		} else {
			System.out.println(nom + " No puede retirar dinero, NO HAY SALDO(" + getSaldo() + ")");
		}
		if (getSaldo() < 0) {
			System.out.println("SALDO NEGATIVO => " + getSaldo());
		}
	}//retirar

	public synchronized void ingresarDinero(int cant, String nom) {
		if (cant <= 0) {
			System.out.println(Colors.YELLOW + "El saldo a ingresar no puede ser negativo");
			return;
		}
		try {
			Thread.sleep(500);//para que el hilo se duerma mientras el otro hace operaciones.
		} catch (InterruptedException ex) {
		}

		sumar(cant);

		System.out.println("\t" + nom + " añade =>" + cant + " ACTUAL(" + getSaldo() + ")");
		if (getSaldo() < 0) {
			System.out.println("SALDO NEGATIVO => " + getSaldo());
		}
	} // ingresar

	public synchronized void consultarDinero() {
		System.out.println(Colors.BRIGHT_BLUE + "Saldo actual => " + Colors.BRIGHT_PURPLE + getSaldo());
	}

}
