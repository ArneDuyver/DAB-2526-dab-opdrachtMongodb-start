package be.kuleuven;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class Speler {
  private int tennisvlaanderenId;
  private String naam;
  private int punten;
  private boolean prof;
  private Club club;
  private List<Integer> likedTennisvlaanderenIds;

  // Empty constructor
  public Speler() {
    this.likedTennisvlaanderenIds = new ArrayList<>();
    this.prof = false; // Default value
  }

  // Non-empty constructor
  public Speler(int tennisvlaanderenId, String naam, int punten, Club club, List<Integer> likedTennisvlaanderenIds,
      boolean prof) {
    this.tennisvlaanderenId = tennisvlaanderenId;
    this.naam = naam;
    this.punten = punten;
    this.club = club;
    this.likedTennisvlaanderenIds = likedTennisvlaanderenIds;
    this.prof = prof;
  }

  // Getters and setters
  public int getTennisvlaanderenId() {
    return tennisvlaanderenId;
  }

  public void setTennisvlaanderenId(int tennisvlaanderenId) {
    this.tennisvlaanderenId = tennisvlaanderenId;
  }

  public String getNaam() {
    return naam;
  }

  public void setNaam(String naam) {
    this.naam = naam;
  }

  public int getPunten() {
    return punten;
  }

  public void setPunten(int punten) {
    this.punten = punten;
  }

  public boolean isProf() {
    return prof;
  }

  public void setProf(boolean prof) {
    this.prof = prof;
  }

  public Club getClub() {
    return club;
  }

  public void setClub(Club club) {
    this.club = club;
  }

  public List<Integer> getLikedTennisvlaanderenIds() {
    return likedTennisvlaanderenIds;
  }

  public void setLikedTennisvlaanderenIds(List<Integer> likedTennisvlaanderenIds) {
    this.likedTennisvlaanderenIds = likedTennisvlaanderenIds;
  }

  // toString method
  @Override
  public String toString() {
    return "Speler{" +
        "tennisvlaanderenId=" + tennisvlaanderenId +
        ", naam='" + naam + '\'' +
        ", punten=" + punten +
        ", club=" + club +
        ", likedTennisvlaanderenIds=" + likedTennisvlaanderenIds +
        ", prof=" + prof +
        '}';
  }

  // equals method
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    Speler speler = (Speler) o;
    return tennisvlaanderenId == speler.tennisvlaanderenId &&
        punten == speler.punten &&
        Objects.equals(naam, speler.naam) &&
        Objects.equals(club, speler.club) &&
        Objects.equals(likedTennisvlaanderenIds, speler.likedTennisvlaanderenIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tennisvlaanderenId, naam, punten, club, likedTennisvlaanderenIds);
  }

  // Method to convert to HashMap
  public HashMap<String, Object> toHashMap() {
    HashMap<String, Object> map = new HashMap<>();
    map.put("tennisvlaanderenId", tennisvlaanderenId);
    map.put("naam", naam);
    map.put("punten", punten);
    map.put("club", club);
    map.put("likedTennisvlaanderenIds", likedTennisvlaanderenIds);
    return map;
  }

  public static void main(String[] args) {
    List<Speler> spelers = new ArrayList<>();

    spelers.add(
        new Speler(1, "Tom Janssens", 1200, new Club("T.P.Tessenderlo", "Tessenderlo-Ham"), Arrays.asList(2, 3), true));
    spelers.add(new Speler(2, "Sofie Peeters", 1300, new Club("K.T.C Diest", "Diest"), Arrays.asList(1, 4), false));
    spelers.add(new Speler(3, "Liesbeth Maes", 1100, new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(1, 5), true));
    spelers.add(new Speler(4, "Bart De Smet", 1400, new Club("K.T.C Diest", "Diest"), Arrays.asList(2, 6), false));
    spelers.add(new Speler(5, "Anne Vermeulen", 1250, new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(3, 6), true));
    spelers.add(new Speler(6, "Kurt Willems", 1350, new Club("K.T.C Diest", "Diest"), Arrays.asList(4, 5), false));

    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    try {
      File file = new File("src/main/resources/initDb.json");
      file.getParentFile().mkdirs(); // Ensure the directory exists
      try (FileWriter writer = new FileWriter(file)) {
        gson.toJson(spelers, writer);
      }
      System.out.println("initDb.json has been created and populated with Speler objects using Gson.");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
