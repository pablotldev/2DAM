package es.instituto.dao;

import java.sql.SQLException;
import java.util.List;

import es.instituto.model.Cargador;
import es.instituto.model.Cargador.Estado;

public interface CargadorDAO {

  void createCargadores() throws SQLException;

  void insertCargadores(List<Cargador> cargadores) throws SQLException;

  List<Cargador> selectCargadores(Estado estado) throws SQLException;

  void updateCargadores(String codigo, int potencia) throws SQLException;

}
