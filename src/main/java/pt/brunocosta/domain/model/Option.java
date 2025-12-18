package pt.brunocosta.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Option {
  public String description;
  public String gotoId;
  public Consequence consequence;
}
