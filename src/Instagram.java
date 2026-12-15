import java.util.ArrayList;
import java.util.Scanner;

public class Instagram {

    private FileHandler fh;
    private ArrayList<User> users;
    private ArrayList<Post> posts;
    private Scanner input = new Scanner(System.in);

    public Instagram() {

        fh = new FileHandler();

        fh.createFile();

        users = fh.loadUsers();
        posts = fh.loadPosts();


    }
    public void showMenu() {

        int choice;

        do {
            System.out.println("\n========== INSTALITE ==========");
            System.out.println("1. View all users");
            System.out.println("2. Create a new user");
            System.out.println("3. View all posts");
            System.out.println("4. Create a new post");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("View all users selected.");
                    break;

                case 2:
                    System.out.println("Create a new user selected.");
                    break;

                case 3:
                    System.out.println("View all posts selected.");
                    break;

                case 4:
                    System.out.println("Create a new post selected.");
                    break;

                case 5:
                    System.out.println("Exiting InstaLite...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}