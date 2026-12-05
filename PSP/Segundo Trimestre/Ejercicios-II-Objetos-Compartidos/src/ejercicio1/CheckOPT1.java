package ejercicio1;

import utils.Colors;

public class CheckOPT1 {

  private static final int SIZE = 10_000;
  private static final int PASSES = 1_000;

  public static void main(String[] args) throws InterruptedException {

    boolean monitor = args.length > 0;
    System.out.println(monitor ? Colors.GREEN + "Con monitor" : Colors.YELLOW + "Sin monitor");

    int[] buffer = new int[SIZE];
    Writer writer = new Writer(buffer, monitor);
    Reader reader = new Reader(buffer, monitor, PASSES);

    writer.start();
    reader.start();
    reader.join();
    writer.interrupt();
    writer.join();

  }

}
