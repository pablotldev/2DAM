package es.instituto;

import java.sql.SQLException;
import java.util.List;

import es.instituto.dao.CargadorDAO;
import es.instituto.dao.impl.CargadorDAOImpl;
import es.instituto.model.Cargador;
import es.instituto.model.Cargador.Estado;
import es.instituto.utils.Colors;

public class GestionCargadoresJDBC {

  private static final Estado AVERIADO = Estado.AVERIADO;
  private static final Estado OPERATIVO = Estado.OPERATIVO;
  private static final String C1 = "MAD-CH-003";
  private static final String C2 = "MAD-CH-999";

  void main() {

    try {
      CargadorDAO dao = new CargadorDAOImpl();
      dao.createCargadores();

      dao.insertCargadores(List.of(
          new Cargador("MAD-CH-001", 22, OPERATIVO),
          new Cargador("MAD-CH-002", 50, AVERIADO),
          new Cargador(C1, 150, AVERIADO),
          new Cargador("MAD-CH-004", 11, AVERIADO)));

      dao.insertCargadores(List.of(
          new Cargador("MAD-CH-005", 50, OPERATIVO),
          new Cargador("MAD-CH-002", 50, AVERIADO)));

      IO.println(Colors.CYAN + "---- " + AVERIADO + " ----" + Colors.BLUE);
      dao.selectCargadores(AVERIADO).forEach(System.out::println);

      dao.updateCargadores(C1, 120);
      dao.updateCargadores(C2, 75);

      IO.println(Colors.CYAN + "---- " + AVERIADO + " ----" + Colors.BLUE);
      dao.selectCargadores(AVERIADO).forEach(System.out::println);
    } catch (SQLException e) {
      System.err.println(Colors.RED + "Error en la BBDD: " + e.getMessage());
    }

  }

}
