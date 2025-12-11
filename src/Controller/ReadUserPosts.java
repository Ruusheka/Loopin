package Controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;

import Model.Database;
import Model.Post;
import Model.User;
import View.Alert;

public class ReadUserPosts {
    private ArrayList<Post> posts;

    public ReadUserPosts(User u, Database database){
        posts = new ArrayList<>();
        
        // FIX 1: Correct table name
        String select = "SELECT * FROM `posts` WHERE `User` = " + u.getID() + " ;";

        try {
            ResultSet rs = database.getStatement().executeQuery(select);
            while(rs.next()){
                Post p = new Post();
                p.setID(rs.getInt("ID"));
                p.setContent(rs.getString("Content"));
                p.setUser(u);

                // FIX 2: Correct date column name
                p.setDateTimeFromString(rs.getString("DateTime"));

                posts.add(p);
            }
        } catch (SQLException e) {
            new Alert(e.getMessage(), null);
        }
    }

    public ArrayList<Post> getPosts(){
        return posts;
    }
}
