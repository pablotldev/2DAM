package sacar_dinero;

/**
 * @author Mabel
 */
class SacarDinero extends Thread {
	private final Cuenta c;

	// constructor recibe una cadena para dar nombre al hilo y cuenta compartida por varias personas.
	public SacarDinero(String n, Cuenta c) {
		super(n);
		this.c = c;
	}

	@Override
	public void run() {
		for (int x = 1; x <= 4; x++) {
			c.retirarDinero(10, getName()); // se saca siempre la cantidad de 10

		}
	} // run	
}