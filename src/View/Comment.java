package View;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box; // 🔥 FIX: Import Box class
import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class Comment extends JPanel {

    public Comment(Model.Comment c){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(GUIConstants.white);
        
        // 🔥 FIX: Add subtle line border for card effect
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.hover, 1), 
            BorderFactory.createEmptyBorder(15,15,15,25)
        ));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(null);

        // Author name color should be GUIConstants.black for high contrast
        JLabel author = new JLabel(c.getUser().getName(),20,GUIConstants.black,Font.BOLD);
        header.add(author,BorderLayout.WEST);
        add(header);
        
        add(Box.createVerticalStrut(5)); // Add spacing between author and content

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(null);

        // Content color should be a dark color, GUIConstants.post is used here.
        JTextArea content = new JTextArea(c.getContent() ,18, GUIConstants.post, Font.PLAIN);
        center.add(content);
        add(center);
        
        add(Box.createVerticalStrut(5)); // Add spacing between content and date

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(null);
        // Date color should be a subtle color like textFieldHint or secondaryText
        bottom.add(new JLabel(c.getDateToString(),15,GUIConstants.textAreaHint,Font.PLAIN),BorderLayout.EAST);
        add(bottom);

        // Adjust height calculation to include new vertical struts/padding
        int height = (int)(90 + content.getPreferredSize().getHeight());

        Dimension dimension = new Dimension(500,height);
        setPreferredSize(dimension);
        setMaximumSize(dimension);
        setMinimumSize(dimension);


    }

}