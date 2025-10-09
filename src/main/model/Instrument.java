package model;

// A class representing a musical instrument in the store
public class Instrument {
    private String name; // instrument name
    private String type; // guitar, piano, bass, etc.
    private double price; // insturment price
    private boolean isDiscounted; // check if the instrument is discounted
    private boolean isSold; //check if the instrument is sold

    /*
     * EFFECTS: Creates a new Instrument with given name, price, and
     * default status values
     */
    public Instrument(String name, String type, double price) {
        // TODO: Implement constructor
    }

    public String getName() {
        return null; //stub
    }

    public String getType() {
        return null; //stub
    }

    public double getPrice() {
        return 0.0; //stub
    }

    public boolean isDiscounted() {
        return false; //stub
    }

    public boolean isSold() {
        return false; //stub
    }

    public void setDiscounted(boolean discounted) {
        // TODO: Implement setter
    }

    public void setSold(boolean sold) {
        // TODO: Implement setter
    }

    /*
     * REQUIRES: 0 < discountPercentage <= 100
     * MODIFIES: this
     * EFFECTS: reduces the price by discountPercentage and sets isDIscounted to
     * true
     */
    public void applyDiscount(double discountPercentage) {
        // TODO: Implement discount application
    }

     /*
     * EFFECTS: returns a string containing all the details of the instrument
     */
    @Override 
    public String toString() {
        // TODO: Implement toString
        return null;
    }

    /*
     * EFFECTS: returns true if the other Instrument has the same name and type
     */
    @Override
    public boolean equals(Object obj) {
        // TODO: Implement equals
        return false;
}