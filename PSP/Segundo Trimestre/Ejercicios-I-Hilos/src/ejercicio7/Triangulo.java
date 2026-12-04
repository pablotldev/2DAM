package ejercicio7;

import utils.Colors;

public class Triangulo implements Runnable {

  private int base;
  private int altura;

  public Triangulo() {
  }

  public Triangulo(int altura, int base) {
    this.altura = altura;
    this.base = base;
  }

  private double area() {
    return base * altura / 2.0;
  }

  @Override
  public void run() {
    System.out.printf(Colors.BLUE + "Base: " + Colors.PURPLE + base + Colors.BLUE + ", Altura: " + Colors.PURPLE
        + altura + Colors.BLUE + ", Area: %s%.2f%n", Colors.PURPLE, area());
  }

}
