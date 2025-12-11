package View;

import Controller.DislikePost;
import Controller.LikePost;
import Controller.ReadPostComments;
import Controller.ReadPostLikes;
import Model.Database;
import Model.User;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class Post extends JPanel {

    private JLabel likesCounter; 
    private Model.Post post;
    private Model.Database database;
    
    private final int CARD_RADIUS = 50; 
    private final int MAX_POST_WIDTH = 636; 

    public Post(User u, Model.Post post, Database database, View.JFrame f) {
        this.post = post;
        this.database = database;
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false); 
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); 

        // ----------------------------------------------------
        // HEADER (Author + Date)
        // ----------------------------------------------------
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0)); 

        JPanel userMeta = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        userMeta.setOpaque(false);

        ImageIcon rawIcon = new ImageIcon("pics/default_avatar.png");
        java.awt.Image scaled = rawIcon.getImage().getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH);
        JLabel userPic = new JLabel(new ImageIcon(scaled));
        userMeta.add(userPic);
        
        JLabel author = new JLabel(post.getUser().getName());
        author.setFont(new Font("Arial", Font.BOLD, 18));
        author.setForeground(GUIConstants.primaryText);
        userMeta.add(author);
        header.add(userMeta, BorderLayout.WEST);

        JLabel date = new JLabel(post.getDateTimeToString()); 
        date.setFont(new Font("Arial", Font.PLAIN, 14));
        date.setForeground(GUIConstants.secondaryText);
        header.add(date, BorderLayout.EAST);

        add(header);
        
        // ----------------------------------------------------
        // CONTENT
        // ----------------------------------------------------
        JTextArea content = new View.JTextArea(post.getContent(), 18, GUIConstants.primaryText, Font.PLAIN);
        content.setBackground(null);
        content.setOpaque(false);
        content.setEditable(false); 
        content.setBorder(BorderFactory.createEmptyBorder()); 

        add(content);
        add(Box.createVerticalStrut(20));

        // ----------------------------------------------------
        // ENGAGEMENT ROW (LIKES + COMMENTS)
        // ----------------------------------------------------
        JPanel engagementRow = new JPanel(new BorderLayout());
        engagementRow.setOpaque(false);
        engagementRow.setBackground(null);

        // --- LEFT SIDE (Likes) ---
        JPanel leftContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftContainer.setOpaque(false);

        JPanel likeGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        likeGroup.setOpaque(false);

        ImageIcon likeIcon = new ImageIcon("pics/like.png"); 
        java.awt.Image scaledLike = likeIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH);
        JLabel like = new JLabel(new ImageIcon(scaledLike));
        like.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        if (u.hasLiked(post)) { 
            ImageIcon likedIcon = new ImageIcon("pics/liked.png");
            java.awt.Image scaledLiked = likedIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH);
            like.setIcon(new ImageIcon(scaledLiked)); 
        }

        likesCounter = new JLabel(""); 
        likesCounter.setFont(new Font("Arial", Font.BOLD, 15));

        refreshCounter();
        
        like.addMouseListener(new MouseListener() {
            @Override public void mouseClicked(MouseEvent e) {
                if (u.hasLiked(post)) { 
                    new DislikePost(u, post, database).disliked();
                    u.dislike(post);
                    like.setIcon(new ImageIcon(scaledLike)); 
                } else {
                    new LikePost(u, post, database).liked();
                    u.like(post);
                    ImageIcon likedIcon = new ImageIcon("pics/liked.png");
                    java.awt.Image scaledLiked = likedIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH);
                    like.setIcon(new ImageIcon(scaledLiked)); 
                }
                refreshCounter();
            }
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
        });
        
        likeGroup.add(like);
        likeGroup.add(likesCounter);

        leftContainer.add(likeGroup);
        engagementRow.add(leftContainer, BorderLayout.WEST);

        // --- RIGHT SIDE (Comments) ---
        JPanel rightContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightContainer.setOpaque(false);

        JPanel commentGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0)); 
        commentGroup.setOpaque(false);

        ImageIcon commentIcon = new ImageIcon("pics/comment.png");
        java.awt.Image scaledComment = commentIcon.getImage().getScaledInstance(24, 24, java.awt.Image.SCALE_SMOOTH);
        JLabel comment = new JLabel(new ImageIcon(scaledComment));
        comment.setCursor(new Cursor(Cursor.HAND_CURSOR));

        int commentsCount = new ReadPostComments(post, database).getCommentsCount();

        JLabel comments = new JLabel(" " + commentsCount); 
        comments.setFont(new Font("Arial", Font.BOLD, 15));
        comments.setForeground(GUIConstants.secondaryText);
        comments.setCursor(new Cursor(Cursor.HAND_CURSOR));

        MouseListener commentListener = new MouseListener() {
            @Override public void mouseClicked(MouseEvent e) {
                new Comments(u, post, database);
                f.dispose();
            }
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
        };

        comment.addMouseListener(commentListener);
        comments.addMouseListener(commentListener);

        commentGroup.add(comment);
        commentGroup.add(comments);

        rightContainer.add(commentGroup);
        engagementRow.add(rightContainer, BorderLayout.EAST);

        add(engagementRow);
        add(Box.createVerticalStrut(20));
        
        // ----------------------------------------------------
        // SIZE (Height Increased)
        // ----------------------------------------------------
        int height = (int)(115 + content.getPreferredSize().getHeight());  // increased height
        Dimension dimension = new Dimension(MAX_POST_WIDTH, height);

        setPreferredSize(dimension);
        setMaximumSize(dimension);
        setMinimumSize(dimension);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(GUIConstants.secondaryBackground);
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), CARD_RADIUS, CARD_RADIUS));
        
        g2.setColor(GUIConstants.subtleBorder);
        g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, CARD_RADIUS, CARD_RADIUS));
        
        g2.dispose();
        super.paintComponent(g);
    }

    private void refreshCounter() {
        int likesCount = new ReadPostLikes(post, database).getLikesCount();
        likesCounter.setText(" " + likesCount);
    }
}
