package View;

import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;

public class JTextField extends javax.swing.JTextField {

    private Shape shape;
    private String hint;

    public JTextField(String hint) {
        super();
        this.hint = hint;

        setFont(new Font("Segoe UI", Font.BOLD, 20));
        setOpaque(false);
        setText(hint);
        setForeground(GUIConstants.textFieldHint);

        // top, left, bottom, right padding
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                if (getText().equals(hint)) {
                    setText("");
                    // 🔥 FIX: Use black text for visibility on a light background
                    setForeground(GUIConstants.black); 
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getText().isEmpty()) {
                    setText(hint);
                    setForeground(GUIConstants.textFieldHint);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        // 🔥 FIX: Use hover color (light gray) to distinguish the field from a white card background
        g.setColor(GUIConstants.hover); 
        g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // 🔥 FIX: Use hover color for the border
        g.setColor(GUIConstants.hover); 
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
    }
    
    // Add the contains method from other custom components for proper rounding/click area
    @Override
    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 45, 45);
        }
        return shape.contains(x, y);
    }

    public boolean isEmpty() {
        return getText().equals(hint) || getText().equals("");
    }
}