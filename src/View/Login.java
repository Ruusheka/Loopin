package View;

import Controller.ReadUser;
import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image; // Required for scaling
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField; 

public class Login {

    // --- Private Inner Class for Password Field with Toggle Button ---
    @SuppressWarnings("serial")
    private class PasswordPanel extends JPanel {
        private final View.JPasswordField passwordField; 
        
        // ⭐ FIX: Removed 'final' and initialized to null to resolve compilation error
        private ImageIcon showIcon = null; 
        private ImageIcon hideIcon = null; 
        
        private final JButton toggleButton;
        
        // Define common size constants
        private final int ICON_SIZE = 20; 
        private final int BUTTON_SIZE = 40; 
        private final int RIGHT_PADDING = 50; 

        public PasswordPanel() {
            setLayout(null); 
            setOpaque(false);
            
            // 1. Setup the custom JPasswordField
            passwordField = new View.JPasswordField("Password");
            passwordField.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, RIGHT_PADDING)); 

            // 2. Setup Icons 
            try {
                // Load and scale the images directly here
                showIcon = scaleIcon("pics/eye-show.png", ICON_SIZE, ICON_SIZE); 
                hideIcon = scaleIcon("pics/eye-hide.png", ICON_SIZE, ICON_SIZE);
            } catch (Exception e) {
                // Assign empty ImageIcon on failure (safe because 'final' was removed)
                System.err.println("Error loading or scaling icons: " + e.getMessage());
                showIcon = new ImageIcon(); 
                hideIcon = new ImageIcon();
            }

            // 3. Setup Toggle Button
            JButton toggleBtn = new JButton(); 
            toggleBtn.setIcon(hideIcon); 
            
            toggleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            // CRUCIAL STYLING for icon overlap: must be fully transparent
            toggleBtn.setBorder(BorderFactory.createEmptyBorder());
            toggleBtn.setContentAreaFilled(false); 
            toggleBtn.setOpaque(false); 
            
            toggleBtn.addActionListener(e -> togglePasswordVisibility());
            toggleButton = toggleBtn; 

            // 4. Add components 
            add(passwordField);
            add(toggleButton); 

            setPreferredSize(new Dimension(300, 65)); 
        }
        
        @Override
        public void doLayout() {
            super.doLayout();
            
            // SetBounds for the PasswordField (takes up the whole container)
            passwordField.setBounds(0, 0, getWidth(), getHeight());

            // Calculate bounds for the Toggle Button (overlapped on the right side)
            int buttonX = getWidth() - BUTTON_SIZE - 5; 
            int buttonY = (getHeight() - BUTTON_SIZE) / 2; 
            
            toggleButton.setBounds(buttonX, buttonY, BUTTON_SIZE, BUTTON_SIZE);
        }
        
        // Helper method for direct loading and scaling (relies on correct CWD/file path)
        private ImageIcon scaleIcon(String path, int width, int height) {
            ImageIcon originalIcon = new ImageIcon(path);
            
            // Check for image load failure before scaling
            if (originalIcon.getIconWidth() <= 0) {
                 throw new RuntimeException("Image file could not be read or loaded: " + path);
            }
            
            Image scaledImg = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        }


        private void togglePasswordVisibility() {
            // Safety check for null icons if loading failed
            if (showIcon == null || hideIcon == null) return;
            
            boolean isMasked = (passwordField.getEchoChar() != 0);

            if (isMasked) {
                passwordField.setMasked(false); 
                toggleButton.setIcon(showIcon);
            } else {
                passwordField.setMasked(true); 
                toggleButton.setIcon(hideIcon);
            }
        }
        
        public String getPasswordText() { return new String(passwordField.getPassword()); }
        public boolean isEmpty() { return passwordField.isEmpty(); }
    }
    // --- End PasswordPanel ---


    public Login(Database database) {

        JFrame frame = new View.JFrame();
        frame.setSize(450, 600); 
        
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBackground(GUIConstants.background);
        
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(GUIConstants.secondaryBackground);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(50, 40, 40, 40)
        ));
        
        outerPanel.setBorder(BorderFactory.createEmptyBorder(70, 50, 20, 50)); 
        outerPanel.add(cardPanel, BorderLayout.CENTER);

        // ===================================================
        // PLATFORM NAME ("Loopin") AND TAGLINE
        // ===================================================
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(null);

        // 1. Platform Name: "Loopin"
        String platformName = "Loopin";
        int nameSize = 48;
        
        Font nameFont = new Font("Dancing Script", Font.PLAIN, nameSize);
        if (!nameFont.getFamily().equals("Dancing Script")) {
             nameFont = new Font("Script MT Bold", Font.PLAIN, nameSize);
        }
        
        JLabel nameLabel = new View.JLabel(platformName, nameSize, GUIConstants.primaryText, Font.PLAIN);
        nameLabel.setFont(nameFont); 
        nameLabel.setHorizontalAlignment(JLabel.CENTER);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT); 
        
        // 2. Tagline
        String tagline = "Connect, Share, Loop."; 
        JLabel taglineLabel = new View.JLabel(tagline, 16, GUIConstants.secondaryText, Font.PLAIN);
        taglineLabel.setHorizontalAlignment(JLabel.CENTER);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(nameLabel);
        titlePanel.add(taglineLabel);
        titlePanel.add(Box.createVerticalStrut(20));
        
        cardPanel.add(titlePanel, BorderLayout.NORTH); 
        // ===================================================

        JPanel center = new JPanel(new GridLayout(3, 1, 10, 10));
        center.setBackground(null);
        center.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));

        View.JTextField email = new View.JTextField("Email"); 
        center.add(email);

        PasswordPanel passwordPanel = new PasswordPanel();
        center.add(passwordPanel);

        JButton login = new View.JButton("Log In", 45, 20); 
        login.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            @Override public void mouseClicked(MouseEvent e) {
                if(email.isEmpty()){ 
                    new Alert("Please enter your email",frame);
                    return;
                }
                if(passwordPanel.isEmpty()){ 
                    new Alert("Please enter your password",frame);
                    return;
                }
                
                ReadUser read = new ReadUser(email.getText(), passwordPanel.getPasswordText(), database);
                
                if(read.loggedIn()){
                    User user=read.getUser();
                    new Home(user,database);
                    frame.dispose();

                }else{
                    new Alert("Incorrect email or password",frame);
                }
            }
        });
        center.add(login);
        cardPanel.add(center, BorderLayout.CENTER);

        // "Create Account" Link
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(GUIConstants.secondaryBackground);
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(15, 15, 15, 15) 
        )); 

        JLabel createAcc = new View.JLabel(
            "Don't Have an account? Sign up",
            16,
            GUIConstants.blue, 
            Font.BOLD
        );
        createAcc.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createAcc.setHorizontalAlignment(JLabel.CENTER);
        createAcc.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            @Override public void mouseClicked(MouseEvent e) {
                new Welcome(database);
                frame.dispose();
            }
        });
        footer.add(createAcc, BorderLayout.CENTER);
        
        outerPanel.add(footer, BorderLayout.SOUTH);

        frame.getContentPane().add(outerPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.requestFocus();
    }
}