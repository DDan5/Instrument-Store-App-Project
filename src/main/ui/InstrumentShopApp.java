package ui;

import model.Instrument;
import model.Store;

import java.util.List;
import java.util.Scanner;


//Console-based user interface for the Musical Instrument Store application.

public class InstrumentShopApp {
    private Store store;
    private Scanner input;

    /*
     * EFFECTS: creates a new store instance and initializes the scanner
     */
    public InstrumentShopApp() {
        // TODO: Implement constructor
    }

    /*
     * EFFECTS displays menu and processes user input until exit is chosen
     */
    public void run() {
        // TODO: Implement main application loop
    }

    /*
     * EFFECTS: prints menu to console
     */
    private void displayMenu() {
        // TODO: Implement menu display
    }

    /*
     * EFFECTS: reads integer input and validates range
     */
    private int getMenuChoice() {
        // TODO: Implement menu choice input
        return 0;
    }

    /*
     * REQUIRES: choice between 0-6
     * EFFECTS: calls appropriate handler method based on choice
     */
    private boolean processMenuChoice(int choice) {
        // TODO: Implement choice processing
        return false;
    }

    /*
     * MODIFIES: this
     * EFFECTS prompts user for instrument details and adds to store
     */
    private void handleAddInstrument() {
        // TODO: Implement add instrument UI
    }

    /*
     * EFFECTS: prompts user until valid double is entered
     */
    private double getValidPrice() {
        // TODO: Implement price validation
        return 0.0;
    }

    /*
     * EFFECTS: displays list of available instruments
     */
    private void handleViewInstruments() {
        // TODO: Implement view instruments UI
    }

    /*
     * MODIFIES: this
     * EFFECTS: prompts for instrument name and discount percentage, applies discount
     */
    private void handleApplyDiscount() {
        // TODO: Implement apply discount UI
    }

    /*
     * EFFECTS: prompts user until valid double is entered
     */
    private double getValidDiscount() {
        // TODO: Implement discount validation
        return 0.0;
    }

    /*
     * MODIFIES: this
     * EFFECTS: removes instrument from available list and adds to sold list
     */
    private void handleSellInstrument() {
        // TODO: Implement sell instrument UI
    }

    /*
     * EFFECTS: displays list of sold instruments
     */
    private void handleViewSoldInstruments() {
        // TODO: Implement view sold instruments UI
    }

    /*
     * EFFECTS: displays counts of available and sold instruments
     */
    private void handleViewStatistics() {
        // TODO: Implement view statistics UI
    }
}