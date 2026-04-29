package be.kuleuven;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import org.bson.*;
import org.bson.conversions.Bson;

import com.mongodb.client.*;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Accumulators;
import com.google.gson.*;

public class SpelerRepository {
  public final static String DB_URI = "mongodb://localhost:27017";;
  public final static String DB_NAME = "Tennisvlaanderen";
  public final static String DB_COLLECTION = "spelers";

  private MongoClient mongoClient;
  private MongoDatabase database;
  private MongoCollection<Document> collection;

  public static void main(String[] args) {
    SpelerRepository sr = new SpelerRepository();
    sr.createDatabase();

    // Add a new Speler
    Speler newSpeler = new Speler(7, "Jan Jansen", 5, new Club("T.P.Tessenderlo", "Tessenderlo-Ham"),
        Arrays.asList(1, 2), true);
    sr.addSpelerToDb(newSpeler);
    sr.destroyDatabase();
  }

  public SpelerRepository() {
    try {
      this.mongoClient = MongoClients.create(DB_URI); // Initialize MongoClient here
      this.database = mongoClient.getDatabase(DB_NAME);
      this.collection = database.getCollection(DB_COLLECTION);
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException();
    }
  }

  public void createDatabase() {
    try {
      URI path = Objects.requireNonNull(App.class.getClassLoader().getResource("initDb.json")).toURI();
      var jsonArray = new String(Files.readAllBytes(Paths.get(path)));
      // Parse the JSON array into a list of documents
      List<Document> documents = new ArrayList<>();
      for (JsonElement element : JsonParser.parseString(jsonArray).getAsJsonArray()) {
        documents.add(Document.parse(element.toString()));
      }

      // Insert the documents into the collection
      collection.insertMany(documents);
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException();
    }
  }

  public void destroyDatabase() {
    try {
      collection.deleteMany(new Document());
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException();
    } finally {

    }
  }

  public void addSpelerToDb(Speler speler) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public Speler getSpelerByTennisvlaanderenId(int tennisvlaanderenId) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public List<Speler> getAllSpelers() {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public void updateSpelerInDb(Speler speler) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public void deleteSpelerInDb(int tennisvlaanderenId) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public List<Speler> getAllSpelersOfClub(String clubnaam) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public List<Speler> getFilteredSpelers(int maxPunten, boolean prof, int limit) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public float getAveragePointsOfAllPlayers() {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

}
