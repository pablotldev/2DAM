package ejercicio2;

import utils.Colors;

public class Banco {

  public static void main(String[] args) throws InterruptedException {

    Cuenta c = new Cuenta(1000);
    Cliente c1 = new Cliente(c, "Juan", 55);
    Cliente c2 = new Cliente(c, "Yesenia", 25);

    System.out.println(Colors.BLUE + "Saldo en la cuenta conjunta: " + c.getSaldo());

    c1.start();
    c2.start();
    c1.join();
    c2.join();

    System.out.println(Colors.GRAY + "Saldo final en la cuenta: " + c.getSaldo());
    System.out.println(c1);
    System.out.println(c2);
  }
}
