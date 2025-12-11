package Controller;

import Model.Post;
import Model.Database;
import View.Alert;
import java.sql.SQLException;
import java.sql.PreparedStatement; 
import java.sql.Connection;

public class CreatePost {

    private Post post;
    private Database database;

    public CreatePost(Post post,Database database){
        this.post=post;
        this.database=database;
    }

    public boolean posted(){
        boolean posted = false;
        
        // SQL is clean: uses placeholders (?) and NOW() for date
        String insert = "INSERT INTO `posts` (`Content`, `User`, `DateTime`) VALUES (?, ?, NOW());";
        
        // Get the persistent connection (DO NOT use try-with-resources on 'connection')
        Connection connection = database.getConnection(); 
        
        // Use try-with-resources ONLY for the PreparedStatement, which can safely be closed
        try (PreparedStatement statement = connection.prepareStatement(insert)) {
            
            // 1. Set the values (setString/setInt automatically handle escaping for #, ', emojis)
            statement.setString(1, post.getContent()); 
            statement.setInt(2, post.getUser().getID());

            // 2. Execute the update
            statement.executeUpdate(); 
            posted = true;
            
        } catch(SQLException e){
            // Display the specific SQL error for debugging
            new Alert("SQL Error: " + e.getMessage(), null);
            System.err.println("SQL INSERT Error: " + e.getMessage());
            e.printStackTrace();
            posted = false;
        }
        return posted;
    }
}