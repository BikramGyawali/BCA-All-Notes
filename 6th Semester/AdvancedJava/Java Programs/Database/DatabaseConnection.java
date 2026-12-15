
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    public static void main(String[] args) {

        int id = 3, java_marks = 80;

        // Correct JDBC URL
        String url = "jdbc:mysql://localhost:3306/java_bca6th";

        try {
            // Step 1: Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, "root", "");

            System.out.println("Database Connected Successfully!");

            // Step 3: Create SQL query
            String query = "INSERT INTO marks(id, java_marks) VALUES ("
                    + id + "," + java_marks + ")";

            // Step 4: Create Statement
            Statement st = con.createStatement();

            // Step 5: Execute query
            st.executeUpdate(query);

            System.out.println("Record Inserted Successfully!");

            // Step 6: Close resources
            st.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver Not Found!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}