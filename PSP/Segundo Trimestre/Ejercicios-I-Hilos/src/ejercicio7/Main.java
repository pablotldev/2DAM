package ejercicio7;

public class Main {

  public static void main(String[] args) {

    for (int i = 0; i < 10; i++) {
      new Triangulo((int) (Math.random()* 9) + 1, (int) (Math.random()* 9) + 1).run();
    }

  }

}
