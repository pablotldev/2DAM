package es.instituto.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.instituto.dao.PatineteDAO;
import es.instituto.db.ConnectionDB;
import es.instituto.models.Patinete;
import es.instituto.models.Patinete.Estado;
import es.instituto.utils.Colors;

public class PatineteDAOImpl implements PatineteDAO {

  private Patinete mapper(ResultSet rs) throws SQLException {
    return new Patinete(rs.getInt(1), rs.getString(2), rs.getInt(3), Estado.valueOf(rs.getString(4)));
  }

  @Override
  public void createPatinete() throws SQLException {
    String create = """
        CREATE TABLE IF NOT EXISTS patinetes(
          id INT PRIMARY KEY AUTO_INCREMENT,
          matricula VARCHAR(100) UNIQUE,
          nivelBateria INT,
          estado ENUM('DISPONIBLE', 'TALLER')
        )
        """;

    try (Connection con = ConnectionDB.getConnection();
        Statement st = con.createStatement()) {

      st.executeUpdate(create);
      System.out.println(Colors.GREEN + "Tabla \"patinetes\" disponible");
    }
  }

  @Override
  public void insertPatinete(List<Patinete> patinetes) throws SQLException {
    String insert = """
        INSERT INTO patinetes (matricula, nivelBateria, estado) VALUES (?, ?, ?)
        """;

    try (Connection con = ConnectionDB.getConnection()) {
      con.setAutoCommit(false);
      try (PreparedStatement ps = con.prepareStatement(insert)) {

        for (Patinete pat : patinetes) {
          ps.setString(1, pat.getMatricula());
          ps.setInt(2, pat.getNivelBatería());
          ps.setString(3, pat.getEstado().toString());

          ps.executeUpdate();
        }

        con.commit();
        System.out.println(Colors.GREEN + "Se han insertado los datos correctamente");
      } catch (SQLException e) {
        System.err.println(Colors.RED + "Error de inserción, no se ha insertado ningún dato");
        con.rollback();
      } finally {
        con.setAutoCommit(true);
      }
    }
  }

  @Override
  public List<Patinete> selectPatinete() throws SQLException {
    String sql = """
        SELECT * FROM patinetes WHERE estado = 'TALLER'
        """;
    List<Patinete> patinetes = new ArrayList<>();

    try (Connection con = ConnectionDB.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql)) {

      while (rs.next()) {
        patinetes.add(mapper(rs));
      }

    }
    return patinetes;
  }

}
