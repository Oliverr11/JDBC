package library_db_jdbc;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private  final static Scanner scanner = new Scanner(System.in);
    private final static CRUDOperation crudOperation = new CRUDOperation();
    public static void main(String[] args) throws SQLException {
       while(true){
           System.out.println("""
                   1 ) Create Book
                   2 ) Find Book By Title
                   3 ) Update Book By Id
                   4 ) Get All Books
                    5 ) Delete Book By ID
                   0 ) Exit
                   """);
           System.out.println("Enter option : ");
           int op = Integer.parseInt(scanner.nextLine());
           if(op == 0) break;
           try {
                switch (op){
                    case 1 -> crudOperation.createBook();
                    case 2 -> crudOperation.getBookByTitle();
                    case 3 -> crudOperation.updateById();
                    case 4 -> crudOperation.getAllBooks();
                    case 5 -> crudOperation.deleteBookById();
                    default -> System.out.println("Invalid Option.");
                }
            }catch (SQLException e){
                System.out.println(e.getMessage());
            }
       }
    }
}
