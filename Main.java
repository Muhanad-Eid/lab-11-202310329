import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum Genre { THRILLER, HORROR, COMEDY }

class Movie {
    private String name;
    private Genre genre;

    public Movie(String name, Genre genre) {
        this.name = name;
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public Genre getGenre() {
        return genre;
    }
}

// Observer
interface Observer {
    void update(Movie movie);
}

// Concrete observer
class User implements Observer {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void update(Movie movie) {
        System.out.println(name + " got a notification: " + movie.getName() + " (" + movie.getGenre() + ")");
    }
}

// Subject
class MovieFlix {
    // Each genre has its own list of users
    private Map<Genre, List<Observer>> users = new HashMap<>();

    public MovieFlix() {
        for (Genre genre : Genre.values()) {
            users.put(genre, new ArrayList<>());
        }
    }

    public void addFavorite(Genre genre, Observer user) {
        if (!users.get(genre).contains(user)) {
            users.get(genre).add(user);
        }
    }

    public void removeFavorite(Genre genre, Observer user) {
        users.get(genre).remove(user);
    }

    public void uploadMovie(Movie movie) {
        System.out.println("New movie: " + movie.getName());
        notifyUsers(movie);
    }

    public void notifyUsers(Movie movie) {
        for (Observer user : users.get(movie.getGenre())) {
            user.update(movie);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MovieFlix movieFlix = new MovieFlix();
        User sara = new User("Sara");
        User omar = new User("Omar");

        movieFlix.addFavorite(Genre.COMEDY, sara);
        movieFlix.addFavorite(Genre.COMEDY, omar);
        movieFlix.addFavorite(Genre.HORROR, omar);

        movieFlix.uploadMovie(new Movie("Office Chaos", Genre.COMEDY));
        movieFlix.uploadMovie(new Movie("The Dark House", Genre.HORROR));

        // Sara changes her favorites
        movieFlix.removeFavorite(Genre.COMEDY, sara);
        movieFlix.uploadMovie(new Movie("Family Trip", Genre.COMEDY));
    }
}
