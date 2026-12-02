package sacar_dinero;

public class ConsultarDinero extends Thread {

  private final Cuenta c;

  public ConsultarDinero(Cuenta c) {
    this.c = c;
  }

  @Override
  public void run() {
    c.consultarDinero();
  }

}
