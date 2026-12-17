package es.instituto.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.instituto.dao.CargadorDAO;
import es.instituto.db.ConnectionDB;
import es.instituto.model.Cargador;
import es.instituto.model.Cargador.Estado;
import es.instituto.utils.Colors;

public class CargadorDAOImpl implements CargadorDAO {

  private static Cargador mapper(final ResultSet rs) throws SQLException {
    return new Cargador(
        rs.getInt("id"),
        rs.getString("codigo"),
        rs.getInt("potencia"),
        Estado.valueOf(rs.getString("estado")));
  }

  @Override
  public void createCargadores() throws SQLException {
    final String create = """
        CREATE TABLE IF NOT EXISTS cargadores(
          id INT PRIMARY KEY AUTO_INCREMENT,
          codigo VARCHAR(100) UNIQUE,
          potencia INT,
          estado ENUM('OPERATIVO', 'AVERIADO')
        )
        """;

    try (Connection con = ConnectionDB.getConnection();
        Statement stmt = con.createStatement()) {

      stmt.execute(create);
      IO.println(Colors.GREEN + "La tabla \"cargadores\" está lista para utilizarse.");
    }

  }

  @Override
  public void insertCargadores(final List<Cargador> cargadores) throws SQLException {
    final String insert = """
        INSERT INTO cargadores (codigo, potencia, estado) VALUES (?, ?, ?)
        """;

    try (Connection con = ConnectionDB.getConnection()) {
      con.setAutoCommit(false);
      try (PreparedStatement ps = con.prepareStatement(insert)) {

        for (final Cargador c : cargadores) {
          ps.setString(1, c.getCodigo());
          ps.setInt(2, c.getPotencia());
          ps.setString(3, c.getEstado().toString());

          ps.executeUpdate();
        }

        con.commit();
        IO.println(Colors.GREEN + "Se ha insertado exitosamente el lote.");

      } catch (final SQLException _) {
        System.err.println(Colors.YELLOW + "La inserción del lote ha fallado.");
        con.rollback();
      } finally {
        //? No haría falta hacer esto, pues al crear una conexión cada vez se restablece el autocommit en true
        con.setAutoCommit(true);
      }
    }
  }

  @Override
  public List<Cargador> selectCargadores(final Estado estado) throws SQLException {
    final String select = """
        SELECT * FROM cargadores WHERE estado = ?
        """;
    final List<Cargador> cargadores = new ArrayList<>();

    try (Connection con = ConnectionDB.getConnection();
        PreparedStatement ps = con.prepareStatement(select)) {

      ps.setString(1, estado.toString());
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          cargadores.add(mapper(rs));
        }
      }
    }
    return cargadores;
  }

  @Override
  public void updateCargadores(String codigo, int potencia) throws SQLException {
    String update = """
        UPDATE cargadores SET potencia = ?, estado = 'OPERATIVO' WHERE codigo = ?
        """;

    try (Connection con = ConnectionDB.getConnection();
        PreparedStatement ps = con.prepareStatement(update)) {

      ps.setInt(1, potencia);
      ps.setString(2, codigo);

      if (ps.executeUpdate() == 0) {
        IO.println(Colors.YELLOW + "El código " + Colors.PURPLE + codigo + Colors.YELLOW
            + " no existe en la tabla. No se ha actualizado ningún campo.");
        return;
      }
      IO.println(Colors.GREEN + "Se ha actualizado el cargador con código " + Colors.PURPLE + codigo);
    }
  }

}
