package model;

// A class representing a musical instrument in the store
public class Instrument {
    private String name; // instrument name
    private String type; // guitar, piano, bass, etc.
    private double price; // insturment price
    private boolean isDiscounted; // check if the instrument is discounted
    private boolean isSold; //check if the instrument is sold

    /*
     * EFFECTS: creates a new Instrument with given name, price, and
     * default status values
     * MODIFIES: this
     */
    public Instrument(String name, String type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.isDiscounted = false;
        this.isSold = false;
    }

    public String getName() {
        return name; 
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isDiscounted() {
        return isDiscounted;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setDiscounted(boolean discounted) {
        isDiscounted = discounted;
    }

    public void setSold(boolean sold) {
        isSold = sold;
    }

    /*
     * REQUIRES: 0 < discountPercentage <= 100
     * MODIFIES: this
     * EFFECTS: reduces the price by discountPercentage and sets isDIscounted to
     * true
     */
    public void applyDiscount(double discountPercentage) {
        if (discountPercentage > 0 && discountPercentage <= 100 && !isSold()) {
            double discountAmount = price * (discountPercentage / 100);
            price -= discountAmount;
            isDiscounted = true;
        }
    }

     /*
     * EFFECTS: returns a string containing all the details of the instrument
     */
    @Override 
    public String toString() {
        String status = isSold() ? "SOLD" : "Available";
        String discount = isDiscounted() ? " (DISCOUNTED)" : "";
        return String.format("%s - %s - $%.2f - %s%s", name, type, price, status,
        discount);
    }

    /*
     * EFFECTS: returns true if the other Instrument has the same name and type
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true; 
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false; 
        }
        Instrument that = (Instrument) obj;
        return name.equals(that.name) && type.equals(that.type);
    }
}