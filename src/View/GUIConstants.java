package View;

import java.awt.Color;

public class GUIConstants {

    // --- Basic Colors ---
    public static Color white = Color.white;
    public static Color black = Color.black;
    // Set 'blue' accent color to the Instagram brand's starting blue for consistency
    public static Color blue = Color.decode("#405de6"); 
    
    // --- UI Colors ---
    public static Color primaryText = Color.decode("#404040"); // Dark gray for primary text
    public static Color secondaryText = Color.decode("#858585"); // Medium gray for date/secondary info
    public static Color subtleBorder = Color.decode("#E0E0E0"); // Light gray for borders
    public static Color secondaryBackground = Color.decode("#FFFFFF"); // Pure white for cards/panels

    public static Color textFieldHint = Color.decode("#959595");
    public static Color background = Color.decode("#FAFAFA"); // Main application background
    public static Color textAreaHint = Color.decode("#858585");
    public static Color hover = Color.decode("#F0F0F0");
    public static Color post = Color.decode("#404040"); 
    public static final Color primary = new Color(0, 123, 255); // A standard blue
    public static final Color error = new Color(220, 53, 69);
    // 🔥 INSTAGRAM MULTI-STOP GRADIENT DEFINITIONS 🔥 (Required for JButton.java)
    
    // 1. The six colors in the transition order (Blue to Yellow)
    public static final Color[] INSTA_GRADIENT_COLORS = new Color[] {
        Color.decode("#405de6"), // Royal Blue (Start)
        Color.decode("#833ab4"), // Purple
        Color.decode("#c13584"), // Pink
        Color.decode("#fd1d1d"), // Red
        Color.decode("#f56040"), // Orange
        Color.decode("#ffdc80")  // Light Yellow (End)
    };
    
    // 2. The corresponding stops for the six colors (0.0 to 1.0)
    public static final float[] INSTA_GRADIENT_STOPS = new float[] {
        0.0f, // Start
        0.2f, 
        0.4f, 
        0.6f, 
        0.8f, 
        1.0f  // End
    };
    
    // Removed INSTA_START and INSTA_END because the multi-stop gradient uses the arrays above.
}