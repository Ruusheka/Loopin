package View;

import Controller.CreatePost;
import Controller.GenerateTimeline;
import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.*;

public class Home {

    // --- Private Inner Class for Gradient Profile Name and Image ---
    @SuppressWarnings("serial")
    private class GradientProfilePanel extends JPanel {
        private final View.JLabel nameLabel; 
        private final javax.swing.JLabel picLabel; 
        
        // Define gradient colors
        private final Color startColor = GUIConstants.primary; 
        private final Color endColor = GUIConstants.blue; 

        public GradientProfilePanel(User user) { 
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5)); 
            setPreferredSize(new Dimension(182, 50)); 
            setMaximumSize(new Dimension(182, 50));
            setOpaque(false); // Crucial for drawing gradient
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            // 1. Profile Picture Setup
            ImageIcon originalIcon = new ImageIcon("pics/user.png"); 
            Image scaledImg = originalIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH); 
            ImageIcon scaledIcon = new ImageIcon(scaledImg);
            
            picLabel = new javax.swing.JLabel(scaledIcon); 
            
            // FIX: Ensure the JLabel is transparent and has no border
            picLabel.setOpaque(false); 
            // picLabel.setBorder(BorderFactory.createLineBorder(GUIConstants.white, 2)); // Removed
            add(picLabel);

            // 2. Profile Name Label Setup
            nameLabel = new View.JLabel(" "+user.getName(), 24, GUIConstants.white, Font.BOLD); 
            nameLabel.setOpaque(false); // Ensure the JLabel component itself is transparent
            add(nameLabel);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            
            // The gradient is drawn over the entire panel area
            GradientPaint gp = new GradientPaint(
                0, 0, startColor, 
                getWidth(), 0, endColor);
            
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
    // --- End GradientProfilePanel ---


    public Home(User user, Database database) {

        JFrame frame = new JFrame();
        frame.getContentPane().setLayout(new BorderLayout());

        // ====== SIDEBAR =======
        JPanel sideBar = new JPanel();
        sideBar.setBackground(GUIConstants.white);

        Dimension sideBarDim = new Dimension(182, 1000);
        sideBar.setPreferredSize(sideBarDim);
        sideBar.setLayout(new BoxLayout(sideBar, BoxLayout.Y_AXIS));
        sideBar.add(Box.createVerticalStrut(10));

        // ====== PROFILE NAME WITH GRADIENT AND PIC ======
        GradientProfilePanel profile = new GradientProfilePanel(user);
        profile.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            @Override
            public void mouseClicked(MouseEvent e) {
                new Modify(user,database);
                frame.dispose();
            }
        });
        
        profile.setAlignmentX(JComponent.CENTER_ALIGNMENT); 
        sideBar.add(profile);
        sideBar.add(Box.createVerticalStrut(10)); // Spacer
        
        // ====== SIDEBAR BUTTONS ======
        sideBar.add(new SideButton("Friends", "friends", user, database, frame));
        sideBar.add(new SideButton("Posts", "posts", user, database, frame));
        sideBar.add(new SideButton("Comments", "comment", user, database, frame));
        sideBar.add(new SideButton("Likes", "like", user, database, frame));
        sideBar.add(Box.createVerticalStrut(10));
        
        // Settings and other new features
        sideBar.add(new SideButton("Settings", "settings", user, database, frame)); 
        sideBar.add(new SideButton("Discover", "search", user, database, frame));   
        sideBar.add(new SideButton("Messages", "message", user, database, frame));  
        sideBar.add(Box.createVerticalStrut(10));

        // LOGOUT BUTTON IMPLEMENTATION
        JLabel logoutBtn = new View.JLabel("Logout", 18, GUIConstants.error, Font.BOLD); 
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        logoutBtn.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            @Override
            public void mouseClicked(MouseEvent e) {
                new Login(database); 
                frame.dispose();
            }
        });
        
        logoutBtn.setAlignmentX(JComponent.CENTER_ALIGNMENT); 
        
        // Add glue to push the logout button to the bottom
        sideBar.add(Box.createVerticalGlue());
        sideBar.add(logoutBtn);
        sideBar.add(Box.createVerticalStrut(20)); // Padding at the bottom

        frame.getContentPane().add(sideBar, BorderLayout.WEST);

        // ====== TIMELINE PANEL =======
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(null); 

        // ====== HEADER/POST CREATION =======
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GUIConstants.white);
        Dimension headerDim = new Dimension(500, 160);
        header.setPreferredSize(headerDim);
        header.setMaximumSize(headerDim);
        header.setMinimumSize(headerDim);
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel north = new JPanel(new BorderLayout());
        north.setBackground(null);
        north.add(new View.JLabel("Welcome " + user.getFirstName() + "!", 25, GUIConstants.blue, Font.BOLD), BorderLayout.WEST);
        header.add(north, BorderLayout.NORTH);

        JTextArea postIn = new JTextArea("What's on your mind?", 20, 15);
        header.add(new JScrollPane(postIn), BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        south.setBackground(null);
        JButton postBtn = new View.JButton("Post", 45, 20); // Assuming View.JButton exists
        postBtn.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}

            @Override
            public void mouseClicked(MouseEvent e) {
                // Ensure you check text content is not just whitespace
                if (postIn.getText().trim().isEmpty() || postIn.getText().equals("What's on your mind?")) { 
                    new Alert("Please enter valid post content", frame);
                    return;
                }
                Model.Post post = new Model.Post(postIn.getText(), user);
                if (new CreatePost(post, database).posted()) {
                    new Alert("Posted Successfully", frame);
                    postIn.setText("");
                }
            }
        });
        postBtn.setPreferredSize(new Dimension(81, 37));
        south.add(postBtn);
        header.add(south, BorderLayout.SOUTH);

        panel.add(header);

        // ====== TIMELINE CONTENT =======
        ArrayList<Model.Post> posts = new GenerateTimeline(user, database).getPosts();
        for (int i = 0; i < posts.size(); i++) {
            panel.add(Box.createVerticalStrut(7));
            panel.add(new Post(user,posts.get(i),database,frame));
        }

        // ====== MAIN SCROLL FIX ======
        JScrollPane scroll = new JScrollPane(panel); 
        frame.getContentPane().add(scroll, BorderLayout.CENTER);

        // ====== FRAME SETTINGS ======
        frame.setSize(900, 625);
        frame.setLocationRelativeTo(null);
        frame.setAlwaysOnTop(true);
        frame.setAlwaysOnTop(false);
        
        // 1. Make the frame visible
        frame.setVisible(true); 

        // 2. FIX: Use SwingUtilities.invokeLater to ensure the scroll position 
        // is set AFTER the frame and its components are fully rendered (painted).
        SwingUtilities.invokeLater(() -> {
            scroll.getVerticalScrollBar().setValue(0);
        });

        frame.toFront();
        frame.requestFocus();
    }
}