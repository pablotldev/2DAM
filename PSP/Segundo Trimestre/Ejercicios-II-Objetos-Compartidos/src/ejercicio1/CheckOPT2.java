package ejercicio1;

import utils.Colors;

public class CheckOPT2 {

  private static final int SIZE = 10_000;
  private static final int PASSES = 1_000;

  private static final int[] buffer = new int[SIZE];

  public static void main(String[] args) throws InterruptedException {

    boolean monitor = args.length > 0;
    System.out.println(monitor ? Colors.GREEN + "Con monitor" : Colors.YELLOW + "Sin monitor");

    Thread reader = new Thread(() -> {
      for (int i = 1; i < PASSES; i++) {
        boolean equal;
        if (monitor) {
          synchronized (buffer) {
            equal = check();
          }
        } else {
          equal = check();
        }
        System.out.println(Colors.BLUE + "Lectura " + Colors.PURPLE + i + Colors.BLUE + ": "
            + (equal ? Colors.CYAN + "correcto" : Colors.YELLOW + "ERROR"));
      }
    });

    Thread writer = new Thread(() -> {
      for (int val = 1; !Thread.currentThread().isInterrupted(); val++) {
        if (monitor) {
          synchronized (buffer) {
            write(val);
          }
        } else {
          write(val);
        }
      }
    });

    writer.start();
    reader.start();
    reader.join();
    writer.interrupt();
    writer.join();

  }

  private static void write(int val) {
    for (int i = 0; i < SIZE; i++) {
      buffer[i] = val;
    }
  }

  private static boolean check() {
    int first = buffer[0];
    for (int i = 1; i < SIZE; i++) {
      if (buffer[i] != first) {
        return false;
      }
    }
    return true;
  }

}
