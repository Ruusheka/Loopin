package View;
import Controller.CreateUser;
import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class Welcome {

    public Welcome(Database database){
        JFrame frame = new JFrame();
        frame.setSize(450, 750); 
        
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBackground(GUIConstants.background);
        
        // The main white card
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(GUIConstants.secondaryBackground);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(50, 40, 40, 40) 
        ));
        
        outerPanel.setBorder(BorderFactory.createEmptyBorder(70, 50, 20, 50)); 
        outerPanel.add(cardPanel, BorderLayout.CENTER);

        // Title
        JLabel title = new JLabel("Sign Up", 40, GUIConstants.primaryText, Font.BOLD);
        title.setHorizontalAlignment(JLabel.CENTER);
        cardPanel.add(title,BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(6,1,10,10));
        center.setBackground(null);
        center.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        
        JTextField firstName =  new JTextField("First Name");
        center.add(firstName);

        JTextField lastName =  new JTextField("Last Name");
        center.add(lastName);

        JTextField email =  new JTextField("Email");
        center.add(email);

        JTextField password =  new JTextField("Password ");
        center.add(password);

        JTextField confirmPassword =  new JTextField("Confirm Password");
        center.add(confirmPassword);

        JButton  createAcc=new JButton("Create Account",45,20);

        createAcc.addMouseListener(new MouseListener() {
            
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if(firstName.isEmpty()){
                    new Alert("Please enter your First Name",frame );
                    return;
                }
                if(lastName.isEmpty()){
                    new Alert("Please enter your Last Name",frame );
                    return;
                }
                if(email.isEmpty()){
                    new Alert("Please enter your Email",frame );
                    return;
                }
                if(password.isEmpty()){
                    new Alert("Please enter your Password",frame );
                    return;
                }
                if(password.getText().length()<6){
                    new Alert("Password must contain at least 6 characters",frame );
                    return;
                }
                if(confirmPassword.isEmpty()){
                    new Alert("Please enter your Confirm Password",frame );
                    return;
                }
                if(!password.getText().equals(confirmPassword.getText())){
                    new Alert("Password does not Match",frame );
                    return;
                }

                User u= new User(firstName.getText(), lastName.getText(), email.getText(), password.getText());
                CreateUser create = new CreateUser(u,database);
                if(!create.isEmailUsed()){
                    create.create();
                    u=create.getUser();
                    new Home(u,database);
                    frame.dispose();
                }else{
                    new Alert("This email has used before",frame );
                }
            }
        });

        center.add( createAcc);
        cardPanel.add(center,BorderLayout.CENTER);

        // "Login" Link (Separate panel below the card)
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(GUIConstants.secondaryBackground);
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GUIConstants.subtleBorder, 1), 
            BorderFactory.createEmptyBorder(15, 15, 15, 15) 
        )); 
        
        JLabel login = new JLabel("Already have an account? Login",16,GUIConstants.blue,Font.BOLD);
        login.addMouseListener(new MouseListener(){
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
        login.setCursor(new Cursor (Cursor.HAND_CURSOR));
        login.setHorizontalAlignment(JLabel.CENTER);
        footer.add(login,BorderLayout.CENTER);

        outerPanel.add(footer, BorderLayout.SOUTH);
        frame.getContentPane().add(outerPanel);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
        frame.requestFocus();

    }

}