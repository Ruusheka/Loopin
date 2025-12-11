package Controller;

import java.sql.SQLException;
import java.util.ArrayList;

import Model.User;
import View.Alert;
import Model.Database;
import Model.Post;

import java.sql.ResultSet;
import java.sql.SQLException;

public class GenerateTimeline {
    private ArrayList<Post> posts;

    public GenerateTimeline(User user,Database database){
        posts = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        if(user.getFriendsIDs().size() != 0){
            for(int i= 0; i<user.getFriendsIDs().size();i++){
                sb.append("`User` = "+user.getFriendsIDs().get(i));
                if(i != user.getFriendsIDs().size()-1){
                    sb.append(" OR ");
                }else{
                    sb.append(";");
                }
            }
            String select = "SELECT * FROM `posts` WHERE "+sb.toString();
            try {
                ResultSet rs = database.getStatement().executeQuery(select);
                ArrayList<Integer> userIDs = new ArrayList<>();
                while(rs.next()){
                    Post p = new Post();
                    p.setID(rs.getInt("ID"));
                    p.setContent(rs.getString("Content"));
                    userIDs.add(rs.getInt("User"));
                    p.setDateTimeFromString(rs.getString("DateTime"));
                    posts.add(p);
                }
                for(int i=0;i<userIDs.size();i++){
                    posts.get(i).setUser(new ReadUserByID(userIDs.get(i),database).getUser());
                }
            } catch (SQLException e) {
                new Alert(e.getMessage(), null);
            }
        }

    }

    public ArrayList<Post> getPosts(){
        return posts;
    }
}
