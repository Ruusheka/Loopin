package Controller;

import java.sql.SQLException;
import Model.User;
import Model.Database;
import View.Alert;

public class RemoveFriend {
    private User user;
    private User f;
    private Database database;

    public RemoveFriend(User user,Database database,User f){
        this.user=user;
        this.database=database;
        this.f=f;
    }

    public boolean isRemoved(){
        boolean removed = false;
        String delete = "DELETE FROM `friends` WHERE `users` = '" + user.getID() + "' AND `Friend` = '" + f.getID() + "';";
        try {
            database.getStatement().execute(delete);
            removed = true;
        } catch (SQLException e) {
            new Alert(e.getMessage(),null);
            removed=false;
        }
        return removed;
    }

}
