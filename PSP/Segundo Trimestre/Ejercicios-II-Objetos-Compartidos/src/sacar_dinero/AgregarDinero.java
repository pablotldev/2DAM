package sacar_dinero;

public class AgregarDinero extends Thread {

  private final Cuenta c;

  public AgregarDinero(String nombre, Cuenta c) {
    super(nombre);
    this.c = c;
  }

  @Override
  public void run() {
    for (int x = 1; x <= 4; x++) {
      c.ingresarDinero(10, getName());
      // se saca siempre la cantidad de 10
    }

  }

}
