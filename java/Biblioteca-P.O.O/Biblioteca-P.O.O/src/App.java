import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Book> Books = new ArrayList<>();
        ArrayList<User> users = new ArrayList<>();

        
        System.out.println("==========================");
        System.out.println("=   Welcome - Library    =");
        System.out.println("==========================\n\n");

        boolean running = true; 

        while (running) {
        System.out.println("===========================");
        System.out.println("=          MENU            =");
        System.out.println("=     6. Return book       =");
        System.out.println("=     5. Borrow book       =");
        System.out.println("=     4. list users        =");
        System.out.println("=     3. Register user     =");
        System.out.println("=     2. Register book     =");
        System.out.println("=     1. List collection   =");
        System.out.println("=     0. Exit              =");
        System.out.println("===========================");

        System.out.print("Choose an option: ");
        String option = scanner.nextLine().trim();

        switch (option) {
             case "6":

                    System.out.print("Book code: ");
                    String returnCode = scanner.nextLine();

                    for (Book l : Books) {

                        if (l.getCode().equals(returnCode)) {

                            if (!l.isEmprestado()) {
                                System.out.println("The book is not borrowed.");
                            } else {
                                l.devolver();
                                System.out.println("Book returned!");
                            }

                        }

                    }

                    break;



            case "5":
                                    System.out.print("Book code: ");
                    String bookCode = scanner.nextLine();

                    for (Book l : Books) {

                        if (l.getCode().equals(bookCode)) {

                            if (l.isEmprestado()) {
                                System.out.println("The book has already been borrowed.");
                            } else {
                                l.emprestar();
                                System.out.println("Borrow book!");
                            }

                        }

                    }


             case "4":

                    if (users.isEmpty()) {
                        System.out.println("No registered users.\n");
                    } else {
                        for (User u : users) {
                            System.out.println(
                                u.getCode() + " - " +
                                u.getName() + " - " +
                                u.getEmail()
                            );
                        }
                        System.out.println();
                    }

                    break;


            case "3":
                System.out.println("User code: ");
                   String uCode = scanner.nextLine();

                    System.out.print("Name: ");
                    String uName = scanner.nextLine();

                    System.out.print("Document: ");
                    String uDoc = scanner.nextLine();

                    System.out.print("Email: ");
                    String uEmail = scanner.nextLine();

                    users.add(new User(uCode, uName, uDoc, uEmail));

                    System.out.println("Registered user!\n");
                    break;


                case "2":
                System.out.println("Book code: ");
                String code = scanner.nextLine();

                System.out.println("Name of the book: ");
                String name = scanner.nextLine();

                System.out.print("Author: ");
                    String author = scanner.nextLine();

                    Books.add(new Book(code, name, author));

                    System.out.println("Registered book!\n");

                break;
                case "1":
                                    if (Books.isEmpty()) {
                        System.out.println("No books registered..\n");
                    } else {
                        for (Book l : Books) {
                            System.out.println(
                                l.getCode() + " - " +
                                l.getName() + " - " +
                                l.getAuthor() +
                                (l.isEmprestado() ? " (Borrowed)" : ""));
                        }
                        System.out.println();
                    }
                break;
                case "0":
                    running = false;
                    System.out.println("Until next time!");
                break;
                default: 
                    System.out.println("Invalid option");
                break;

            }

        }

    }
}
