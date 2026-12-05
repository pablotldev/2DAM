package ejercicio1;

import utils.Colors;

public class Reader extends Thread {

  private final int[] buffer;
  private final boolean monitor;
  private final int passes;

  public Reader(int[] buffer, boolean monitor, int passes) {
    this.buffer = buffer;
    this.monitor = monitor;
    this.passes = passes;
  }

  public Reader() {
    this.buffer = null;
    this.monitor = false;
    this.passes = 0;
  }

  @Override
  public void run() {
    for (int i = 1; i <= passes; i++) {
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
  }

  private boolean check() {
    int first = buffer[0];
    for (int i = 1; i < buffer.length; i++) {
      if (buffer[i] != first) {
        return false;
      }
    }
    return true;
  }

}
