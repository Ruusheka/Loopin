package Controller;

import Model.Database;
import Model.Post;
import Model.User;
import View.Alert;
import java.sql.SQLException;


public class LikePost {

    private User u;
    private Post p;
    private Database database;

    public LikePost(User u,Post p ,Database database){
        this.u= u;
        this.p=p;
        this.database=database;
    }

    // 🔥 FIX: Renamed from 'isLiked()' to 'liked()'
    public boolean liked(){ 
        boolean liked = false;
        String insert = "INSERT INTO `likes`(`User`, `Post`) VALUES ('"+u.getID()+"','"+p.getID()+"');";
        try {
            database.getStatement().execute(insert);
            liked=true;
        } catch (SQLException e) {
            new Alert(e.getMessage(), null);
            liked=false;
        }
        return liked;
    }
}