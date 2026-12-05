package ejercicio1;

public class Writer extends Thread {

  private final int[] buffer;
  private final boolean monitor;

  public Writer() {
    this.buffer = null;
    this.monitor = false;
  }

  public Writer(int[] buffer, boolean monitor) {
    this.buffer = buffer;
    this.monitor = monitor;
  }

  @Override
  public void run() {
    for (int val = 1; !isInterrupted(); val++) {
      if (monitor) {
        synchronized (buffer) {
          write(val);
        }
      } else {
        write(val);
      }
    }
  }

  private void write(int val) {
    for (int i = 0; i < buffer.length; i++) {
      buffer[i] = val;
    }
  }

}
