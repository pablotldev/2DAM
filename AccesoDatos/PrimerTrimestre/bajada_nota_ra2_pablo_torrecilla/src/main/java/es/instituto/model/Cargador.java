package es.instituto.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Data
public class Cargador {

  public enum Estado {
    OPERATIVO, AVERIADO
  }

  private int id;
  @NonNull
  private String codigo;
  @NonNull
  private int potencia;
  @NonNull
  private Estado estado;

}
