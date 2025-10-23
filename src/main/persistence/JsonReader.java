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
        return null;
    }

    /*
     * EFFECTS: reads source file as string and returns it
     */
    private String readFile(String source) throws IOException {
        return "";
    }

    /*
     * EFFECTS: parses instrument store from JSON object and returns it
     */
    private Store parseStore(JSONObject jsonObject) {
        return null;
    }

    /*
     * MODIFIES: store
     * EFFECTS: parses an instrument from JSON object and adds it to store
     */
    private void addInstrument(Store store, JSONObject jsonObject, boolean isSold) {
        // stub implementation
    }
}