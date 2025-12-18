package pt.brunocosta.domain.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import pt.brunocosta.domain.enums.Difficulty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Book {
  public String id;
  public String title;
  public String author;
  public Difficulty difficulty;
  public List<Section> sections;
}
