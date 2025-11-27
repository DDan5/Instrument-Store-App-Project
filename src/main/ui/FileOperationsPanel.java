package ui;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.*;
import model.Store;
import persistence.JsonReader;
import persistence.JsonWriter;

// A panel for file operations (save/load store data)

public class FileOperationsPanel extends JPanel {
    private final Store store;
    private final JsonReader jsonReader;
    private final JsonWriter jsonWriter;
    private static final String DATA_FILE = "./data/instrumentStore.json";

    /*
     * EFFECTS: initializes the file operations panel
     * MODIFIES: this
     */
    public FileOperationsPanel(Store store, JsonReader jsonReader, JsonWriter jsonWriter) {
        this.store = store;
        this.jsonReader = jsonReader;
        this.jsonWriter = jsonWriter;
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

        JLabel resultLabel = new JLabel();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(resultLabel, gbc);

        JButton loadButton = new JButton("Load Store from File");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        loadButton.addActionListener(e -> handleLoadStore(resultLabel));
        add(loadButton, gbc);

        JButton saveButton = new JButton("Save Store to File");
        gbc.gridx = 1;
        gbc.gridy = 1;
        saveButton.addActionListener(e -> handleSaveStore(resultLabel));
        add(saveButton, gbc);
    }

    /*
     * MODIFIES: this, resultLabel
     * EFFECTS: loads store from file and displays result
     */
    private void handleLoadStore(JLabel resultLabel) {
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        int confirm = showLoadConfirmDialog(parentFrame);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                loadStoreFromFile(resultLabel);
            } catch (IOException e) {
                showError(resultLabel, "Error loading from file: " + e.getMessage());
            }
        }
    }

    /*
     * REQUIRES: parentFrame != null
     * EFFECTS: displays a confirmation dialog and returns the user's choice
     */
    private int showLoadConfirmDialog(JFrame parentFrame) {
        return JOptionPane.showConfirmDialog(parentFrame,
                "Warning: This will replace your current store data.\n"
                        +
                        "Are you sure you want to load from file?",
                "Load Store",
                JOptionPane.YES_NO_OPTION);
    }

    /*
     * REQUIRES: resultLabel != null
     * MODIFIES: store, resultLabel
     * EFFECTS: loads store from file, clears existing data, and displays success
     * message
     * THROWS: IOException if file cannot be read
     */
    private void loadStoreFromFile(JLabel resultLabel) throws IOException {
        Store loadedStore = jsonReader.read();
        store.getAvailableInstruments().clear();
        store.getSoldInstruments().clear();
        for (var instrument : loadedStore.getAvailableInstruments()) {
            store.addInstrument(instrument);
        }
        for (var instrument : loadedStore.getSoldInstruments()) {
            store.addSoldInstrument(instrument);
        }
        showSuccess(resultLabel, "Successfully loaded store from " + DATA_FILE);
    }

    /*
     * MODIFIES: this, resultLabel
     * EFFECTS: saves store to file and displays result
     */
    private void handleSaveStore(JLabel resultLabel) {
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        int confirm = showSaveConfirmDialog(parentFrame);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                saveStoreToFile(resultLabel);
            } catch (FileNotFoundException e) {
                showError(resultLabel, "Error saving to file: " + e.getMessage());
            }
        }
    }

    /*
     * REQUIRES: parentFrame != null
     * EFFECTS: displays a confirmation dialog and returns the user's choice
     */
    private int showSaveConfirmDialog(JFrame parentFrame) {
        return JOptionPane.showConfirmDialog(parentFrame,
                "Are you sure you want to save to file?",
                "Save Store",
                JOptionPane.YES_NO_OPTION);
    }

    /*
     * REQUIRES: resultLabel != null
     * MODIFIES: resultLabel
     * EFFECTS: saves store to file and displays success message
     * THROWS: FileNotFoundException if file cannot be created
     */
    private void saveStoreToFile(JLabel resultLabel) throws FileNotFoundException {
        jsonWriter.open();
        jsonWriter.write(store);
        jsonWriter.close();
        showSuccess(resultLabel, "Successfully saved store to " + DATA_FILE);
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
