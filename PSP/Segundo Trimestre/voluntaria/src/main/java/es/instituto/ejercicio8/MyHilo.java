package es.instituto.ejercicio8;

import es.instituto.utils.Colors;

public class MyHilo extends Thread {

  private final SolicitaSuspender suspender = new SolicitaSuspender();
  private final long ms;
  private volatile int count = 0;
  private volatile boolean end = false;

  public MyHilo(String name, long ms) {
    super(name);
    this.ms = ms;
  }

  public void Suspende() {
    suspender.set(true);
  }

  public void Reanuda() {
    suspender.set(false);
  }

  public void Termina() {
    end = true;
  }

  public int getCount() {
    return count;
  }

  public boolean isSuspendido() {
    return suspender.isSuspendido();
  }

  @Override
  public void run() {
    try {
      while (!end) {
        count++;
        System.out.println(Colors.GREEN + "[" + getName() + "] Contador: " + Colors.PURPLE + count);
        Thread.sleep(ms);
        suspender.esperarParaReanudar();
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    } finally {
      System.out.println(Colors.CYAN + "[" + getName() + "] Hilo finalizado. Contador final: " + Colors.PURPLE + count);
    }
  }

}
