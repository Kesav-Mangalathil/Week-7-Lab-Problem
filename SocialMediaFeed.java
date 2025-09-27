import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Post {
    String author;
    String content;
    String time;

    public Post(String author, String content) {
        this.author = author;
        this.content = content;
   
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

  
    public void display() {
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
        System.out.println("Time: " + time);
    }
}


class InstagramPost extends Post {
    int likes;
    String hashtags;

    public InstagramPost(String author, String content, int likes, String hashtags) {
        super(author, content);
        this.likes = likes;
        this.hashtags = hashtags;
    }

    @Override
    public void display() {
        System.out.println("📸 Instagram Post");
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
        System.out.println("Hashtags: " + hashtags);
        System.out.println("❤️ Likes: " + likes);
        System.out.println("Posted on: " + time);
        System.out.println("----------------------------");
    }
}


class TwitterPost extends Post {
    int retweets;

    public TwitterPost(String author, String content, int retweets) {
        super(author, content);
        this.retweets = retweets;
    }

    @Override
    public void display() {
        System.out.println("🐦 Twitter Post");
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
        System.out.println("Character Count: " + content.length());
        System.out.println("🔁 Retweets: " + retweets);
        System.out.println("Posted on: " + time);
        System.out.println("----------------------------");
    }
}


class LinkedInPost extends Post {
    int connections;

    public LinkedInPost(String author, String content, int connections) {
        super(author, content);
        this.connections = connections;
    }

    @Override
    public void display() {
        System.out.println("💼 LinkedIn Post");
        System.out.println("Author: " + author + " | Connections: " + connections);
        System.out.println("Professional Update:");
        System.out.println("\"" + content + "\"");
        System.out.println("Posted on: " + time);
        System.out.println("----------------------------");
    }
}


public class SocialMediaFeed {
    public static void main(String[] args) {
        Post insta = new InstagramPost("Alice", "Enjoying sunset at the beach!", 120, "#sunset #beach #vacation");
        Post twitter = new TwitterPost("Bob", "Just launched my new project today!", 45);
        Post linkedin = new LinkedInPost("Charlie", "Excited to join a new role as Software Engineer at XYZ Corp!", 500);

        
        insta.display();
        twitter.display();
        linkedin.display();
    }
}
