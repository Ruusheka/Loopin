package View;

import Controller.AddFriend;
import Controller.RemoveFriend;
import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class Friend extends JPanel {

    public Friend(User mainUser,Database database,User u){
        setLayout(new BorderLayout());
        setBackground(GUIConstants.secondaryBackground); // White card background
        
        // 🔥 FIX: Use CompoundBorder to add a subtle line border and internal padding
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.hover, 1), 
            BorderFactory.createEmptyBorder(5, 5, 5,5) 
        ));
        
        // 🔥 FIX: Changed text color to black for visibility on white background
        JLabel author = new JLabel(u.getName(),20,GUIConstants.black,Font.BOLD); 
        add(author,BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        right.setBackground(null);

        JButton addFriend = new JButton("Follow",35,16);
        addFriend.setPreferredSize(new Dimension(90,42));
        addFriend.setVisible(false);
        right.add(addFriend);
        
        // Accent blue color for the link remains appropriate
        JLabel remove = new JLabel("Unfollow",17,GUIConstants.blue,Font.BOLD); 
        remove.setCursor(new Cursor(Cursor.HAND_CURSOR));
        remove.setVisible(false);
        remove.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        
        // ... (MouseListener logic remains the same) ...
        remove.addMouseListener(new MouseListener() {
            
            @Override
            public void mousePressed(MouseEvent e) {}
            
            @Override
            public void mouseReleased(MouseEvent e) {}
            
            @Override
            public void mouseEntered(MouseEvent e) {}
            
            @Override
            public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if(new RemoveFriend(mainUser, database, u).isRemoved()){
                    mainUser.removeFriend(u);
                    remove.setVisible(false);
                    addFriend.setVisible(true);
                }
            }
        });
        right.add(remove);
        
        if(mainUser.isFriend(u)){
            addFriend.setVisible(false);
            remove.setVisible(true);
        }else{
            addFriend.setVisible(true);
            remove.setVisible(false);
        }

        addFriend.addMouseListener(new MouseListener() {
            @Override
            public void mousePressed(MouseEvent e) {}
            
            @Override
            public void mouseReleased(MouseEvent e) {}
            
            @Override
            public void mouseEntered(MouseEvent e) {}
            
            @Override
            public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if(new AddFriend(mainUser, database, u).isAdded()){
                    mainUser.addFriend(u);
                    addFriend.setVisible(false);
                    remove.setVisible(true);
                }
            }
        });

        add(right, BorderLayout.EAST); 

        Dimension dimension = new Dimension(500,67);
        setPreferredSize(dimension);
        setMaximumSize(dimension);
        setMinimumSize(dimension);
    }

}