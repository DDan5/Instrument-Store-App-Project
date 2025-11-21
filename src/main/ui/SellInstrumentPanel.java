package ui;

import model.Store;

import javax.swing.*;
import java.awt.*;

//A panel for selling instruments from the store

public class SellInstrumentPanel extends JPanel {
    private final Store store;

    /*
     * EFFECTS: initializes the sell instrument panel
     * MODIFIES: this
     */
    public SellInstrumentPanel(Store store) {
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
        JLabel resultLabel = new JLabel();

        addLabeledField(gbc, 0, "Instrument Name:", nameField);
        addResultLabel(gbc, 1, resultLabel);
        addSellButton(gbc, 2, nameField, resultLabel);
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
     * REQUIRES: gbc != null && nameField != null && resultLabel != null
     * MODIFIES: this, gbc
     * EFFECTS: adds a sell button spanning two columns at the specified row
     */
    private void addSellButton(GridBagConstraints gbc, int row, JTextField nameField, JLabel resultLabel) {
        JButton sellButton = new JButton("Sell Instrument");
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        sellButton.addActionListener(e -> handleSellInstrument(nameField, resultLabel));
        add(sellButton, gbc);
    }

    /*
     * REQUIRES: nameField != null
     * MODIFIES: this, resultLabel
     * EFFECTS: sells an instrument and displays result
     */
    private void handleSellInstrument(JTextField nameField, JLabel resultLabel) {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            showError(resultLabel, "Error: Instrument name cannot be empty.");
            return;
        }

        boolean success = store.removeInstrument(name);
        if (success) {
            showSuccess(resultLabel, "Successfully sold: " + name);
            nameField.setText("");
        } else {
            showError(resultLabel, "Error: Instrument not found or already sold.");
        }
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
