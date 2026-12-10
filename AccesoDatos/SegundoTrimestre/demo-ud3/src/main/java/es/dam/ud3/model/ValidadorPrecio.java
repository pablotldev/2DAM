package es.dam.ud3.model;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class ValidadorPrecio implements VetoableChangeListener {

  @Override
  public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
    double oldValue = (Double) evt.getOldValue();
    double newValue = (Double) evt.getNewValue();
    if (newValue < 0)
      throw new PropertyVetoException("El precio no puede ser negativo: " + newValue, evt);

    if (oldValue > 0 && newValue > oldValue * 1.5)
      throw new PropertyVetoException("Subida de más del 50% de " + oldValue + " a " + newValue, evt);
  }

}
