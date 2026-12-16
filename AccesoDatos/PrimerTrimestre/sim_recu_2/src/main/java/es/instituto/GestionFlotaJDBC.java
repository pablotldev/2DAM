package es.instituto;

import java.sql.SQLException;
import java.util.List;

import es.instituto.dao.PatineteDAO;
import es.instituto.dao.impl.PatineteDAOImpl;
import es.instituto.model.Patinete;
import es.instituto.model.Patinete.Estado;
import es.instituto.utils.Colors;

public class GestionFlotaJDBC {

  void main() {

    try {
      PatineteDAO dao = new PatineteDAOImpl();
      dao.createDB();
      dao.createPatinete();

      // dao.insertPatinete(List.of(
      //     new Patinete("P-036", 39, Estado.DISPONIBLE),
      //     new Patinete("P-005", 99, Estado.TALLER),
      //     new Patinete("P-005", 52, Estado.DISPONIBLE)));

      dao.insertPatinete(List.of(
          new Patinete("P-036", 39, Estado.TALLER),
          new Patinete("P-005", 49, Estado.TALLER),
          new Patinete("P-050", 100, Estado.DISPONIBLE)));

      IO.print(Colors.CYAN);
      dao.selectPatinete().forEach(System.out::println);
    } catch (SQLException e) {
      System.err.println(Colors.RED + "Error en la conexión con la BBDD: " + e.getMessage());
    }

  }

}
