package movieflix;

import java.util.HashSet;
import java.util.Set;

public class User implements Observer {

    private String name;
    private Set<Genre> favoriteGenres;

    public User(String name) {

        this.name = name;
        this.favoriteGenres = new HashSet<>();
    }

    public void addFavoriteGenre(
            Subject subject, Genre genre) {

        if (favoriteGenres.add(genre)) {
            subject.subscribe(genre, this);
        }
    }

    public void removeFavoriteGenre(
            Subject subject, Genre genre) {

        if (favoriteGenres.remove(genre)) {
            subject.unsubscribe(genre, this);
        }
    }

    @Override
    public void update(Movie movie) {

        System.out.println(
            "Notification for " + name
            + ": New movie uploaded - "
            + movie.getName()
            + " (Genre: " + movie.getGenre() + ")"
        );
    }
}