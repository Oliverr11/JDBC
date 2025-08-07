package basic_test_db;

import java.sql.*;

public class ExecuteUpdate {
    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/test_db";
        String username = "postgres";
        String password = "04182022";

        Connection conn = DriverManager.getConnection(url,username,password);
        String sql = String.format("""
                INSERT INTO users values(%d,'%s',%d)
                """,4,"KimKim4",19);

        PreparedStatement ps = conn.prepareStatement(sql);
        int rowAffected = ps.executeUpdate();

        if(rowAffected > 0 ){
            System.out.println("Insert Successfully!");
        }else {
            System.out.println("Failed To Insert!");
        }

    }
}
