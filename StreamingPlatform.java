
class Content {
    String title;
    String genre;

    public Content(String title, String genre) {
        this.title = title;
        this.genre = genre;
    }

    public void showInfo() {
        System.out.println("Content: " + title + " | Genre: " + genre);
    }
}


class Movie extends Content {
    double rating;
    int duration;
    boolean subtitles;

    public Movie(String title, String genre, double rating, int duration, boolean subtitles) {
        super(title, genre);
        this.rating = rating;
        this.duration = duration;
        this.subtitles = subtitles;
    }

    public void showMovieDetails() {
        System.out.println("Movie: " + title + " | Rating: " + rating + " | Duration: " + duration + " mins | Subtitles: " + (subtitles ? "Yes" : "No"));
    }
}


class TVSeries extends Content {
    int seasons;
    int episodes;

    public TVSeries(String title, String genre, int seasons, int episodes) {
        super(title, genre);
        this.seasons = seasons;
        this.episodes = episodes;
    }

    public void nextEpisode() {
        System.out.println("Next episode suggestion for " + title + " is Episode 1 of Season 1."); // simple example
    }
}


class Documentary extends Content {
    String educationalTags;

    public Documentary(String title, String genre, String educationalTags) {
        super(title, genre);
        this.educationalTags = educationalTags;
    }

    public void relatedContent() {
        System.out.println("Related documentaries for " + title + ": Science, History, Nature.");
    }
}


public class StreamingPlatform {
    public static void main(String[] args) {
        
        Content[] library = {
            new Movie("Inception", "Sci-Fi", 8.8, 148, true),
            new TVSeries("Stranger Things", "Mystery", 4, 34),
            new Documentary("Planet Earth", "Nature", "Wildlife, Environment")
        };

        
        for (Content c : library) {
            c.showInfo();

          
            if (c instanceof Movie) {
                Movie m = (Movie) c; 
                m.showMovieDetails();
            } else if (c instanceof TVSeries) {
                TVSeries t = (TVSeries) c; 
                t.nextEpisode();
            } else if (c instanceof Documentary) {
                Documentary d = (Documentary) c; 
                d.relatedContent();
            }

            System.out.println("-------------------------");
        }
    }
}
