package es.instituto;

import java.sql.SQLException;
import java.util.List;

import es.instituto.dao.PatineteDAO;
import es.instituto.dao.impl.PatineteDAOImpl;
import es.instituto.models.Patinete;
import es.instituto.models.Patinete.Estado;
import es.instituto.utils.Colors;

public class GestionFlotaJDBC {

  public static void main(String[] args) {
    PatineteDAO dao = new PatineteDAOImpl();

    try {
      dao.createPatinete();
      dao.insertPatinete(List.of(
          new Patinete("1234", 68, Estado.TALLER),
          new Patinete("1542", 90, Estado.DISPONIBLE),
          new Patinete("6532", 67, Estado.TALLER)));

      List<Patinete> patinetesTaller = dao.selectPatinete();
      IO.print(Colors.BLUE);
      patinetesTaller.forEach(System.out::println);
    } catch (SQLException e) {
      System.err.println(Colors.RED + e.getMessage());
    }

  }

}
