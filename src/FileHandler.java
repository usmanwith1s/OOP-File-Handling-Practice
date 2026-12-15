import java.io.*;
import java.util.ArrayList;
public class FileHandler {

    public void createFile(){

        try{

            File userFile = new File("data/users.txt");
            File postFile = new File("data/posts.txt");

            userFile.createNewFile(); // ye built in function hai
            postFile.createNewFile();

        }catch (IOException e){
            System.out.println("An error occured creating file");
        }
    }

    public void saveUsers(ArrayList<User> users){
        try{
            FileWriter fw = new FileWriter("data/users.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            for (User user : users) {

                bw.write(user.getUserid() + "," +
                        user.getUsername() + "," +
                        user.getPassword() + "," +
                        user.getAge());

                bw.newLine();
            }

            bw.close();
        }
        catch (IOException e){
            System.out.println("error writing user data ");
        }
    }
    public ArrayList<User> loadUsers() {

        ArrayList<User> users = new ArrayList<>();

        try {

            FileReader fr = new FileReader("data/users.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int userId = Integer.parseInt(data[0]);
                String username = data[1];
                String password = data[2];
                int age = Integer.parseInt(data[3]);

                User user = new User(userId, username, password, age);

                users.add(user);
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error reading user data.");

        }

        return users;
    }
    public void savePosts(ArrayList<Post> posts) {

        try {

            FileWriter fw = new FileWriter("data/posts.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            for (Post post : posts) {

                bw.write(post.getPostID() + "," +
                        post.getUserID() + "," +
                        post.getCaption() + "," +
                        post.getLikes());

                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {

            System.out.println("Error writing post data.");

        }
    }
    public ArrayList<Post> loadPosts() {

        ArrayList<Post> posts = new ArrayList<>();

        try {

            FileReader fr = new FileReader("data/posts.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int postId = Integer.parseInt(data[0]);
                int userId = Integer.parseInt(data[1]);
                String caption = data[2];
                int likes = Integer.parseInt(data[3]);

                Post post = new Post(postId, userId, caption, likes);

                posts.add(post);
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error reading post data.");

        }

        return posts;
    }
}
