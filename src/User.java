public class User {



//user information
private int userid;
private String username;
private String password;
private int age;

//constructor

    public User(int userid, String username, String password, int age ){

        this.userid = userid;
        this.username = username;
        this.password = password;
        this.age = age;

    }

    //getter


    public int getUserid(){
        return userid;
    }

    public String getUsername(){
        return username;
    }
    public int getAge(){
        return age;

    }
    public String getPassword() {
    return password;
    }

    // display user information

    public void display(){

        System.out.println("id: "+ username
        +"User name : " + username +
                "Age: " + age);
    }


}
