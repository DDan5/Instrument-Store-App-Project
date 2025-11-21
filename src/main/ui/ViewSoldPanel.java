package ui;

import model.Instrument;
import model.Store;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// A panel for viewing sold instruments in the store

public class ViewSoldPanel extends JPanel {
    private final Store store;
    private JTable table;

    /*
     * EFFECTS: initializes the view sold panel
     * MODIFIES: this
     */
    public ViewSoldPanel(Store store) {
        this.store = store;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initializeComponents();
    }

    /*
     * EFFECTS: initializes and adds all components to the panel
     * MODIFIES: this
     */
    private void initializeComponents() {
        add(createTitleLabel(), BorderLayout.NORTH);
        table = new JTable();
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
        updateTable();
    }

    /*
     * EFFECTS: creates and returns a formatted title label for sold instruments
     */
    private JLabel createTitleLabel() {
        JLabel titleLabel = new JLabel("Sold Instruments");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        return titleLabel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates and returns a bottom panel with a refresh button
     */
    private JPanel createBottomPanel() {
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> updateTable());
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        return bottomPanel;
    }

    /*
     * MODIFIES: table
     * EFFECTS: updates the table with sold instruments from the store
     */
    private void updateTable() {
        List<Instrument> sold = store.getSoldInstruments();
        String[] columnNames = {"Name", "Type", "Price", "Discounted"};
        Object[][] data = populateTableData(sold);
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        table.setModel(model);
    }

    /*
     * REQUIRES: instruments != null
     * EFFECTS: returns a 2D array of instrument data for table display
     */
    private Object[][] populateTableData(List<Instrument> instruments) {
        Object[][] data = new Object[instruments.size()][4];
        for (int i = 0; i < instruments.size(); i++) {
            Instrument instrument = instruments.get(i);
            data[i][0] = instrument.getName();
            data[i][1] = instrument.getType();
            data[i][2] = String.format("$%.2f", instrument.getPrice());
            data[i][3] = instrument.isDiscounted() ? "Yes" : "No";
        }
        return data;
    }
}
