public class Post {
// post info

    private int postID;
    private int userID;
    private String caption;
    private int likes;

    //constructor


    public Post(int postID, int userID, String caption, int likes){
        this.postID = postID;
        this.userID = userID;
        this.caption = caption;
        this.likes = likes;

    }

    //gettes
    public int getPostID(){
        return postID;
    }

    public int getUserID(){
        return userID;
    }
    public int getLikes(){
        return likes;
    }

    public String getCaption(){
        return caption;
    }

    //display post info

    public void display(){
        System.out.println("post id: " + postID);
        System.out.println("user id: " + userID);
        System.out.println("caption : " + caption);
        System.out.println("likes: " + likes);
    }

}
