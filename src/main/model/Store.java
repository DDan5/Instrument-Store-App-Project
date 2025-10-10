package model;

import java.util.List;

// A musical instrument store that manages collections of available 
// and sold instruments
public class Store {
    private List<Instrument> instruments;
    private List<Instrument> soldInstruments;

    /*
     * EFFECTS: creates a new Store with empty instrument lists
     */
    public Store() {
        // TODO: Implement constructor
    }

    /*
     * REQUIRES: instrument != null && !instrument.isSold()
     * MODIFIES: this
     * EFFECTS: adds the instrument to the available instruments list if not already present
     */
    public void addInstrument(Instrument instrument) {
        // TODO: Implement add instrument
    }

    /*
     * REQUIRES: instrumentName != null && !instrumentName.isEmpty()
     * MODIFIES: this
     * EFFECTS removes instrument from available list and adds to sold list if found
     */
    public boolean removeInstrument(String instrumentName) {
        // TODO: Implement remove instrument
        return false;
    }

    /*
     * REQUIRES: instrumentName != null && !instrumentName.isEmpty() && discountPercentage > 0
     * MODIFIES: this
     * EFFECTS: applies discount to the instrument if found and not sold
     */
    public boolean applyDiscount(String instrumentName, double discountPercentage) {
        // TODO: Implement apply discount
        return false;
    }

    /*
     * EFFECTS: returns a list of all instruments that are not sold
     */
    public List<Instrument> getAvailableInstruments() {
        // TODO: Implement get available instruments
        return null;
    }

    /*
     * EFFECTS: returns a list of all sold instruments
     */
    public List<Instrument> getSoldInstruments() {
        // TODO: Implement get sold instruments
        return null;
    }

    /*
     * EFFECTS: returns a combined list of all instruments
     */
    public List<Instrument> getAllInstruments() {
        // TODO: Implement get all instruments
        return null;
    }

    /*
     * REQUIRES: instrumentName != null
     * EFFECTS: returns the instrument if found, null otherwise
     */
    public Instrument findInstrument(String instrumentName) {
        // TODO: Implement find instrument
        return null;
    }

    /**
     * EFFECTS: returns the number of available instruments
     */
    public int getAvailableInstrumentCount() {
        // TODO: Implement get available count
        return 0;
    }

    /**
     * EFFECTS: returns the number of sold instruments
     */
    public int getSoldInstrumentCount() {
        // TODO: Implement get sold count
        return 0;
    }
}
