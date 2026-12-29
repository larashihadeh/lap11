/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieflix;

/**
 *
 * @author Administrator
 */



public class Main {

    public static void main(String[] args) {

        // Create MovieFlix
        MovieFlix movieFlix = new MovieFlix();

        // Create users
        User sara = new User("Sara");
        User ali = new User("Ali");
        User lara = new User("Lara");

        // Set favorite genres
        sara.addFavoriteGenre(movieFlix, Genre.THRILLER);
        sara.addFavoriteGenre(movieFlix, Genre.HORROR);

        ali.addFavoriteGenre(movieFlix, Genre.COMEDY);

        lara.addFavoriteGenre(movieFlix, Genre.HORROR);
        lara.addFavoriteGenre(movieFlix, Genre.COMEDY);

        // Upload movies
        movieFlix.uploadMovie(
            new Movie("The Silent House", Genre.HORROR)
        );

        movieFlix.uploadMovie(
            new Movie("Funny Days", Genre.COMEDY)
        );

        // Update Sara's preferences
        sara.removeFavoriteGenre(movieFlix, Genre.HORROR);

        // Upload more movies
        movieFlix.uploadMovie(
            new Movie("Midnight Chase", Genre.THRILLER)
        );

        movieFlix.uploadMovie(
            new Movie("Dark Room", Genre.HORROR)
        );
    }
}