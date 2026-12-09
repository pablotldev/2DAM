package es.instituto.ejercicio24;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import es.instituto.utils.Colors;

public class Main {

  public static void main(String[] args) {
    MyHilo hilo = new MyHilo();
    boolean execute = false, running = false;
    String opt;
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
      do {
        System.out.println(Colors.BRIGHT_BLUE);
        System.out.println("En cualquier momento, introduce:");
        System.out.println("S para suspender el hilo");
        System.out.println("R para reanudar el hilo");
        System.out.println("* para finalizar");
        System.out.print("Introduce una opción: " + Colors.WHITE);
        opt = reader.readLine().trim();

        if (!execute) {
          hilo.start();
          execute = true;
          running = true;
        }

        if (opt.equalsIgnoreCase("S")) {
          if (running) {
            hilo.Suspende();
            System.out.println(Colors.PURPLE + "> Hilo suspendido");
            running = false;
          } else {
            System.out.println(Colors.PURPLE + "> El hilo ya está suspendido");
          }
        }

        if (opt.equalsIgnoreCase("R")) {
          if (!running) {
            hilo.Reanuda();
            System.out.println(Colors.PURPLE + "> Hilo reanudado");
            running = true;
          } else {
            System.out.println(Colors.PURPLE + "> El hilo ya está reanudado");
          }
        }
      } while (!opt.equals("*"));

      hilo.Termina();
      hilo.Reanuda();

      try {
        hilo.join();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.println(Colors.RED + "Se ha interrumpido el hilo");
      }

    } catch (IOException e) {
      System.err.println(Colors.RED + "Error de entrada/salida: " + e.getMessage());
    }

    System.out.println(Colors.CYAN + "Valor del contador: " + Colors.PURPLE + hilo.getContador());
    System.out.println(Colors.GRAY + "Programa finalizado");

  }

}
