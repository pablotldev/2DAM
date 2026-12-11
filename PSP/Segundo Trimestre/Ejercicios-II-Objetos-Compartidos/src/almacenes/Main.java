package almacenes;

public class Main {
  public static void main(String[] args) {

    Producto p = new Producto();
    for (int i = 0; i < 300; i++) {
      new Cliente(p, (i + 1)).start();
    }

  }
}
