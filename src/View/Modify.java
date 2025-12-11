package View;

import Controller.UpdateUser;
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
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Modify {

    // --- Private Inner Class for the Back Button (Icon Only) ---
    @SuppressWarnings("serial")
    private class BackToHomeButton extends View.JButton {
        public BackToHomeButton(JFrame currentFrame, User user, Database database) {
            // 🔥 FIX 1: Removed "Back to Home" text from the super call
            super("", 40, 35); // Set smaller, icon-friendly dimensions (e.g., 40x35)
            
            // Set button to be transparent/flat
            setContentAreaFilled(false); 
            setBorderPainted(false);     
            setOpaque(false);            

            // Text color for contrast (though no text is used, keep for consistency)
            setForeground(GUIConstants.primaryText);
            setFont(new Font("Arial", Font.BOLD, 14));
            
            // Load and scale icon: "back.png" 
            ImageIcon originalIcon = new ImageIcon("pics/back.png");
            java.awt.Image scaledImg = originalIcon.getImage().getScaledInstance(18, 18, java.awt.Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImg);
            
            // Set the icon on the button
            setIcon(scaledIcon);
            
            // 🔥 FIX 2: Set alignment to LEFT or CENTER (LEFT is standard for back buttons)
            setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            setIconTextGap(0); // No gap since there is no text
            setCursor(new Cursor(Cursor.HAND_CURSOR)); 

            // Add Click Listener
            addMouseListener(new MouseListener() {
                @Override public void mousePressed(MouseEvent e) {}
                @Override public void mouseReleased(MouseEvent e) {}
                @Override public void mouseEntered(MouseEvent e) {}
                @Override public void mouseExited(MouseEvent e) {}
                
                @Override
                public void mouseClicked(MouseEvent e) {
                    new Home(user, database); // Go back to the Home frame
                    currentFrame.dispose();  // Close the current Modify frame
                }
            });
        }
    }
    // --- End BackToHomeButton ---


    public Modify(User user, Database database){
        // Frame size increased for better view
        JFrame frame = new JFrame();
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
            BorderFactory.createEmptyBorder(40, 40, 40, 40) // Internal padding
        ));
        
        // Title
        JLabel title = new View.JLabel("Modify Profile", 40, GUIConstants.primaryText, Font.BOLD);
        title.setHorizontalAlignment(JLabel.CENTER);
        cardPanel.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(4,1,10,10)); // 3 fields + 1 button
        center.setBackground(null);
        center.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0)); // Padding below title

        JTextField firstName = new View.JTextField("First Name");
        firstName.setText(user.getFirstName());
        center.add(firstName);

        JTextField lastName = new View.JTextField("Last Name");
        lastName.setText(user.getLastName());
        center.add(lastName);

        JTextField email = new View.JTextField("Email");
        email.setText(user.getEmail());
        center.add(email);

        JButton submit = new View.JButton("Submit",45,20);
        submit.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Assuming isEmpty() is a custom method in View.JTextField or check text length
                if(firstName.getText().trim().isEmpty()){ 
                    new Alert("First Name cannot be empty",frame);
                    return;
                }
                if(lastName.getText().trim().isEmpty()){
                    new Alert("Last Name cannot be empty",frame);
                    return;
                }
                if(email.getText().trim().isEmpty()){
                    new Alert("Email cannot be empty",frame);
                    return;
                }

                String newFirstName = firstName.getText();
                String newLastName = lastName.getText();
                String newEmail = email.getText();

                UpdateUser update = new UpdateUser(user, database);
                
                // Assuming update.updateDetails handles the email check, user object update, and database write
                if(update.updateDetails(newFirstName, newLastName, newEmail)){
                    new Home(user, database);
                    new Alert("Profile updated successfully", frame);
                    frame.dispose();
                } else {
                    // UpdateDetails handles the Alert if the update fails (e.g., email already used)
                    // If it fails for another reason, the window stays open, allowing the user to retry.
                }
            }
        });
        center.add(submit);
        cardPanel.add(center,BorderLayout.CENTER);
        cardContainer.add(cardPanel, BorderLayout.CENTER); 
        outerPanel.add(cardContainer, BorderLayout.CENTER); 


        // Footer panel for the Change Password link
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(GUIConstants.secondaryBackground); 
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(15, 15, 15, 15) 
        )); 
        
        // Link
        JLabel changePassword = new View.JLabel("Change Password",16,GUIConstants.blue,Font.BOLD);
        changePassword.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                new ChangePassword(user,database);
                frame.dispose();
            }
        });
        changePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        changePassword.setHorizontalAlignment(JLabel.CENTER);
        footer.add(changePassword,BorderLayout.CENTER);
        
        outerPanel.add(footer, BorderLayout.SOUTH); 

        frame.getContentPane().add(outerPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.requestFocus();
    }
}