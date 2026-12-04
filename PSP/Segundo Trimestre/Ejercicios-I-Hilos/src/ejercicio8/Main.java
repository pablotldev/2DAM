package ejercicio8;

import java.util.ArrayList;
import java.util.List;

public class Main {

  private static final List<String> PITUFOS = new ArrayList<>(
      List.of(
          "Papá pitufo",
          "Pitufina",
          "Filósofo",
          "Pintor",
          "Gruñón",
          "Bromista",
          "Dormilón",
          "Tímido",
          "Tontín",
          "Bonachón",
          "Romántico"));

  public static void main(String[] args) {
    for (String p : PITUFOS) {
      new Pitufo(p).start();
    }
  }
}