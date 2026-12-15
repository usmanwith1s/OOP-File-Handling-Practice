import java.util.ArrayList;
public class Main{
    static void main(String[] args) {
        FileHandler fh = new FileHandler();

// Create files
        fh.createFile();

// Create sample users
        ArrayList<User> users = new ArrayList<>();

        users.add(new User(101, "usman", "abc123", 19));
        users.add(new User(102, "ali", "xyz456", 20));

// Save users into file
        fh.saveUsers(users);

// Load users from file
        ArrayList<User> loadedUsers = fh.loadUsers();

// Display loaded users
        for (User user : loadedUsers) {
            user.display();
        }

    }

        }