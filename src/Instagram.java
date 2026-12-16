import java.util.ArrayList;
import java.util.Scanner;

public class Instagram {

    private FileHandler fh;
    private ArrayList<User> users;
    private ArrayList<Post> posts;
    private Scanner us = new Scanner(System.in);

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
            choice = us.nextInt();

            switch (choice) {

                case 1:
                    viewUsers();
                    break;

                case 2:
                    createUser();
                    break;
                case 3:
                    viewPosts();
                    break;

                case 4:
                    createPost();
                    break;

                case 5:
                    System.out.println("Exiting InstaLite...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

    }

    public void viewUsers() {

        System.out.println("\n------ ALL USERS ------");

        for (User user : users) {
            user.display();
        }
    }
    public void createUser() {

        System.out.println("\ncreate new user ");

        System.out.print("Enter User ID: ");
        int id = us.nextInt();
        us.nextLine();

        // Check for duplicate User ID
        for (User user : users) {

            if (user.getUserid() == id) {
                System.out.println("User ID already exists!");
                return;
            }
        }

        System.out.print("Enter Username: ");
        String username = us.nextLine();

        System.out.print("Enter Password: ");
        String password = us.nextLine();

        System.out.print("Enter Age: ");
        int age = us.nextInt();

        User user = new User(id, username, password, age);

        users.add(user);

        fh.saveUsers(users);

        System.out.println("User created successfully!");
    }

    public void viewPosts() {

        System.out.println("\n------ ALL POSTS ------");

        for (Post post : posts) {

            System.out.println("\nPost ID: " + post.getPostID()
            );

            for (User user : users) {

                if (post.getUserID() == user.getUserid()) {

                    System.out.println("Username: " + user.getUsername());
                    break;
                }
            }

            System.out.println("Caption: " + post.getCaption());
            System.out.println("Likes: " + post.getLikes());
        }
    }

    public void createPost(){
        System.out.println("create new post ");

        System.out.println("enter post id!:");
        int postid = us.nextInt();
        us.nextLine();

        //check duplicate post id

        for (Post post : posts){
            if (post.getPostID() == postid){
                System.out.println("post id already exists!");
                return;

            }
        }

        System.out.println("enter user id :");
        int userid = us.nextInt();
        us.nextLine();

        //check weather user exist or not

        boolean userexists = false;

        for(User User :  users){
            if (User.getUserid() == userid ){
                userexists = true;
                break;
            }
        }
        if (userexists == false){
            System.out.println("user does not exist!");
            return;
        }

        System.out.println("enter caption:");
        String caption = us.nextLine();

        Post post = new Post(postid, userid, caption, 0);

        posts.add(post);

        fh.savePosts(posts);

        System.out.println("posts created successfully");
    }


}