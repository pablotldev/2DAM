package ejercicio8;

import utils.Colors;

public class Pitufo extends Thread {

  private String nombre;

  public Pitufo() {
  }

  public Pitufo(String nombre) {
    this.nombre = nombre;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  @Override
  public void run() {
    for (int i = 0; i < 3; i++) {
      System.out.println(Colors.PURPLE + nombre + Colors.GREEN + " come un " + Colors.PURPLE + (i + 1) + "º"
          + Colors.GREEN + " pan con queso");
    }
    System.out.println(Colors.PURPLE + nombre + Colors.GRAY + " terminó");
  }

}
