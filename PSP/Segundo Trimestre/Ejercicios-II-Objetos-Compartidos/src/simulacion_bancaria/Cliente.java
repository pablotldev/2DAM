package simulacion_bancaria;

import utils.Colors;

public class Cliente extends Thread {

  private Cuenta cuenta;
  private String nombre;
  private double cantidadRetirar;
  private double cantidadIngresar;
  private double total = 0;
  private int operacionR;
  private int operacionI;

  private Cliente() {
  }

  public Cliente(Cuenta cuenta, String nombre, double cantidadRetirar, double cantidadIngresar, int operacionR,
      int operacionI) {
    this.cuenta = cuenta;
    this.nombre = nombre;
    this.cantidadRetirar = cantidadRetirar;
    this.cantidadIngresar = cantidadIngresar;
    this.operacionR = operacionR;
    this.operacionI = operacionI;
  }

  public double getTotal() {
    return total;
  }

  @Override
  public void run() {
    for (int i = 0; i < operacionR; i++) {

      if (cuenta.retirarSaldo(cantidadRetirar)) {
        total += cantidadRetirar;
        System.out.println(Colors.GREEN + nombre + " ha retirado " + cantidadRetirar + " (Cuenta: " + cuenta.getSaldo()
            + ", Operación nº" + (i + 1) + " )");
        try {
          sleep(50);
        } catch (InterruptedException e) {
          currentThread().interrupt();
          break;
        }
      } else {
        System.out
            .println(Colors.YELLOW + nombre + " no puede retirar más." + Colors.CYAN + "Actual: " + cuenta.getSaldo()
                + ", Retirar: " + cantidadRetirar);
      }
      cuenta.ingresarSaldo(cantidadIngresar);
    }
  }

  @Override
  public String toString() {
    return "Cliente [cuenta=" + cuenta + ", nombre=" + nombre + ", cantidadRetirar=" + cantidadRetirar + ", total="
        + total + "]";
  }

}
