package View;

import Model.Database;
import Model.User;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JPanel;


@SuppressWarnings("serial")
public class SideButton extends JPanel {

    public SideButton(String text, String pic,User user,Database database,JFrame f) {
        // Alignment: Left-aligned, 15px horizontal gap, 10px vertical padding
        super(new FlowLayout(FlowLayout.LEFT, 15, 10)); 

        // 🔥 FIX: Adjusted width to 250 for better fit in the new 300px sidebar
        setMaximumSize(new Dimension(250, 50)); 
        setBackground(GUIConstants.secondaryBackground); 
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Load original icon
        ImageIcon originalIcon = new ImageIcon("pics/" + pic + ".png");

        // Scale icon to 24x24
        java.awt.Image scaledImg = originalIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH); 
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // Add scaled icon to label
        javax.swing.JLabel img = new javax.swing.JLabel(scaledIcon);
        add(img);

        // Use primaryText for the label
        add(new View.JLabel(text, 17, GUIConstants.primaryText, Font.BOLD)); 

        // Hover & Click events
        addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseClicked(MouseEvent e) {
                new CustomView(text,user,database);
                f.dispose();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // 🔥 FIX: Changed GUIConstants.hoverEffect to GUIConstants.hover
                setBackground(GUIConstants.hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(GUIConstants.secondaryBackground);
            }
        });
    }
}