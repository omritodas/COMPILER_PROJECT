import javax.swing.*;
import java.awt.*;

public class ColorfulPanel extends JPanel {

    public ColorfulPanel() {
        setOpaque(false); // We'll paint our own background with transparency
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Cast to Graphics2D for better control
        Graphics2D g2d = (Graphics2D) g.create();

        int width = getWidth();
        int height = getHeight();

        // Enable anti-aliasing for smooth corners and gradient
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw a subtle shadow behind the panel (offset down-right)
        Color shadowColor = new Color(0, 0, 0, 50); // semi-transparent black
        g2d.setColor(shadowColor);
        g2d.fillRoundRect(8, 8, width - 16, height - 16, 30, 30);

        // Create a vertical gradient from top (blueish) to bottom (purpleish)
        GradientPaint gradient = new GradientPaint(0, 0, new Color(0, 153, 255),
                0, height, new Color(102, 0, 204));
        g2d.setPaint(gradient);

        // Draw the rounded rectangle background
        g2d.fillRoundRect(0, 0, width - 16, height - 16, 30, 30);

        // Optional: add a bright glossy highlight on top half
        GradientPaint highlight = new GradientPaint(0, 0, new Color(255, 255, 255, 120),
                0, height / 2, new Color(255, 255, 255, 0));
        g2d.setPaint(highlight);
        g2d.fillRoundRect(0, 0, width - 16, height / 2, 30, 30);

        // Draw a subtle border in white with low opacity
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.setStroke(new BasicStroke(2f));
        g2d.drawRoundRect(0, 0, width - 17, height - 17, 30, 30);

        g2d.dispose();

        // Paint children on top
        super.paintComponent(g);
    }
}
