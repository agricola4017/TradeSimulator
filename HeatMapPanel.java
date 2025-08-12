import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class HeatMapPanel extends JPanel {

    private static final Map<ResourceEnum, Color> RESOURCE_COLORS = Map.of(
        ResourceEnum.GOLD, new Color(255, 215, 0),     // gold
        ResourceEnum.SILVER, new Color(192, 192, 192), // silver
        ResourceEnum.IRON, new Color(169, 169, 169),   // iron
        ResourceEnum.COPPER, new Color(184, 115, 51)   // copper
    );

    private final Map<Position, Resources> coarseGrid;
    private final int totalResources;

    public HeatMapPanel(Map<Position, Resources> coarseGrid, int totalResources) {
        this.coarseGrid = coarseGrid;
        this.totalResources = totalResources;
        setPreferredSize(new Dimension(600, 600));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cellWidth = getWidth() / World.aggregation;
        int cellHeight = getHeight() / World.aggregation;

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);

    for (int y = 0; y < World.aggregation; y++) {
        for (int x = 0; x < World.aggregation; x++) {
            Position p = new Position(x, y);
            Resources counts = coarseGrid.getOrDefault(p, new Resources());
            Color blended = blendResources(counts, totalResources);

            g2d.setColor(blended);
            g2d.fillRect(x * cellWidth, y * cellHeight, cellWidth, cellHeight);

            g2d.setColor(Color.BLACK);
            g2d.drawRect(x * cellWidth, y * cellHeight, cellWidth, cellHeight);
        }
    }
}

    public static void showHeatmap(Map<Position, Resources> coarseGrid, int totalResources) {
        JFrame frame = new JFrame("Aggregated Resource Heatmap");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new HeatMapPanel(coarseGrid, totalResources));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static Color blendResources(Resources resources, int totalResources) {
        int total = resources.getTotal();
        if (total == 0) return new Color(0, 0, 0, 0); // empty region
    
        float red = 0, green = 0, blue = 0;
    
        for (ResourceEnum resource : ResourceEnum.values()) {
            float weight = (float) resources.getValue(resource) / total;
            Color base = RESOURCE_COLORS.get(resource);
    
            red   += base.getRed()   * weight;
            green += base.getGreen() * weight;
            blue  += base.getBlue()  * weight;
        }
    
        // Use total resource count as alpha scaling
        float alphaRatio = Math.min(1.0f, total / 10.0f); // adjust 10.0f as density max
        int alpha = (int) (alphaRatio * 255);
    
        return new Color((int) red, (int) green, (int) blue, alpha);
    }
    
    
}