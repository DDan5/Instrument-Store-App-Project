package ui;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import model.Store;
import persistence.JsonReader;
import persistence.JsonWriter;

/**
 * A graphical user interface for the Musical Instrument Store application
 * using Java Swing. Provides functionality to add, view, discount, and sell instruments,
 * as well as view store statistics with a visual graph.
*/

public class InstrumentStoreGUI extends JFrame {
    private final Store store;
    private final JsonReader jsonReader;
    private final JsonWriter jsonWriter;
    private static final String DATA_FILE = "./data/instrumentStore.json";

    private JPanel mainPanel;
    private JTabbedPane tabbedPane;

    /*
     * EFFECTS: initializes the GUI window and sets up all components
     * MODIFIES: this
     */
    public InstrumentStoreGUI() {
        store = new Store();
        jsonReader = new JsonReader(DATA_FILE);
        jsonWriter = new JsonWriter(DATA_FILE);

        setTitle("Musical Instrument Store Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        setupUI();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
                System.exit(0);
            }
        });
    }

    /*
     * EFFECTS: sets up the main UI with tabbed interface
     * MODIFIES: this
     */
    private void setupUI() {
        mainPanel = new JPanel(new BorderLayout());
        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Add Instrument", new AddInstrumentPanel(store));
        tabbedPane.addTab("View Available", new ViewInstrumentsPanel(store));
        tabbedPane.addTab("View Sold", new ViewSoldPanel(store));
        tabbedPane.addTab("Apply Discount", new ApplyDiscountPanel(store));
        tabbedPane.addTab("Sell Instrument", new SellInstrumentPanel(store));
        tabbedPane.addTab("Statistics", createStatisticsPanel());
        tabbedPane.addTab("File Operations", new FileOperationsPanel(store, jsonReader, jsonWriter));

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        add(mainPanel);
    }

    /*
     * EFFECTS: creates and returns the panel for viewing statistics with graph
     */
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Store Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);

        StatisticsGraphPanel graphPanel = new StatisticsGraphPanel(store);
        panel.add(graphPanel, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Statistics");
        refreshButton.addActionListener(e -> graphPanel.repaint());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    /*
     * EFFECTS: prints all logged events to the console
     */
    private void printEventLog() {
        System.out.println("\n=== Event Log ===");
        model.event.EventLog eventLog = model.event.EventLog.getInstance();
        for (model.event.Event event : eventLog) {
            System.out.println(event);
            System.out.println("---");
        }
        System.out.println("=== End of Event Log ===\n");
    }

    /*
     * EFFECTS: starts the GUI application
     */
    public void display() {
        setVisible(true);
    }
}
