package es.instituto.dao;

import java.sql.SQLException;
import java.util.List;

import es.instituto.model.Patinete;

public interface PatineteDAO {

  void createDB() throws SQLException;

  void createPatinete() throws SQLException;

  void insertPatinete(List<Patinete> patinetes) throws SQLException;

  List<Patinete> selectPatinete() throws SQLException;

}