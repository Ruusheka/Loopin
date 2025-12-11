package View;

import Controller.ReadAllUsers;
import Controller.ReadUserComments;
import Controller.ReadUserLikes;
import Controller.ReadUserPosts;
import Model.Database;
import Model.Post;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.*;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class CustomView {

    public CustomView(String view,User user,Database database){
        // 'frame' is your custom View.JFrame
        JFrame frame = new JFrame();

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(null); // Inherits light gray background from JFrame

        // Header Panel
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GUIConstants.white);
        Dimension dimension = new Dimension(500,50);
        header.setPreferredSize(dimension);
        header.setMaximumSize(dimension);
        header.setMinimumSize(dimension);
        header.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));

        JPanel north = new JPanel(new BorderLayout());
        north.setBackground(null);
        // Display view title in black text on white header
        north.add(new JLabel(view,20,GUIConstants.black,Font.BOLD),BorderLayout.WEST);
        
        // Home Button Icon setup
        ImageIcon rawIcon = new ImageIcon("pics/home.png");
        java.awt.Image scaled = rawIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH);
        javax.swing.JLabel home = new javax.swing.JLabel(new ImageIcon(scaled));
        home.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Home Button Listener
        home.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            @Override
            public void mouseClicked(MouseEvent e) {
                new Home(user,database);
                frame.dispose();
            }
        });
        north.add(home,BorderLayout.EAST);
        header.add(north,BorderLayout.NORTH);

        panel.add(header);
        
        // Content Switching Logic
        switch(view){
            case "Friends":
                ArrayList<User> users = new ReadAllUsers(database, user).getList();
                for(User u:users){
                    panel.add(Box.createVerticalStrut(7));
                    panel.add(new Friend(user,database,u));
                }
                break;
            case "Posts":
                ArrayList<Post> posts = new ReadUserPosts(user, database).getPosts();
                for(Post p:posts){
                    panel.add(Box.createVerticalStrut(7));
                    // Pass the CustomView frame 'frame' to the Post constructor
                    panel.add(new View.Post(user,p,database,frame)); 
                }
                break;
            case "Comments":
                // ReadUserComments needs the frame to correctly pass it down to child components
                for(JPanel p: new ReadUserComments(user, database,frame).getPostsWithComments()){
                    panel.add(Box.createVerticalStrut(7));
                    panel.add(p);
                }
                break;
            case "Likes":
                ArrayList<Post> likes = new ReadUserLikes(user, database).getPosts();
                for(Post p:likes){
                    panel.add(Box.createVerticalStrut(7));
                    // Pass the CustomView frame 'frame' to the Post constructor
                    panel.add(new View.Post(user,p,database,frame));
                }
                break;
        }

        // Setup Scroll Pane and Frame
        frame.getContentPane().add(new JScrollPane(panel));
        frame.setVisible(true);
        frame.requestFocus();
    }
}