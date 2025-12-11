package Controller;

import Model.Database;
import Model.User;
import View.Alert;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CreateUser {

    private User u;
    private Database database;

    public CreateUser(User u, Database database) {
        this.u = u;
        this.database = database;
    }

    // Insert new user
    public void create() {
        String insert = "INSERT INTO users (FirstName, LastName, Email, Password) VALUES ('"
                + u.getFirstName() + "', '"
                + u.getLastName() + "', '"
                + u.getEmail() + "', '"
                + u.getPassword() + "');";

        try {
            database.getStatement().executeUpdate(insert);
        } catch (SQLException e) {
            new Alert(e.getMessage(), null);
        }
    }

    // Check if email already used
    public boolean isEmailUsed() {
        String select = "SELECT * FROM users WHERE Email='" + u.getEmail() + "';";
        boolean used = false;

        try {
            ResultSet rs = database.getStatement().executeQuery(select);
            used = rs.next();
        } catch (Exception e) {
            new Alert(e.getMessage(), null);
        }
        return used;
    }

    // Login and return user with ID
    public User getUser() {
        u.setComments(new ArrayList<>());
        u.setFriends(new ArrayList<>());
        //u.setLikes(new ArrayList<>());
        u.setPosts(new ArrayList<>());

        String select = "SELECT * FROM users WHERE Email='" + u.getEmail() + 
                        "' AND Password='" + u.getPassword() + "';";

        try {
            ResultSet rs = database.getStatement().executeQuery(select);
            if (rs.next()) {
                u.setID(rs.getInt("ID"));
            }
        } catch (Exception e) {
            new Alert(e.getMessage(), null);
        }
        return u;
    }
}
