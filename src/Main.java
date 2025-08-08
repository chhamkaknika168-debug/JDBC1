import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        CrudOperation operation = new CrudOperation();

        while (true) {
            System.out.println("""
                    1. Add Book
                    2. Find by Title
                    3. Update book by id
                    4. Delete book by id
                    5. List All book
                    0. Exit
                    """);
            System.out.print("Enter an option: ");
            int op = Integer.parseInt(scanner.nextLine());

            if (op == 0) break;

            try {
                switch (op) {
                    case 1 -> operation.createBook();
                    case 2 -> operation.findByTitle();
                    case 3 -> operation.updateById();
                    case 4 -> operation.deleteById();
                    case 5 -> operation.listAllBooks();
                    default -> System.out.println("Invalid");
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}