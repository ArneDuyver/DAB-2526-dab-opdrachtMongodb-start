package be.kuleuven;

import java.util.HashMap;
import java.util.Objects;

public class Club {
  private String naam;
  private String gemeente;

  // Empty constructor
  public Club() {
  }

  // Non-empty constructor
  public Club(String naam, String gemeente) {
    this.naam = naam;
    this.gemeente = gemeente;
  }

  // Getters and setters
  public String getNaam() {
    return naam;
  }

  public void setNaam(String naam) {
    this.naam = naam;
  }

  public String getGemeente() {
    return gemeente;
  }

  public void setGemeente(String gemeente) {
    this.gemeente = gemeente;
  }

  // toString method
  @Override
  public String toString() {
    return "Club{" +
        "naam='" + naam + '\'' +
        ", gemeente='" + gemeente + '\'' +
        '}';
  }

  // equals method
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    Club club = (Club) o;
    return Objects.equals(naam, club.naam) &&
        Objects.equals(gemeente, club.gemeente);
  }

  @Override
  public int hashCode() {
    return Objects.hash(naam, gemeente);
  }

  // Method to convert to HashMap
  public HashMap<String, String> toHashMap() {
    HashMap<String, String> map = new HashMap<>();
    map.put("naam", naam);
    map.put("gemeente", gemeente);
    return map;
  }
}
