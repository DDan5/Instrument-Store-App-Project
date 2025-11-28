package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import model.event.Event;
import model.event.EventLog;

// A musical instrument store that manages collections of available 
// and sold instruments
public class Store {
    private List<Instrument> instruments;
    private List<Instrument> soldInstruments;

    /*
     * EFFECTS: creates a new Store with empty instrument lists
     * MODIFIES: this
     */
    public Store() {
        instruments = new ArrayList<Instrument>();
        soldInstruments = new ArrayList<Instrument>();
    }

    /*
     * REQUIRES: instrument != null && !instrument.isSold()
     * MODIFIES: this
     * EFFECTS: adds the instrument to the available instruments list if not already
     * present
     */
    public void addInstrument(Instrument instrument) {
        if (instrument == null) {
            return;
        }
        if (instrument.isSold()) {
            return;
        }

        boolean alreadyExists = false;
        for (Instrument existingInstrument : instruments) {
            if (existingInstrument.equals(instrument)) {
                alreadyExists = true;
                break;
            }
        }

        if (!alreadyExists) {
            instruments.add(instrument);
            EventLog.getInstance().logEvent(new Event("Instrument added to store: " + instrument.getName()));
        }
    }

    /*
     * REQUIRES: instrumentName != null && !instrumentName.isEmpty()
     * MODIFIES: this
     * EFFECTS removes instrument from available list and adds to sold list if found
     */
    public boolean removeInstrument(String instrumentName) {
        if (instrumentName == null || instrumentName.isEmpty()) {
            return false;
        }
        
        Instrument instrumentToRemove = null;
        for (Instrument instrument : instruments) {
            if (instrument.getName().equalsIgnoreCase(instrumentName)) {
                if (!instrument.isSold()) {
                    instrumentToRemove = instrument;
                    break;
                }
            }
        }

        if (instrumentToRemove != null) {
            instruments.remove(instrumentToRemove);
            instrumentToRemove.setSold(true);
            soldInstruments.add(instrumentToRemove);
            EventLog.getInstance().logEvent(new Event("Instrument sold: " + instrumentToRemove.getName()));
            return true;
        } else {
            return false;
        }
    }

    /*
     * REQUIRES: instrumentName != null && !instrumentName.isEmpty() &&
     * discountPercentage > 0
     * MODIFIES: this
     * EFFECTS: applies discount to the instrument if found and not sold
     */
    public boolean applyDiscount(String instrumentName, double discountPercentage) {
        if (instrumentName == null) {
            return false;
        }
        if (instrumentName.isEmpty()) {
            return false;
        }
        if (discountPercentage <= 0) {
            return false;
        }

        for (Instrument instrument : instruments) {
            if (instrument.getName().equalsIgnoreCase(instrumentName)) {
                if (!instrument.isSold()) {
                    instrument.applyDiscount(discountPercentage);
                    EventLog.getInstance().logEvent(new Event("Discount applied to "
                            +
                            instrumentName + ": " + discountPercentage + "%"));
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * EFFECTS: returns a list of all instruments that are not sold
     */
    public List<Instrument> getAvailableInstruments() {
        List<Instrument> availableInstruments = new ArrayList<Instrument>();
        for (Instrument instrument : instruments) {
            if (!instrument.isSold()) {
                availableInstruments.add(instrument);
            }
        }
        return availableInstruments;
    }

    /*
     * EFFECTS: returns a list of all sold instruments
     */
    public List<Instrument> getSoldInstruments() {
        List<Instrument> soldInstrumentsCopy = new ArrayList<Instrument>();
        for (Instrument instrument : soldInstruments) {
            soldInstrumentsCopy.add(instrument);
        }
        return soldInstrumentsCopy;
    }

    /*
     * EFFECTS: returns a combined list of all instruments
     */
    public List<Instrument> getAllInstruments() {
        List<Instrument> allInstruments = new ArrayList<Instrument>();
        for (Instrument instrument : instruments) {
            allInstruments.add(instrument);
        }
        for (Instrument instrument : soldInstruments) {
            allInstruments.add(instrument);
        }
        return allInstruments;
    }

    /*
     * REQUIRES: instrumentName != null
     * EFFECTS: returns the instrument if found, null otherwise
     */
    public Instrument findInstrument(String instrumentName) {
        if (instrumentName == null) {
            return null;
        }

        for (Instrument instrument : instruments) {
            if (instrument.getName().equalsIgnoreCase(instrumentName)) {
                if (!instrument.isSold()) {
                    return instrument;
                }
            }
        }
        return null;
    }

    /**
     * EFFECTS: returns the number of available instruments
     */
    public int getAvailableInstrumentCount() {
        int count = 0;
        for (Instrument instrument : instruments) {
            if (!instrument.isSold()) {
                count++;
            }
        }
        return count;
    }

    /**
     * EFFECTS: returns the number of sold instruments
     */
    public int getSoldInstrumentCount() {
        return soldInstruments.size();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a pre-sold instrument directly to the sold instruments list
     * and marks the instrument as sold
     */
    public void addSoldInstrument(Instrument instrument) {
        instrument.setSold(true);
        soldInstruments.add(instrument);
    }

    /*
     * EFFECTS: returns things in this store as a JSON array
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray availableArray = new JSONArray();
        JSONArray soldArray = new JSONArray();

        for (Instrument instrument : instruments) {
            if (!instrument.isSold()) {
                availableArray.put(instrumentToJson(instrument));
            }
        }

        for (Instrument instrument : soldInstruments) {
            soldArray.put(instrumentToJson(instrument));
        }

        json.put("availableInstruments", availableArray);
        json.put("soldInstruments", soldArray);
        return json;
    }

    // Helper method for Store class
    private JSONObject instrumentToJson(Instrument instrument) {
        JSONObject json = new JSONObject();
        json.put("name", instrument.getName());
        json.put("type", instrument.getType());
        json.put("price", instrument.getPrice());
        json.put("isDiscounted", instrument.isDiscounted());
        return json;
    }
}