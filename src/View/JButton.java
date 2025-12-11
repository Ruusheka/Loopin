package View;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import static javax.swing.SwingConstants.CENTER;
// REMOVED: import javax.swing.JButton as JSwingButton; 

@SuppressWarnings("Serial")
// FIX: Now correctly extends the standard Swing JButton using its fully qualified name
public class JButton extends javax.swing.JButton { 

    private Shape shape;
    private int radius;

    // --- Constructor 1: Full Customization ---
    public JButton(String text, int radius, int textSize) {
        super(text); // Call the super constructor first.
        this.radius = radius;

        setFont(new Font("Segoe UI", Font.BOLD, textSize));
        setOpaque(false);
        setForeground(GUIConstants.white);
        setHorizontalAlignment(CENTER);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        setContentAreaFilled(false); 
    }
    
    // --- Constructor 2: Text Only (Default) ---
    public JButton(String text) {
        // Calls the full constructor with default radius and font size
        this(text, 25, 14); 
    }


    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Point2D start = new Point2D.Float(0, 0);
        Point2D end = new Point2D.Float(getWidth(), getHeight());

        try {
            // This still relies on GUIConstants.INSTA_GRADIENT_STOPS and COLORS being defined!
            LinearGradientPaint linearGradient = new LinearGradientPaint(
                start, 
                end, 
                GUIConstants.INSTA_GRADIENT_STOPS, 
                GUIConstants.INSTA_GRADIENT_COLORS
            );
            
            g2d.setPaint(linearGradient);
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius); 
        
        } catch (Exception e) {
            // Fallback color if gradient constants are missing
            g2d.setColor(GUIConstants.blue); 
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius); 
        }
        
        g2d.dispose(); 
        
        super.paintComponent(g); 
    }

    @Override
    protected void paintBorder(Graphics g) {
        // No custom border drawing
    }

    @Override
    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radius, radius);
        }
        return shape.contains(x, y);
    }
}