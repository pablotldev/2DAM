package ejercicio2;

import utils.Colors;

public class Cliente extends Thread {

  private Cuenta cuenta;
  private String nombre;
  private double cantidad;
  private double total = 0;

  private Cliente() {
  }

  public Cliente(Cuenta cuenta, String nombre, double cantidad) {
    this.cuenta = cuenta;
    this.nombre = nombre;
    this.cantidad = cantidad;
  }

  public double getTotal() {
    return total;
  }

  @Override
  public void run() {
    while (cuenta.retirarSaldo(cantidad)) {
      total += cantidad;
      System.out.println(Colors.GREEN + nombre + " ha retirado " + cantidad + " (Cuenta: " + cuenta.getSaldo() + ")");
      try {
        sleep(50);
      } catch (InterruptedException e) {
        currentThread().interrupt();
        break;
      }
    }
    System.out.println(Colors.YELLOW + nombre + " no puede retirar más." + Colors.CYAN + "Actual: " + cuenta.getSaldo()
        + ", Retirar: " + cantidad);
  }

  @Override
  public String toString() {
    return "Cliente [cuenta=" + cuenta + ", nombre=" + nombre + ", cantidad=" + cantidad + ", total=" + total + "]";
  }

}
