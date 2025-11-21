package ui;

import java.awt.*;
import javax.swing.*;
import model.Store;

// A custom JPanel that displays store statistics as a visual bar graph

public class StatisticsGraphPanel extends JPanel {
    private Store store;
    private static final int PADDING = 50;

    /*
     * REQUIRES: store != null
     * EFFECTS: creates a new StatisticsGraphPanel with the given store
     * MODIFIES: this
     */
    public StatisticsGraphPanel(Store store) {
        this.store = store;
        setPreferredSize(new Dimension(600, 400));
    }

    /*
     * MODIFIES: this
     * EFFECTS: paints the graph on the panel
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        drawBackground(g2d, width, height);
        drawGraphElements(g2d, width, height);
    }

    /*
     * REQUIRES: g2d != null
     * MODIFIES: g2d
     * EFFECTS: draws the background and axes of the graph
     */
    private void drawBackground(Graphics2D g2d, int width, int height) {
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(PADDING, height - PADDING, PADDING, PADDING);
        g2d.drawLine(PADDING, height - PADDING, width - PADDING, height - PADDING);
    }

    /*
     * REQUIRES: g2d != null
     * MODIFIES: g2d
     * EFFECTS: draws all graph elements including title, bars, grid, and statistics
     */
    private void drawGraphElements(Graphics2D g2d, int width, int height) {
        drawTitle(g2d);
        drawAxisLabels(g2d, width, height);
        int[] stats = getStatistics();
        int maxValue = calculateMaxValue(stats);
        int graphHeight = height - 2 * PADDING;
        drawBars(g2d, width, height, stats, maxValue, graphHeight);
        drawGridAndScale(g2d, width, height, maxValue, graphHeight);
        drawStatisticsText(g2d, width, height, stats);
    }

    /*
     * REQUIRES: g2d != null
     * MODIFIES: g2d
     * EFFECTS: draws the title of the graph
     */
    private void drawTitle(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString("Store Statistics", PADDING, PADDING / 2);
    }

    /*
     * REQUIRES: g2d != null
     * MODIFIES: g2d
     * EFFECTS: draws the axis labels
     */
    private void drawAxisLabels(Graphics2D g2d, int width, int height) {
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("Count", 10, PADDING - 10);
        g2d.drawString("Instrument Status", width / 2 - 50, height - 10);
    }

    /*
     * EFFECTS: returns an array of [availableCount, soldCount, totalCount]
     */
    private int[] getStatistics() {
        int availableCount = store.getAvailableInstrumentCount();
        int soldCount = store.getSoldInstrumentCount();
        return new int[]{availableCount, soldCount, availableCount + soldCount};
    }

    /*
     * EFFECTS: calculates the maximum value for scaling the graph
     */
    private int calculateMaxValue(int[] stats) {
        int maxValue = Math.max(Math.max(stats[0], stats[1]), stats[2]);
        return maxValue == 0 ? 1 : maxValue;
    }

    /*
     * REQUIRES: g2d != null && stats.length == 3
     * MODIFIES: g2d
     * EFFECTS: draws all bars in the graph
     */
    private void drawBars(Graphics2D g2d, int width, int height, int[] stats,
                          int maxValue, int graphHeight) {
        int barWidth = 60;
        int spacing = 80;
        drawBar(g2d, PADDING + spacing, height - PADDING, stats[0], maxValue,
                graphHeight, barWidth, "Available", new Color(76, 175, 80));
        drawBar(g2d, PADDING + 2 * spacing, height - PADDING, stats[1], maxValue,
                graphHeight, barWidth, "Sold", new Color(244, 67, 54));
        drawBar(g2d, PADDING + 3 * spacing, height - PADDING, stats[2], maxValue,
                graphHeight, barWidth, "Total", new Color(33, 150, 243));
    }

    /*
     * REQUIRES: g2d != null
     * MODIFIES: g2d
     * EFFECTS: draws grid lines and scale labels
     */
    private void drawGridAndScale(Graphics2D g2d, int width, int height, int maxValue, int graphHeight) {
        g2d.setColor(new Color(200, 200, 200));
        g2d.setStroke(new BasicStroke(1));
        for (int i = 1; i <= 5; i++) {
            int y = height - PADDING - (graphHeight * i / 5);
            g2d.drawLine(PADDING - 5, y, width - PADDING, y);
            g2d.setColor(Color.BLACK);
            g2d.drawString(String.valueOf((maxValue * i) / 5), PADDING - 40, y + 5);
            g2d.setColor(new Color(200, 200, 200));
        }
    }

    /*
     * REQUIRES: g2d != null && stats.length == 3
     * MODIFIES: g2d
     * EFFECTS: draws statistics text on the right side of the graph
     */
    private void drawStatisticsText(Graphics2D g2d, int width, int height, int[] stats) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        int textY = PADDING + 20;
        g2d.drawString("Available: " + stats[0], width - 200, textY);
        g2d.drawString("Sold: " + stats[1], width - 200, textY + 20);
        g2d.drawString("Total: " + stats[2], width - 200, textY + 40);
        if (stats[2] > 0) {
            double salesRate = (double) stats[1] / stats[2] * 100;
            g2d.drawString(String.format("Sales Rate: %.1f%%", salesRate), width - 200, textY + 60);
        }
    }

    /*
     * REQUIRES: g2d != null && value >= 0 && maxValue > 0 && barWidth > 0
     * MODIFIES: g2d
     * EFFECTS: draws a single bar in the graph with label and value
     */
    private void drawBar(Graphics2D g2d, int x, int baseY, int value, int maxValue,
                         int graphHeight, int barWidth, String label, Color color) {
        int barHeight = (value * graphHeight) / maxValue;

        g2d.setColor(color);
        g2d.fillRect(x - barWidth / 2, baseY - barHeight, barWidth, barHeight);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));
        g2d.drawRect(x - barWidth / 2, baseY - barHeight, barWidth, barHeight);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString(String.valueOf(value), x - 10, baseY - barHeight - 5);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString(label, x - 25, baseY + 20);
    }
}
