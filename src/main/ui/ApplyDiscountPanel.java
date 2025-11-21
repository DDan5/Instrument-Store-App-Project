package ui;

import model.Store;

import javax.swing.*;
import java.awt.*;

// A panel for applying discounts to instruments

public class ApplyDiscountPanel extends JPanel {
    private final Store store;

    /*
     * EFFECTS: initializes the apply discount panel
     * MODIFIES: this
     */
    public ApplyDiscountPanel(Store store) {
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
        JTextField discountField = new JTextField(20);
        JLabel resultLabel = new JLabel();

        addLabeledField(gbc, 0, "Instrument Name:", nameField);
        addLabeledField(gbc, 1, "Discount Percentage (1-100):", discountField);
        addResultLabel(gbc, 2, resultLabel);
        addApplyButton(gbc, 3, nameField, discountField, resultLabel);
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
     * REQUIRES: gbc != null && nameField != null && discountField != null &&
     * resultLabel != null
     * MODIFIES: this, gbc
     * EFFECTS: adds an apply button spanning two columns at the specified row
     */
    private void addApplyButton(GridBagConstraints gbc, int row, JTextField nameField,
            JTextField discountField, JLabel resultLabel) {
        JButton applyButton = new JButton("Apply Discount");
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        applyButton.addActionListener(e -> handleApplyDiscount(nameField, discountField, resultLabel));
        add(applyButton, gbc);
    }

    /*
     * REQUIRES: nameField != null && discountField != null
     * MODIFIES: this, resultLabel
     * EFFECTS: applies discount to an instrument and displays result
     */
    private void handleApplyDiscount(JTextField nameField, JTextField discountField,
            JLabel resultLabel) {
        String name = nameField.getText().trim();
        String discountStr = discountField.getText().trim();

        if (!validateInputs(name, discountStr, resultLabel)) {
            return;
        }

        try {
            double discount = Double.parseDouble(discountStr);
            if (!validateDiscountRange(discount, resultLabel)) {
                return;
            }
            applyDiscountToInstrument(name, discount, nameField, discountField, resultLabel);
        } catch (NumberFormatException ex) {
            showError(resultLabel, "Error: Invalid discount format.");
        }
    }

    /*
     * REQUIRES: name != null && discount != null && resultLabel != null
     * MODIFIES: resultLabel
     * EFFECTS: returns true if all inputs are non-empty, false otherwise; displays
     * error if validation fails
     */
    private boolean validateInputs(String name, String discount, JLabel resultLabel) {
        if (name.isEmpty() || discount.isEmpty()) {
            showError(resultLabel, "Error: All fields must be filled.");
            return false;
        }
        return true;
    }

    /*
     * REQUIRES: resultLabel != null
     * MODIFIES: resultLabel
     * EFFECTS: returns true if discount is between 1 and 100, false otherwise;
     * displays error if validation fails
     */
    private boolean validateDiscountRange(double discount, JLabel resultLabel) {
        if (discount <= 0 || discount > 100) {
            showError(resultLabel, "Error: Discount must be between 1 and 100.");
            return false;
        }
        return true;
    }

    /*
     * REQUIRES: name != null && nameField != null && discountField != null &&
     * resultLabel != null
     * MODIFIES: store, nameField, discountField, resultLabel
     * EFFECTS: applies discount to instrument in store, clears input fields,
     * displays result message
     */
    private void applyDiscountToInstrument(String name, double discount, JTextField nameField,
            JTextField discountField, JLabel resultLabel) {
        boolean success = store.applyDiscount(name, discount);
        if (success) {
            showSuccess(resultLabel, "Successfully applied " + discount + "% discount to " + name);
            nameField.setText("");
            discountField.setText("");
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
