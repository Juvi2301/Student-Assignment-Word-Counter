import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class InsertDatabase {
          public void insertNameIntoDatabase(String name,  String indexno,String assignment,int wordCount,int Cmarks,int Wmarks,int Tmarks) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Database connection URL, username, and password
            String url = "jdbc:mysql://localhost:3306/studentassignment";
            String user = "root"; // Change to your database username
            String password = ""; // Change to your database password

            // Establish the database connection
            conn = DriverManager.getConnection(url, user, password);

            // SQL query to insert the name into the ATI table
            String sql = "INSERT INTO sassignment (studentName,indexNumber,assignment,noWords,markforContent,marksforWords,totalMarks) VALUES (?,?,?,?,?,?,?)";

            // Prepare the SQL statement
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1   ,name); 
            pstmt.setString(2   ,indexno);  
            pstmt.setString(3   ,assignment);  
            pstmt.setInt   (4   , wordCount);
            pstmt.setInt   (5   , Cmarks);
            pstmt.setInt   (6   , Wmarks);
            pstmt.setInt   (7   , Tmarks);
            // Execute the insert operation
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                // Show success message
                JOptionPane.showMessageDialog(null, "Details saved successfully!");
            }

        } catch (SQLException e) {
            // Show error message if something goes wrong
            JOptionPane.showMessageDialog(null, "Error saving name: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close the database resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
