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
import es.instituto.model.Patinete;
import es.instituto.model.Patinete.Estado;
import es.instituto.utils.Colors;

public class PatineteDAOImpl implements PatineteDAO {

  private static Patinete mapper(ResultSet rs) throws SQLException {
    return new Patinete(
        rs.getInt(1),
        rs.getString(2),
        rs.getInt(3),
        Estado.valueOf(rs.getString(4)));
  }

  @Override
  public void createDB() throws SQLException {
    final String db = """
        CREATE DATABASE IF NOT EXISTS movilidad_db_2
        """;

    try (Connection con = ConnectionDB.getFirstConnection();
        Statement stmt = con.createStatement()) {
      stmt.execute(db);
      IO.println(Colors.BLUE + "La Base de Datos movilidad_db_2 está lista para usarse.");
    }
  }

  @Override
  public void createPatinete() throws SQLException {
    final String create = """
        CREATE TABLE IF NOT EXISTS patinetes (
          id INT PRIMARY KEY AUTO_INCREMENT,
          matricula VARCHAR(100) UNIQUE,
          nivelBateria INT,
          estado ENUM('DISPONIBLE', 'TALLER')
        )
        """;

    try (Connection con = ConnectionDB.getConnection();
        Statement stmt = con.createStatement()) {

      stmt.execute(create);
      IO.println(Colors.GREEN + "La tabla \"patinetes\" está lista para usarse.");

    }
  }

  @Override
  public void insertPatinete(final List<Patinete> patinetes) throws SQLException {
    final String insert = """
        INSERT INTO patinetes (matricula, nivelBateria, estado) VALUES (?, ?, ?)
            """;

    try (Connection con = ConnectionDB.getConnection()) {
      con.setAutoCommit(false);
      try (PreparedStatement ps = con.prepareStatement(insert)) {

        for (final Patinete p : patinetes) {
          ps.setString(1, p.getMatricula());
          ps.setInt(2, p.getNivelBateria());
          ps.setString(3, p.getEstado().toString());

          ps.executeUpdate();
        }

        con.commit();
        IO.println(Colors.GREEN + "Todos los datos han sido añadidos correctamente");
      } catch (final SQLException e) {
        con.rollback();
        throw e;
      } finally {
        con.setAutoCommit(true);
      }
    }
  }

  @Override
  public List<Patinete> selectPatinete() throws SQLException {
    String select = """
        SELECT * FROM patinetes WHERE estado = 'TALLER'
        """;
    List<Patinete> patinetes = new ArrayList<>();

    try (Connection con = ConnectionDB.getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(select)) {

      while (rs.next()) {
        patinetes.add(mapper(rs));
      }
    }

    return patinetes;
  }

}
