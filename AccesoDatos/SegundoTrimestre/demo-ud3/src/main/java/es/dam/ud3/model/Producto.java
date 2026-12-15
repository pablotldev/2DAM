package es.dam.ud3.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.util.Arrays;

public class Producto implements Serializable { // Regla 2

  private static final long serialVersionUID = 1L;

  private int id;
  private String desc;
  // Regla 3
  private String[] categorias = new String[0];
  private int stock;
  private int stockMin;
  private double pvp;

  private transient boolean modificado;

  private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
  private final VetoableChangeSupport vcs = new VetoableChangeSupport(this);

  public Producto() { // Regla 1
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

  public int getStock() {
    return stock;
  }

  public void setStock(int newStock) {
    int oldStock = this.stock; //* 1.- Guardo el antiguo
    this.stock = newStock; //* 2.- Cambio
    pcs.firePropertyChange("stock", oldStock, newStock); //* 3.- Aviso
    this.modificado = true;
  }

  public int getStockMin() {
    return stockMin;
  }

  public void setStockMin(int stockMin) {
    this.stockMin = stockMin;
  }

  public double getPvp() {
    return pvp;
  }

  public void setPvp(double newPvp) throws PropertyVetoException {
    double oldPvp = this.pvp;
    vcs.fireVetoableChange("pvp", oldPvp, newPvp); //* 1.- Pregunto (puede lanzar excepción)
    this.pvp = newPvp; //* 2.- Solo si nadie lo ha vetado
    this.modificado = true;
  }

  public boolean isModificado() {
    return modificado;
  }

  public void addPropertyChangeListener(PropertyChangeListener listener) {
    pcs.addPropertyChangeListener(listener);
  }

  public void removePropertyChangeListener(PropertyChangeListener listener) {
    pcs.removePropertyChangeListener(listener);
  }

  public void addVetoableChangeListener(VetoableChangeListener listener) {
    vcs.addVetoableChangeListener(listener);
  }

  public void removeVetoableChangeListener(VetoableChangeListener listener) {
    vcs.removeVetoableChangeListener(listener);
  }

  @Override
  public String toString() {
    return "Producto [id=" + id + ", desc=" + desc + ", categorias=" + Arrays.toString(categorias) + ", stock=" + stock
        + ", pvp=" + pvp + "]";
  }

}
