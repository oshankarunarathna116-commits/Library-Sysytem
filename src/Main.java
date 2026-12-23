import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. View All Books");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Book ID");
                    String bookId = scanner.nextLine();
                    System.out.println("Enter Book name");
                    String bookName = scanner.nextLine();
                    System.out.println("Enter Author");
                    String author = scanner.nextLine();
                    boolean isAvailability = true;

                    library.addBook(new Book(bookId,bookName,author,isAvailability));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String memberId = scanner.nextLine();
                    System.out.print("Enter Member Name: ");
                    String memberName = scanner.nextLine();

                    library.addMember(new Member(memberId, memberName));
                    break;

                case 3:
                    System.out.println("\n--- Library Books ---");
                    library.viewAllBooks();
                    break;
           
                default:
                    System.out.println("Wrong Choice");
            }


        }

    }
}
