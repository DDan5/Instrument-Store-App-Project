package persistence;

import org.json.JSONObject;

// Represents an interface to return a JSON object
public interface Writable {

    /*
     * EFFECTS: returns this as JSON object
     */
    JSONObject toJson();

}
