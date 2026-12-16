package almacenes;

import utils.Colors;

public class Cliente extends Thread {

  private final Producto p;
  private final int id;

  public Cliente(Producto p, int id) {
    this.p = p;
    this.id = id;
  }

  @Override
  public void run() {
    for (int intentoAcceso = 0; intentoAcceso < 10; intentoAcceso++) {
      if (p.intentoAcceso()) {
        try {
          if (p.getCantidad() > 0) {
            p.cogerProducto();
            System.out.println(
                Colors.GREEN + "El cliente " + id + " ha entrado en " + Colors.BRIGHT_PURPLE + (intentoAcceso + 1)
                    + Colors.GREEN + " intentos y ha cogido un producto. Stock restante: " + Colors.PURPLE
                    + p.getCantidad());
            return;
          } else {
            System.out.println(Colors.YELLOW + "El cliente " + id + " ha entrado en "
                + Colors.BRIGHT_PURPLE + (intentoAcceso + 1) + Colors.YELLOW + " intentos pero no queda stock");
            return;
          }
        } finally {
          p.salir();
        }
      } else {
        IO.println(Colors.GRAY + "El cliente " + id + " ha intentado entrar, pero no lo ha conseguido. (Intento "
            + (intentoAcceso + 1) + ")");
      }
      try {
        sleep(25);
      } catch (InterruptedException e) {
      }
    }
    System.out.println(Colors.RED + "El cliente " + id + " no ha entrado y se ha ido");
  }

}
