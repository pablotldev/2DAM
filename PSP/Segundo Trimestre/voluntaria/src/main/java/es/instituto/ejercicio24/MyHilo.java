package es.instituto.ejercicio24;

import es.instituto.utils.Colors;

/**
*  Para suspender de forma segura el hilo se debe introducir en el hilo una variable, por ej, suspender
*  y comprobar su valor dentro del método run(), es lo que se hace en la llamada al 
*  método esperandoParaReanudar() de este código.
*	 El método Suspende del hilo da valor true a la variable para suspender el hilo.
*	 El método Reanuda da el valor false para que detenga la suspensión y continue
*	 ejecutándose el hilo.
**/

public class MyHilo extends Thread {

	private SolicitaSuspender suspender = new SolicitaSuspender();
	private int contador = 0; // Variable contador iniciada en 0
	private boolean terminar = false; // Variable para indicar el fin del bucle

	// volatile

	public void Suspende() {
		suspender.set(true); // petición de suspender hilo
	}

	public void Reanuda() {
		suspender.set(false); // petición de continuar
	}

	public void Termina() {
		terminar = true;
	}

	public int getContador() {
		return contador;
	}

	@Override
	public void run() {
		try {
			while (!terminar) {
				contador++;
				System.out.println(Colors.GREEN + "Contador: " + Colors.PURPLE + contador);
				Thread.sleep(1000);
				suspender.esperandoParaReanudar(); //comprobar
			}
		} catch (InterruptedException exception) {
		}
		System.out.println(Colors.GREEN + "El hilo ha finalizado el bucle");
	}

}