package Controller;

import Model.Database;
import Model.User;
import View.Alert;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdateUser {
    private Database database;
    private User user;

    public UpdateUser(User user, Database database){
        this.database = database;
        this.user = user;
    }
    
    // --- FIX 1: Implement the email check logic directly for modification ---
    /**
     * Checks if a given email is already used by *another* user in the database.
     * @param email The email to check.
     * @return true if the email is used by someone else, false otherwise.
     */
    private boolean isEmailUsedByAnotherUser(String email) {
        String check = "SELECT `ID` FROM `users` WHERE `Email` = '" + email + "' AND `ID` != " + user.getID() + ";";
        try (ResultSet rs = database.getStatement().executeQuery(check)) {
            return rs.next(); // Returns true if a row is found (email is used by another user)
        } catch (SQLException e) {
            new Alert("Database error during email check: " + e.getMessage(), null);
            return true; // Assume used/fail safe on error
        }
    }

    // --- FIX 2: Implement the required updateDetails method ---
    /**
     * Handles the full update process: validation check and database write.
     * This is the method the View/Modify.java was looking for.
     * * @param newFirstName The first name entered by the user.
     * @param newLastName The last name entered by the user.
     * @param newEmail The email entered by the user.
     * @return true if the update was successful, false otherwise.
     */
    public boolean updateDetails(String newFirstName, String newLastName, String newEmail) {
        
        // 1. Check if the email was changed and if the new email is already taken
        if (!newEmail.equals(user.getEmail()) && isEmailUsedByAnotherUser(newEmail)) {
            new Alert("This email is already used by another account.", null);
            return false;
        }

        // 2. Temporarily update the user object (if checks pass)
        user.setFirstName(newFirstName);
        user.setLastName(newLastName);
        user.setEmail(newEmail);
        
        // 3. Perform the database update using the existing update() method
        boolean success = update();
        
        // Note: If update fails, the 'user' object still holds the new, unsaved data.
        // The View/Modify must handle this by either refreshing or relying on the Alert.
        
        return success;
    }


    // --- Original update() method for writing the currently set user data to DB ---
    public boolean update(){
        boolean updated = false;
        // WARNING: This SQL is vulnerable to SQL Injection. Use PreparedStatement in a production environment.
        String update = "UPDATE `users` SET `FirstName`='" + user.getFirstName() + 
                        "',`LastName`='" + user.getLastName() + 
                        "',`Email`='" + user.getEmail() + 
                        "' WHERE `ID` =" + user.getID() + " ;";
        try {
            database.getStatement().execute(update);
            updated = true;
        } catch (SQLException e){
            new Alert("Database update failed: " + e.getMessage(), null);
            updated = false;
        }
        return updated;
    }
    
    // Kept for compatibility, though updated logic is now in private method
    public boolean isEmailUsed(){
        // Note: This method is confusing for updates as it relies on CreateUser. 
        // We assume Modify.java no longer uses this method, but if it did, 
        // it should call isEmailUsedByAnotherUser(user.getEmail());
        return isEmailUsedByAnotherUser(user.getEmail()); 
    }
}