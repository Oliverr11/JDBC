package basic_test_db;

import basic_test_db.model.User;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Basic {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/test_db";
        String username = "postgres";
        String password = "04182022";
        String sql = "SELECT * FROM users";

        Connection conn = DriverManager.getConnection(url,username,password);
        Statement statement = conn.createStatement();
        ResultSet results = statement.executeQuery(sql);

        List<User> users = new ArrayList<>();

        Table table = new Table(
                3, BorderStyle.UNICODE_HEAVY_BOX
        );
        table.addCell("   ID   ");
        table.addCell("   Name   ");
        table.addCell("   Age   ");

        while(results.next()){
            users.add(new User(results.getInt("id"),results.getString("name"),results.getInt("age")));
        }

        users.forEach(
            u -> {
                table.addCell(String.valueOf(u.getId()));
                table.addCell(String.valueOf(u.getName()));
                table.addCell(String.valueOf(u.getAge()));
                table.addCell("");
                table.addCell("");
                table.addCell("");

            }
        );

        System.out.println(table.render());



        conn.close();
        statement.close();
        results.close();




    }
}
