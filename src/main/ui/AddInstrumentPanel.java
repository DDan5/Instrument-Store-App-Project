package ui;

import model.Instrument;
import model.Store;

import javax.swing.*;
import java.awt.*;

// A panel for adding instruments to the store

public class AddInstrumentPanel extends JPanel {
    private final Store store;

    /*
     * EFFECTS: initializes the add instrument panel
     * MODIFIES: this
     */
    public AddInstrumentPanel(Store store) {
        this.store = store;
        setLayout(new GridBagLayout());
        initializeComponents();
    }

    /*
     * EFFECTS: initializes and adds all components to the panel
     * MODIFIES: this
     */
    private void initializeComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameField = new JTextField(20);
        JTextField typeField = new JTextField(20);
        JTextField priceField = new JTextField(20);
        JLabel resultLabel = new JLabel();

        addLabeledField(gbc, 0, "Instrument Name:", nameField);
        addLabeledField(gbc, 1, "Instrument Type:", typeField);
        addLabeledField(gbc, 2, "Price ($):", priceField);
        addResultLabel(gbc, 3, resultLabel);
        addAddButton(gbc, 4, nameField, typeField, priceField, resultLabel);
    }

    /*
     * REQUIRES: gbc != null && label != null && field != null
     * MODIFIES: this, gbc
     * EFFECTS: adds a labeled field to the panel at the specified row
     */
    private void addLabeledField(GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel(label), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }

    /*
     * REQUIRES: gbc != null && resultLabel != null
     * MODIFIES: this, gbc
     * EFFECTS: adds a result label spanning two columns at the specified row
     */
    private void addResultLabel(GridBagConstraints gbc, int row, JLabel resultLabel) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        add(resultLabel, gbc);
    }

    /*
     * REQUIRES: gbc != null && nameField != null && typeField != null && priceField
     * != null && resultLabel != null
     * MODIFIES: this, gbc
     * EFFECTS: adds an add button spanning two columns at the specified row
     */
    private void addAddButton(GridBagConstraints gbc, int row, JTextField nameField,
            JTextField typeField, JTextField priceField, JLabel resultLabel) {
        JButton addButton = new JButton("Add Instrument");
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        addButton.addActionListener(e -> handleAddInstrument(nameField, typeField, priceField, resultLabel));
        add(addButton, gbc);
    }

    /*
     * REQUIRES: nameField != null && typeField != null && priceField != null
     * MODIFIES: this, resultLabel
     * EFFECTS: adds an instrument to the store and displays result
     */
    private void handleAddInstrument(JTextField nameField, JTextField typeField,
            JTextField priceField, JLabel resultLabel) {
        String name = nameField.getText().trim();
        String type = typeField.getText().trim();
        String priceStr = priceField.getText().trim();

        if (!validateInputs(name, type, priceStr, resultLabel)) {
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            if (price < 0) {
                showError(resultLabel, "Error: Price cannot be negative.");
                return;
            }
            addInstrumentToStore(name, type, price, nameField, typeField, priceField, resultLabel);
        } catch (NumberFormatException ex) {
            showError(resultLabel, "Error: Invalid price format.");
        }
    }

    /*
     * REQUIRES: name != null && type != null && price != null && resultLabel !=
     * null
     * MODIFIES: resultLabel
     * EFFECTS: returns true if all inputs are non-empty, false otherwise; displays
     * error if validation fails
     */
    private boolean validateInputs(String name, String type, String price, JLabel resultLabel) {
        if (name.isEmpty() || type.isEmpty() || price.isEmpty()) {
            showError(resultLabel, "Error: All fields must be filled.");
            return false;
        }
        return true;
    }

    /*
     * REQUIRES: name != null && type != null && nameField != null
     * && typeField != null && priceField != null && resultLabel != null
     * MODIFIES: store, nameField, typeField, priceField, resultLabel
     * EFFECTS: creates an instrument and adds it to the store, clears input fields,
     * displays success message
     */
    private void addInstrumentToStore(String name, String type, double price,
            JTextField nameField, JTextField typeField,
            JTextField priceField, JLabel resultLabel) {
        Instrument instrument = new Instrument(name, type, price);
        store.addInstrument(instrument);
        showSuccess(resultLabel, "Successfully added: " + name);
        nameField.setText("");
        typeField.setText("");
        priceField.setText("");
    }

    /*
     * REQUIRES: label != null && message != null
     * MODIFIES: label
     * EFFECTS: displays error message in red on the label
     */
    private void showError(JLabel label, String message) {
        label.setText(message);
        label.setForeground(Color.RED);
    }

    /*
     * REQUIRES: label != null && message != null
     * MODIFIES: label
     * EFFECTS: displays success message in green on the label
     */
    private void showSuccess(JLabel label, String message) {
        label.setText(message);
        label.setForeground(new Color(0, 128, 0));
    }
}
