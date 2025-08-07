package library_db_jdbc;

import library_db_jdbc.model.Book;

import javax.sound.midi.SysexMessage;
import javax.swing.plaf.nimbus.State;
import javax.xml.transform.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CRUDOperation {
    private  final static  String URL = "jdbc:postgresql://localhost:5432/library_db";
    private  final static  String USERNAME = "postgres";
    private  final static  String PASSWORD = "04182022";

    private  final static Scanner SCANNER = new Scanner(System.in);



    public void createBook() throws SQLException {
        System.out.println("Enter book title : ");
        String title = SCANNER.nextLine();
        System.out.println("Enter book author : ");
        String author = SCANNER.nextLine();
        Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        String sql = """ 
                INSERT INTO books (title,author) values (?, ?)
                """;
        PreparedStatement ps = conn.prepareStatement( sql );
        ps.setString(1,title);
        ps.setString(2,author);

        int rowAffected = ps.executeUpdate();

        if ( rowAffected > 0 ) {
            System.out.println("Insert Successfully!");
        } else {
            System.out.println("Failed to insert");
        }
    }


    public void getAllBooks() throws SQLException {
        Connection conn =  DriverManager.getConnection(URL,USERNAME,PASSWORD);
        Statement statement = conn.createStatement();
        String sql = "SELECT * FROM books";

        ResultSet resultSet = statement.executeQuery(sql);
        List<Book> books = new ArrayList<>();
        while  (resultSet.next()){
            books.add(new Book(resultSet.getInt("id"),resultSet.getString("title"),resultSet.getString("author")));
        };

        books.forEach(System.out::println);
    }

    public   void getBookByTitle() throws SQLException {
        Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        Statement statement = conn.createStatement();
        System.out.println("Enter title : ");
        String title = SCANNER.nextLine();
        String sql = """
                SELECT * FROM books where title ilike ?
                 """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%"+ title+"%");
        ResultSet rowAffected = ps.executeQuery();

        while (rowAffected.next()){
            Book book = new Book(rowAffected.getInt("id"),rowAffected.getString("title"),rowAffected.getString("author"));
            System.out.println(book);
        }

    }

    public void updateById() throws SQLException {
        Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);

        System.out.println("Enter Book ID to Update : ");
        int id = Integer.parseInt(SCANNER.nextLine());
        if(!existsById(id)) {
            System.out.println("Book not found!");
            return;
        }
        System.out.println("Enter new title : ");
        String title = SCANNER.nextLine();
        System.out.println("Enter new author : ");
        String author = SCANNER.nextLine();

        String sql = """
                UPDATE books set title = ? , author = ? where id = ?
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1,title);
        ps.setString(2,author);
        ps.setInt(3,id);


        int rowAffected = ps.executeUpdate();

        if ( rowAffected > 0 ) {
            System.out.println("Updated Successfully!");
        } else {
            System.out.println("Failed to update");
        }

    }

    public void deleteBookById() throws SQLException {
        Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        System.out.println("Enter ID To Delete The Book : ");
        int id = Integer.parseInt(SCANNER.nextLine());
        if(!existsById(id)){
            System.out.println("Book Not Found!");
            return;
        }
        String sql = """
                DELETE FROM books where id = ?
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1,id);
        int rowAffected = ps.executeUpdate();
        if(rowAffected > 0){
            System.out.println("Deleted Successfully!");
        }else {
            System.out.println("Failed To Delete!");
        }

    }
    public static boolean existsById(int id) throws SQLException {
        Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        String sql = "SELECT 1 FROM books where id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();
        return  rs.next();
    }

    public static void main(String[] args) throws SQLException {

        CRUDOperation operation = new CRUDOperation();
        try {
//            operation.createBook();
            operation.getBookByTitle();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }


}