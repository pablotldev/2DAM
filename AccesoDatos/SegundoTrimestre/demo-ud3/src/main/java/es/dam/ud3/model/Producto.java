package es.dam.ud3.model;

import java.io.Serializable;
import java.util.Arrays;

public class Producto implements Serializable { // Regla 2
  private static final long serialVersionUID = 1L;

  private int id;
  private String desc;
  private String[] categorias = new String[0];
  // Regla 3

  public Producto() { // Regla 1 -> 
  }

  public Producto(int id, String desc) {
    this.id = id;
    this.desc = desc;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getDesc() {
    return desc;
  }

  public void setDesc(String desc) {
    this.desc = desc;
  }

  public String[] getCategorias() {
    return categorias;
  }

  public String getCategorias(int i) {
    return categorias[i];
  }

  public void setCategorias(String[] categorias) {
    this.categorias = categorias;
  }

  public void setCategorias(int i, String valor) {
    categorias[i] = valor;
  }

  @Override
  public String toString() {
    return id + " - " + desc + " " + Arrays.toString(categorias);
  }

}
