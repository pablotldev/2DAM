package es.instituto.ejercicio8;

public class SolicitaSuspender {

  private boolean suspender;

  public synchronized void set(boolean b) {
    suspender = b;
    notifyAll();
  }

  public synchronized boolean isSuspendido() {
    return suspender;
  }

  public synchronized void esperarParaReanudar() throws InterruptedException {
    while (suspender) {
      wait();
    }
  }
}
