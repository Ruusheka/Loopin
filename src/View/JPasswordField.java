package View;

import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;

// Note: This class extends the standard JPasswordField
public class JPasswordField extends javax.swing.JPasswordField {

    private Shape shape;
    private String hint;
    private final char defaultEchoChar = '•'; // Character used for masking

    public JPasswordField(String hint) {
        super();
        this.hint = hint;

        setFont(new Font("Segoe UI", Font.BOLD, 20));
        setOpaque(false);
        setText(hint);
        setEchoChar((char) 0); // Temporarily unmask hint text
        setForeground(GUIConstants.textFieldHint);

        // top, left, bottom, right padding
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                // If the field contains the hint text
                if (new String(getPassword()).equals(hint)) { 
                    setText("");
                    setEchoChar(defaultEchoChar); // Start masking input
                    setForeground(GUIConstants.black); 
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // If the field is left empty
                if (getPassword().length == 0) {
                    setText(hint);
                    setEchoChar((char) 0); // Stop masking to show hint
                    setForeground(GUIConstants.textFieldHint);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Use hover color (light gray) for the background fill
        g.setColor(GUIConstants.hover); 
        g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Use hover color for the border
        g.setColor(GUIConstants.hover); 
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
    }
    
    // Add the contains method for proper rounding/click area
    @Override
    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
        }
        return shape.contains(x, y);
    }

    public boolean isEmpty() {
        return new String(getPassword()).equals(hint) || getPassword().length == 0;
    }
    
    // Custom method to set/unset the echo char for the eye icon functionality
    public void setMasked(boolean masked) {
        if (new String(getPassword()).equals(hint)) {
            // Do not mask the hint text
            setEchoChar((char) 0); 
        } else {
            setEchoChar(masked ? defaultEchoChar : (char) 0);
        }
    }
}