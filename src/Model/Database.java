package Model;

import View.Alert;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private String user = "root";
    private String pass = "";
    private String url = "jdbc:mysql://localhost:3306/socialmedia";
    
    // Stores the single, persistent connection
    private Connection connection; 
    
    private Statement statement;

    public Database() {
        try {
            // Establish and store the connection once
            this.connection = DriverManager.getConnection(url, user, pass); 
            
            statement = this.connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY
            );
        } catch (SQLException e) {
            new Alert(e.getMessage(), null);
        }
    }

    /**
     * Provides access to the active JDBC Connection object.
     * This connection should NOT be closed by the caller (like the Controller).
     * @return The active java.sql.Connection.
     */
    public Connection getConnection() {
        return connection;
    }
    
    // This is still available for older methods using Statement
    public Statement getStatement() {
        return statement;
    }
}