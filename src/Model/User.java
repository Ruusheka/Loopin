package Model;

import java.util.ArrayList;

public class User {
    private int ID;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private ArrayList <Post> posts;
    private ArrayList <Comment> comments;
    private ArrayList<Integer> likesIDs;
    private ArrayList <Integer> friendsIDs;

    public User() {
        posts = new ArrayList<>();
        comments = new ArrayList<>();
        likesIDs = new ArrayList<>();
        friendsIDs = new ArrayList<>();
    }
    // 🔥 FIX: ADDED 4-ARGUMENT CONSTRUCTOR for Welcome.java
    public User(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        posts = new ArrayList<>();
        comments = new ArrayList<>();
        likesIDs = new ArrayList<>();
        friendsIDs = new ArrayList<>();
    }

    public int getID(){
        return ID;
    }

    public void setID(int ID){
        this.ID=ID;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName=lastName;
    }

    public String getName(){
        return firstName+" "+lastName;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public ArrayList <Post> getPosts(){
        return posts;
    }

    public void setPosts(ArrayList <Post> posts){
        this.posts=posts;
    }

    public ArrayList <Comment> getComments(){
        return comments;
    }

    public void setComments(ArrayList <Comment> comments){
        this.comments=comments;
    }

    public ArrayList<Integer> getLikesIDs(){
        return likesIDs;
    }

    public void setLikesIDs(ArrayList<Integer> likesIDs){
        this.likesIDs=likesIDs;
    }

    // 🔥 FIX: Renamed 'liked' to 'hasLiked' to match Post.java usage
    public boolean hasLiked(Post p){ 
        return likesIDs.contains(p.getID());
    }

    public void like(Post p){
        likesIDs.add(p.getID());
    }

    public void dislike(Post p){
        likesIDs.remove((Integer)p.getID());
    }

    public void setFriends(ArrayList <User> friends){
        friendsIDs = new ArrayList<>();
        for(User u: friends){
            friendsIDs.add(u.getID());
        }
    }

    public void setFriendsIDS(ArrayList<Integer> friendsIDs){
        this.friendsIDs=friendsIDs;
    }

    public ArrayList<Integer> getFriendsIDs(){
        return friendsIDs;
    }

    public boolean isFriend(User u){
        return friendsIDs.contains(u.getID());
    }

    public void addFriend(User f){
        friendsIDs.add(f.getID());
    }

    public void removeFriend(User f){
        friendsIDs.remove((Integer)f.getID());
    }
}