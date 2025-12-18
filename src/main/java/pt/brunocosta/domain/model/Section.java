package pt.brunocosta.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import pt.brunocosta.domain.enums.SectionType;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Section {
  public String id;
  public String text;
  public SectionType type;
  public List<Option> options;
}
