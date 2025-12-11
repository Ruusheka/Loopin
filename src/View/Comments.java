package View;

import Controller.CreateComment;
import Controller.ReadPostComments;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.ArrayList;
import javax.swing.*;


public class Comments {
    public Comments(User user,Model.Post post,Model.Database database){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(null);

        // Display the original post
        panel.add(new Post(user,post,database,frame));
        panel.add(Box.createVerticalStrut(7));

        JPanel newComment = new JPanel(new BorderLayout());
        newComment.setBackground(GUIConstants.white);

        Dimension dimension = new Dimension(500,58);
        newComment.setPreferredSize(dimension);
        newComment.setMaximumSize(dimension);
        newComment.setMinimumSize(dimension);
        
        // Add a border to make the new comment input stand out as a card
        newComment.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.hover, 1), 
            BorderFactory.createEmptyBorder(10, 10, 10, 15) 
        ));

        // JTextArea is a custom component, assuming it handles its own hint text logic
        JTextArea commentIn = new JTextArea("Type a comment", 18, 5); 
        newComment.add(new JScrollPane(commentIn),BorderLayout.CENTER);

        JButton commentBtn = new JButton("Post",35,16);
        commentBtn.setPreferredSize(new Dimension(81,37));
        commentBtn.addMouseListener(new MouseListener() {
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if(commentIn.isEmpty()){
                    new Alert("Cannot Publish empty comment",frame);
                    return;
                }
                Model.Comment c = new Model.Comment(commentIn.getText(),user);
                if(new CreateComment(c, post, user, database).commented()){
                    // Reset the JTextArea to its hint state
                    commentIn.setText("Type a comment"); 
                    commentIn.setForeground(GUIConstants.textAreaHint);
                    
                    // Add the new comment component
                    panel.add(new Comment(c));
                    
                    // Force a re-layout and repaint to show the new comment
                    panel.revalidate();
                    panel.repaint();
                }
            }
        });
        newComment.add(commentBtn,BorderLayout.EAST);

        panel.add(newComment);
        panel.add(Box.createVerticalStrut(7));
        
        // Load existing comments
        ArrayList<Model.Comment> comments = new ReadPostComments(post, database).getComments();
        for (Model.Comment c: comments) {
            panel.add(new Comment(c));
            panel.add(Box.createVerticalStrut(7));
        }

        frame.getContentPane().add(new JScrollPane(panel));
        
        // FIX: The WindowListener logic will open a new Home frame EVERY time the comment window is closed. 
        // This is usually correct for a modal view, but if this is opened from a CustomView, 
        // the original frame should be reopened/refreshed, not Home.
        // Assuming this is the desired behavior for now (always return to Home after closing comments).
        frame.addWindowListener(new WindowListener() {
            @Override public void windowOpened(WindowEvent e) {}
            @Override public void windowClosing(WindowEvent e) {}

            @Override
            public void windowClosed(WindowEvent e) {
                // If a parent frame was passed, it should refresh that. Since none was passed, 
                // return to Home for simplicity and to follow the current logic structure.
                new Home(user, database);
            }

            @Override public void windowIconified(WindowEvent e) {}
            @Override public void windowDeiconified(WindowEvent e) {}
            @Override public void windowActivated(WindowEvent e) {}
            @Override public void windowDeactivated(WindowEvent e) {}
        });
        
        frame.setVisible(true);
        frame.requestFocus();
        
    }
}