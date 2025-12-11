package View;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;
import javax.swing.JFrame;

public class Alert {
    public Alert(String content,JFrame parent){
        JFrame frame=new JFrame();
        frame.setSize(430,170);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(false);

        JPanel panel =new JPanel(new BorderLayout(5,5));
        
        // 🔥 FIX: Added a compound border for a light "card" effect
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.hover, 1), 
            BorderFactory.createEmptyBorder(15,15,15,15)
        ));
        panel.setBackground(GUIConstants.white);

        // Title uses blue accent color
        JLabel title =new JLabel ("Alert",18,GUIConstants.blue,Font.BOLD);
        title.setHorizontalAlignment(JLabel.CENTER);
        panel.add(title,BorderLayout.NORTH);

        // Message uses black text on white background
        JLabel msg = new JLabel(content, 18, GUIConstants.black, Font.BOLD);
        msg.setHorizontalAlignment(JLabel.CENTER);
        panel.add(msg,BorderLayout.CENTER);

        frame.getContentPane().add(panel);
        frame.setLocationRelativeTo(parent);
        frame.setVisible(true);
    }

}