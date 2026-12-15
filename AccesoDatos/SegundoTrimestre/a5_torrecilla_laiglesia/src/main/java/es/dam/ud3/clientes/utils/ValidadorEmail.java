package es.dam.ud3.clientes.utils;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class ValidadorEmail implements VetoableChangeListener {

  @Override
  public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
    String newValue = (String) evt.getNewValue();
    if (newValue == null)
      throw new PropertyVetoException("El campo no puede estar vacío", evt);
    if (!newValue.matches("[^@]+@[^@]+\\.[^@]+"))
      throw new PropertyVetoException("El email debe contener un arroba (\"@\") y un punto después del arroba", evt);
  }
}