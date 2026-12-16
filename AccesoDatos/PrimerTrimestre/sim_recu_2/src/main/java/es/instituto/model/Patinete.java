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
public class Patinete {

  public enum Estado {
    DISPONIBLE, TALLER
  }

  private int id;
  @NonNull
  private String matricula;
  @NonNull
  private int nivelBateria;
  @NonNull
  private Estado estado;

}