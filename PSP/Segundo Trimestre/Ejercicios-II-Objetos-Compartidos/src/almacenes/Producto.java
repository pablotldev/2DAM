package almacenes;

public class Producto {

  private static int cantidad = 100;
  private static boolean ocupado = false;

  public int getCantidad() {
    return cantidad;
  }

  public void cogerProducto() {
    Producto.cantidad--;
  }

  public synchronized boolean intentoAcceso() {
    if (ocupado) {
      return false;
    }
    ocupado = true;
    return true;
  }

  public synchronized void salir() {
    ocupado = false;
  }

}
