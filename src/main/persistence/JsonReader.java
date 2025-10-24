package persistence;

import model.Instrument;
import model.Store;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads instrument store from JSON data stored in file
public class JsonReader {

    private String source;

    /*
     * EFFECTS: constructs reader to read from source file
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /*
     * EFFECTS: reads instrument store from file and returns it;
     * throws IOException if an error occurs reading data from file
     */
    public Store read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseStore(jsonObject);
    }

    /*
     * EFFECTS: reads source file as string and returns it
     */
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    /*
     * EFFECTS: parses instrument store from JSON object and returns it
     */
    private Store parseStore(JSONObject jsonObject) {
        Store store = new Store();
        JSONArray availableInstruments = jsonObject.getJSONArray("availableInstruments");
        JSONArray soldInstruments = jsonObject.getJSONArray("soldInstruments");

        for (Object json : availableInstruments) {
            JSONObject instrumentJson = (JSONObject) json;
            addAvailableInstrument(store, instrumentJson);
        }

        for (Object json : soldInstruments) {
            JSONObject instrumentJson = (JSONObject) json;
            addSoldInstrument(store, instrumentJson);
        }

        return store;
    }

    /*
     * MODIFIES: store
     * EFFECTS: parses an available instrument from JSON object and adds it to store
     */
    private void addAvailableInstrument(Store store, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String type = jsonObject.getString("type");
        double price = jsonObject.getDouble("price");
        boolean isDiscounted = jsonObject.getBoolean("isDiscounted");

        Instrument instrument = new Instrument(name, type, price);
        instrument.setDiscounted(isDiscounted);
        store.addInstrument(instrument);
    }

    /*
     * MODIFIES: store
     * EFFECTS: parses a sold instrument from JSON object and adds it directly to
     * sold instruments
     */
    private void addSoldInstrument(Store store, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String type = jsonObject.getString("type");
        double price = jsonObject.getDouble("price");
        boolean isDiscounted = jsonObject.getBoolean("isDiscounted");

        Instrument instrument = new Instrument(name, type, price);
        instrument.setDiscounted(isDiscounted);
        instrument.setSold(true);
        store.addSoldInstrument(instrument);
    }
}