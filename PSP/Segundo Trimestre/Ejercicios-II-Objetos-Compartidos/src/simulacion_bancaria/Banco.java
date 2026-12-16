package simulacion_bancaria;

import utils.Colors;

public class Banco {

  public static void main(String[] args) throws InterruptedException {

    Cuenta acc = new Cuenta(1000);
    Cliente c1 = new Cliente(acc, "Juan", 100, 40);
    Cliente c2 = new Cliente(acc, "Yesenia", 50, 20);
    Cliente c3 = new Cliente(acc, "Paloma", 20, 60);

    System.out.println(Colors.BLUE + "Saldo en la cuenta conjunta: " + acc.getSaldo());

    c1.start();
    c2.start();
    c3.start();
    c1.join();
    c2.join();
    c3.join();

    System.out.println(Colors.GRAY + "Saldo final en la cuenta: " + acc.getSaldo());
    System.out.println(c1);
    System.out.println(c2);
    System.out.println(c3);
  }
}
