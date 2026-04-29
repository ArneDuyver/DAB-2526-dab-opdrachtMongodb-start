package be.kuleuven;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.assertj.core.api.Assertions.*;
import static org.junit.Assert.assertNotNull;

public class SpelerRepositoryTest {
  protected final String CONNECTIONSTRING_TO_TEST_DB = "jdbc:sqlite:testdatabase.db";
  protected final String USER_OF_TEST_DB = "";
  protected final String PWD_OF_TEST_DB = "";

  protected SpelerRepository spelerRepository;

  @Before
  public void createDatabaseAndInitializeConnectionManager() {
    spelerRepository = new SpelerRepository();
    spelerRepository.destroyDatabase();
    spelerRepository.createDatabase();
  }

  @After
  public void closeConnections() {
    spelerRepository.destroyDatabase();
  }

  @Test
  public void givenNewSpeler_whenAddSpelerToDb_assertThatSpelerIsInDb() {
    // Arrange
    int tennisvlaanderenId = 7;
    Speler newSpeler = new Speler(tennisvlaanderenId, "Jan Jansen", 5, new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(1, 2), true);

    // Act
    spelerRepository.addSpelerToDb(newSpeler);

    // Assert
    Speler spelerToCheck = spelerRepository.getSpelerByTennisvlaanderenId(tennisvlaanderenId);
    assertThat(spelerToCheck).isEqualTo(newSpeler);
  }

  @Test
  public void given1_whenGetSpelerByTennisvlaanderenId_assertThatSpelerIsNadal() {
    // Arrange
    int tennisvlaanderenId = 1;
    Speler spelerSolution = new Speler(tennisvlaanderenId, "Tom Janssens", 10,
        new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(2, 3), true);

    // Act
    Speler spelerToCheck = spelerRepository.getSpelerByTennisvlaanderenId(tennisvlaanderenId);

    // Assert
    assertThat(spelerToCheck).isEqualTo(spelerSolution);
  }

  @Test
  public void given1_whenGetAllSpelers_assertThatAllSixPlayersAreEqual() {
    // Arrange
    ArrayList<Speler> spelersSolution = new ArrayList<Speler>();
    spelersSolution.add(new Speler(1, "Tom Janssens", 10,
        new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(2, 3), true));
    spelersSolution.add(new Speler(2, "Sofie Peeters", 10,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(1, 4), false));
    spelersSolution.add(new Speler(3, "Liesbeth Maes", 5,
        new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(1, 5), true));
    spelersSolution.add(new Speler(4, "Bart De Smet", 5,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(2, 6), false));
    spelersSolution.add(new Speler(5, "Anne Vermeulen", 5,
        new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(3, 6), true));
    spelersSolution.add(new Speler(6, "Kurt Willems", 3,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(4, 5), false));

    // Act
    List<Speler> spelersToCheck = spelerRepository.getAllSpelers();

    // Assert
    assertThat(spelersToCheck.get(0)).isEqualTo(spelersSolution.get(0));
    assertThat(spelersToCheck.get(1)).isEqualTo(spelersSolution.get(1));
    assertThat(spelersToCheck.get(2)).isEqualTo(spelersSolution.get(2));
    assertThat(spelersToCheck.get(3)).isEqualTo(spelersSolution.get(3));
    assertThat(spelersToCheck.get(4)).isEqualTo(spelersSolution.get(4));
    assertThat(spelersToCheck.get(5)).isEqualTo(spelersSolution.get(5));
  }

  @Test
  public void givenUpdatedSpeler1_whenUpdateSpelerInDb_assertThatSpelerIsNewUpdatedSpeler() {
    // Arrange
    int tennisvlaanderenId = 1;
    Speler updatedSpeler = new Speler(tennisvlaanderenId, "Tom Janssens", 5,
        new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(1, 2), true);

    // Act
    spelerRepository.updateSpelerInDb(updatedSpeler);

    // Assert
    Speler spelerToCheck = spelerRepository.getSpelerByTennisvlaanderenId(tennisvlaanderenId);
    assertThat(spelerToCheck).isEqualTo(updatedSpeler);
  }

  @Test
  public void givenSpeler1_whenDeleteSpelerInDb_assertThatSpeler1IsNull() {
    // Arrange
    int tennisvlaanderenId = 1;

    // Act
    spelerRepository.deleteSpelerInDb(tennisvlaanderenId);

    // Assert
    Speler spelerToCheck = spelerRepository.getSpelerByTennisvlaanderenId(tennisvlaanderenId);
    assertThat(spelerToCheck).isEqualTo(null);
  }

  @Test
  public void givenKTCDiest_whenGetAllSpelersOfClub_assertThatAllThreePlayersAreEqual() {
    // Arrange
    ArrayList<Speler> spelersSolution = new ArrayList<Speler>();
    spelersSolution.add(new Speler(2, "Sofie Peeters", 10,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(1, 4), false));
    spelersSolution.add(new Speler(4, "Bart De Smet", 5,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(2, 6), false));
    spelersSolution.add(new Speler(6, "Kurt Willems", 3,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(4, 5), false));

    // Act
    List<Speler> spelersToCheck = spelerRepository.getAllSpelersOfClub("K.T.C Diest");

    // Assert
    assertThat(spelersToCheck.get(0)).isEqualTo(spelersSolution.get(0));
    assertThat(spelersToCheck.get(1)).isEqualTo(spelersSolution.get(1));
    assertThat(spelersToCheck.get(2)).isEqualTo(spelersSolution.get(2));
  }

  @Test
  public void given5False2_whenGetFilteredSpelers_assertThatAllTwoPlayersAreEqual() {
    // Arrange
    ArrayList<Speler> spelersSolution = new ArrayList<Speler>();
    spelersSolution.add(new Speler(4, "Bart De Smet", 5,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(2, 6), false));
    spelersSolution.add(new Speler(6, "Kurt Willems", 3,
        new Club("K.T.C Diest", "Diest"),
        Arrays.asList(4, 5), false));

    // Act
    List<Speler> spelersToCheck = spelerRepository.getFilteredSpelers(5, false, 2);

    // Assert
    assertThat(spelersToCheck.get(0)).isEqualTo(spelersSolution.get(0));
    assertThat(spelersToCheck.get(1)).isEqualTo(spelersSolution.get(1));
  }

  @Test
  public void given_whenGetAveragePointsOfAllPlayers_assert6point33() {
    // Arrange
    float solution = (float) 6.33;

    // Act
    float resultToCheck = spelerRepository.getAveragePointsOfAllPlayers();

    // Assert
    assertThat(resultToCheck).isEqualTo(solution);
  }

}
