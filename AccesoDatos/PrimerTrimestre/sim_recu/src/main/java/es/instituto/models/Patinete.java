package es.instituto.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.EqualsAndHashCode.Exclude;

@NoArgsConstructor
@AllArgsConstructor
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
  private int nivelBatería;
  @NonNull
  private Estado estado;

}
