package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants; // <-- ADDED: Recommended for consistent alignment

@SuppressWarnings("serial")
public class JLabel extends javax.swing.JLabel {

    // --- Constructor 1: Text Only (Default) ---
    public JLabel(String text) {
        super(text);
        // Set default font properties
        setFont(new Font("Segoe UI", Font.PLAIN, 14)); // Using a default size and style
        setForeground(GUIConstants.black); 
        setHorizontalAlignment(SwingConstants.LEFT);
    }

    // --- Constructor 2: Full Customization (Text, Size, Color, Style) ---
    public JLabel(String text, int textSize, Color color, int style) {
        // FIX: Call the super constructor first.
        // This initializes the component and sets the text efficiently.
        super(text); 
        
        setFont(new Font("Segoe UI", style, textSize));
        setForeground(color);
        // Alignment is often useful for custom JLabels
        setHorizontalAlignment(SwingConstants.LEFT); 
        setVerticalAlignment(SwingConstants.CENTER);
    }
    
    // --- Constructor 3: Empty Label (Good practice to include) ---
    public JLabel() {
        super();
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setForeground(GUIConstants.black); 
    }
}