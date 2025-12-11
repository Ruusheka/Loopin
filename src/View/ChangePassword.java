package View;

import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ChangePassword {

    // --- Private Inner Class for the Back Button (Icon Only) ---
    @SuppressWarnings("serial")
    private class BackToHomeButton extends View.JButton {
        public BackToHomeButton(JFrame currentFrame, User user, Database database) {
            super("", 40, 35); 
            
            setContentAreaFilled(false); 
            setBorderPainted(false);     
            setOpaque(false);            

            setForeground(GUIConstants.primaryText);
            setFont(new Font("Arial", Font.BOLD, 14));
            
            ImageIcon originalIcon = new ImageIcon("pics/back.png");
            java.awt.Image scaledImg = originalIcon.getImage().getScaledInstance(18, 18, java.awt.Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImg);
            
            setIcon(scaledIcon);
            setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            setIconTextGap(0); 
            setCursor(new Cursor(Cursor.HAND_CURSOR)); 

            addMouseListener(new MouseListener() {
                @Override public void mousePressed(MouseEvent e) {}
                @Override public void mouseReleased(MouseEvent e) {}
                @Override public void mouseEntered(MouseEvent e) {}
                @Override public void mouseExited(MouseEvent e) {}
                
                @Override
                public void mouseClicked(MouseEvent e) {
                    new Modify(user, database); 
                    currentFrame.dispose();  
                }
            });
        }
    }
    // --- End BackToHomeButton ---

    public ChangePassword(User user,Database database){
        
        JFrame frame = new View.JFrame(); 
        frame.setSize(600, 600); 

        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBackground(GUIConstants.background);
        outerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); 
        
        // ====== TOP BAR FOR BACK BUTTON ======
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(null);
        topBar.add(new BackToHomeButton(frame, user, database));
        outerPanel.add(topBar, BorderLayout.NORTH);
        
        // ====== CENTER CARD FOR FORM ======
        JPanel cardContainer = new JPanel(new BorderLayout());
        cardContainer.setBackground(null);
        cardContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 

        // The main white card for the form
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(GUIConstants.secondaryBackground);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(40, 40, 40, 40) 
        ));

        // Title
        View.JLabel title = new View.JLabel("Change Password", 40, GUIConstants.primaryText, Font.BOLD);
        title.setHorizontalAlignment(JLabel.CENTER);
        cardPanel.add(title, BorderLayout.NORTH);

        // Form fields container
        JPanel center = new JPanel (new GridLayout(4,1,15,15)); 
        center.setBackground(null);
        center.setBorder(BorderFactory.createEmptyBorder(40, 50, 20, 50)); 

        // 🟢 FIX: Using View.JTextField to maintain UI consistency with Modify screen
        JTextField oldPassword = new View.JTextField("Old Password"); 
        center.add(oldPassword);

        JTextField newPassword = new View.JTextField("New Password");
        center.add(newPassword);

        JTextField confirmPassword = new View.JTextField("Confirm Password");
        center.add(confirmPassword);

        // Button
        View.JButton submit = new View.JButton("Submit",45,20);
        submit.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Read text fields (using getText() since they are JTextFields)
                String oldPass = oldPassword.getText(); 
                String newPass = newPassword.getText(); 
                String confirmPass = confirmPassword.getText(); 

                if(oldPass.trim().isEmpty() || oldPass.equals("Old Password")){
                    new Alert("Please enter your old Password",frame);
                    return;
                }
                if(!oldPass.equals(user.getPassword())){
                    new Alert("Old Password doesn't match",frame);
                    return;
                }
                if(newPass.trim().isEmpty() || newPass.equals("New Password")){
                    new Alert("Please enter your New Password",frame);
                    return;
                }
                if(newPass.length()<6){
                    new Alert("Password must contain at least 6 characters",frame);
                    return;
                }
                if(confirmPass.trim().isEmpty() || confirmPass.equals("Confirm Password")){
                    new Alert("Please enter your confirm Password",frame);
                    return;
                }
                if(!newPass.equals(confirmPass)){
                    new Alert("Password doesn't Match",frame);
                    return;
                }
                
                // Call Controller to change password
                Controller.ChangePassword change = new Controller.ChangePassword(newPass, user.getID(), database);
                
                if(change.change()){
                    user.setPassword(newPass); 
                    new Modify(user,database); 
                    new Alert("Password changed successfully",frame);
                    frame.dispose();
                } else {
                     new Alert("Password change failed due to a database error.",frame);
                }
            }
        });
        center.add(submit);

        cardPanel.add(center,BorderLayout.CENTER);
        cardContainer.add(cardPanel, BorderLayout.CENTER); 
        outerPanel.add(cardContainer, BorderLayout.CENTER); 

        frame.getContentPane().add(outerPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.requestFocus();
    }
}