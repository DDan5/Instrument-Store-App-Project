package ui;

import model.Instrument;
import model.Store;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

//Console-based user interface for the Musical Instrument Store application.

public class InstrumentShopApp {
    private Store store;
    private Scanner input;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;
    private static final String DATA_FILE = "./data/instrumentStore.json";

    /*
     * EFFECTS: creates a new store instance, initializes the scanner and persistence objects
     */
    public InstrumentShopApp() {
        store = new Store();
        input = new Scanner(System.in);
        jsonReader = new JsonReader(DATA_FILE);
        jsonWriter = new JsonWriter(DATA_FILE);
    }

    /*
     * EFFECTS: displays menu and processes user input until exit is chosen
     */
    public void run() {
        System.out.println("=== Welcome to the Musical Instrument Store ===");
        
        boolean continueRunning = true;
        while (continueRunning) {
            displayMenu();
            int choice = getMenuChoice();
            continueRunning = processMenuChoice(choice);
        }
        
        System.out.println("Thank you for using the Musical Instrument Store!");
        input.close();
    }

    /*
     * EFFECTS: prints menu to console
     */
    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add a new instrument");
        System.out.println("2. View all available instruments");
        System.out.println("3. Apply discount to an instrument");
        System.out.println("4. Sell an instrument");
        System.out.println("5. View sold instruments");
        System.out.println("6. View store statistics");
        System.out.println("7. Load store from file");
        System.out.println("8. Save store to file");
        System.out.println("0. Exit");
        System.out.print("Please enter your choice (0-8): ");
    }

    /*
     * EFFECTS: reads integer input and validates range
     */
    private int getMenuChoice() {
        while (true) {
            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine(); 
                if (choice >= 0 && choice <= 8) {
                    return choice;
                } else {
                    System.out.print("Invalid choice. Please enter a number between 0 and 8: ");
                }
            } else {
                System.out.print("Invalid input. Please enter a number (0-8): ");
                input.next(); 
            }
        }
    }

    /*
     * REQUIRES: choice between 0-8
     * EFFECTS: calls appropriate handler method based on choice
     */
    private boolean processMenuChoice(int choice) {
        if (choice == 1) {
            handleAddInstrument();
        } else if (choice == 2) {
            handleViewInstruments();
        } else if (choice == 3) {
            handleApplyDiscount();
        } else if (choice == 4) {
            handleSellInstrument();
        } else if (choice == 5) {
            handleViewSoldInstruments();
        } else if (choice == 6) {
            handleViewStatistics();
        } else if (choice == 7) {
            handleLoadStore();
        } else if (choice == 8) {
            handleSaveStore();
        } else if (choice == 0) {
            return false;
        } else {
            System.out.println("Invalid choice. Please select a number between 0 and 8.");
        }
        return true;
    }

    /*
     * MODIFIES: this
     * EFFECTS: loads store data from file if user chooses to do so
     */
    private void handleLoadStore() {
        System.out.println("\n--- Load Store from File ---");
        System.out.println("Warning: This will replace your current store data.");
        System.out.print("Are you sure you want to load from file? (y/n): ");
        
        String confirmation = input.nextLine().trim().toLowerCase();
        if (confirmation.equals("y") || confirmation.equals("yes")) {
            try {
                Store loadedStore = jsonReader.read();
                store = loadedStore;
                System.out.println("Successfully loaded store data from " + DATA_FILE);
            } catch (IOException e) {
                System.out.println("Unable to load from file: " + DATA_FILE);
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Load operation cancelled.");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: saves store data to file if user chooses to do so
     */
    private void handleSaveStore() {
        System.out.println("\n--- Save Store to File ---");
        System.out.print("Are you sure you want to save to file? (y/n): ");
        
        String confirmation = input.nextLine().trim().toLowerCase();
        if (confirmation.equals("y") || confirmation.equals("yes")) {
            try {
                jsonWriter.open();
                jsonWriter.write(store);
                jsonWriter.close();
                System.out.println("Successfully saved store data to " + DATA_FILE);
            } catch (FileNotFoundException e) {
                System.out.println("Unable to save to file: " + DATA_FILE);
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Save operation cancelled.");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS prompts user for instrument details and adds to store
     */
    private void handleAddInstrument() {
        System.out.println("\n--- Add New Instrument ---");
        
        System.out.print("Enter instrument name: ");
        String name = input.nextLine();
        
        if (name.isEmpty()) {
            System.out.println("Error: Instrument name cannot be empty.");
            return;
        }

        System.out.print("Enter instrument type (e.g., Guitar, Piano, Drums): ");
        String type = input.nextLine();
        
        if (type.isEmpty()) {
            System.out.println("Error: Instrument type cannot be empty.");
            return;
        }

        System.out.print("Enter instrument price: ");
        double price = getValidPrice();
        
        if (price < 0) {
            System.out.println("Error: Price cannot be negative.");
            return;
        }

        Instrument newInstrument = new Instrument(name, type, price);
        store.addInstrument(newInstrument);
        System.out.println("Successfully added instrument: " + newInstrument.getName());
    }

    /*
     * EFFECTS: prompts user until valid double is entered
     */
    private double getValidPrice() {
        while (true) {
            if (input.hasNextDouble()) {
                double price = input.nextDouble();
                input.nextLine(); // Clear the newline character
                return price;
            } else {
                System.out.print("Invalid price. Please enter a valid number: ");
                input.next(); // Clear invalid input
            }
        }
    }

    /*
     * EFFECTS: displays list of available instruments
     */
    private void handleViewInstruments() {
        System.out.println("\n--- Available Instruments ---");
        List<Instrument> availableInstruments = store.getAvailableInstruments();
        
        if (availableInstruments.isEmpty()) {
            System.out.println("No instruments available in the store.");
        } else {
            System.out.println("Available instruments (" + availableInstruments.size() + "):");
            for (int i = 0; i < availableInstruments.size(); i++) {
                Instrument instrument = availableInstruments.get(i);
                System.out.println((i + 1) + ". " + instrument);
            }
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: prompts for instrument name and discount percentage, applies discount
     */
    private void handleApplyDiscount() {
        System.out.println("\n--- Apply Discount ---");
        
        System.out.print("Enter instrument name: ");
        String name = input.nextLine();
        
        if (name.isEmpty()) {
            System.out.println("Error: Instrument name cannot be empty.");
            return;
        }

        System.out.print("Enter discount percentage (1-100): ");
        double discount = getValidDiscount();
        
        if (discount <= 0 || discount > 100) {
            System.out.println("Error: Discount must be between 1 and 100 percent.");
            return;
        }

        boolean success = store.applyDiscount(name, discount);
        if (success) {
            System.out.println("Successfully applied " + discount + "% discount to " + name);
        } else {
            System.out.println("Error: Could not apply discount. Instrument '" + name + "' not found or already sold.");
        }
    }
       

    /*
     * EFFECTS: prompts user until valid double is entered
     */
    private double getValidDiscount() {
        while (true) {
            if (input.hasNextDouble()) {
                double discount = input.nextDouble();
                input.nextLine(); 
                return discount;
            } else {
                System.out.print("Invalid discount. Please enter a valid number: ");
                input.next(); 
            }
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: removes instrument from available list and adds to sold list
     */
    private void handleSellInstrument() {
        System.out.println("\n--- Sell Instrument ---");
        
        System.out.print("Enter instrument name to sell: ");
        String name = input.nextLine();
        
        if (name.isEmpty()) {
            System.out.println("Error: Instrument name cannot be empty.");
            return;
        }

        boolean success = store.removeInstrument(name);
        if (success) {
            System.out.println("Successfully sold instrument: " + name);
        } else {
            System.out.println("Error: Could not sell instrument '" 
                    + name + "'. Instrument not found or already sold.");
        }
    }

    /*
     * EFFECTS: displays list of sold instruments
     */
    private void handleViewSoldInstruments() {
        System.out.println("\n--- Sold Instruments ---");
        List<Instrument> soldInstruments = store.getSoldInstruments();
        
        if (soldInstruments.isEmpty()) {
            System.out.println("No instruments have been sold yet.");
        } else {
            System.out.println("Sold instruments (" + soldInstruments.size() + "):");
            for (int i = 0; i < soldInstruments.size(); i++) {
                Instrument instrument = soldInstruments.get(i);
                System.out.println((i + 1) + ". " + instrument);
            }
        }
    }

    /*
     * EFFECTS: displays counts of available and sold instruments
     */
    private void handleViewStatistics() {
        System.out.println("\n--- Store Statistics ---");
        int availableCount = store.getAvailableInstrumentCount();
        int soldCount = store.getSoldInstrumentCount();
        int totalCount = availableCount + soldCount;
        
        System.out.println("Available instruments: " + availableCount);
        System.out.println("Sold instruments: " + soldCount);
        System.out.println("Total instruments: " + totalCount);
        
        if (totalCount > 0) {
            double soldPercentage = (double) soldCount / totalCount * 100;
            System.out.println("Sales rate: " + String.format("%.1f", soldPercentage) + "%");
        }
    }
}