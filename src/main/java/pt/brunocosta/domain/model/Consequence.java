package pt.brunocosta.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import pt.brunocosta.domain.enums.ConsequenceType;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Consequence {
  public ConsequenceType type;
  public String value;
  public String text;
}
