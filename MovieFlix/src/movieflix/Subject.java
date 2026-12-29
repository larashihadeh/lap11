/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package movieflix;

/**
 *
 * @author Administrator
 */

import java.util.*;

public abstract class Subject {

    private Map<Genre, Set<Observer>> subscribers;

    public Subject() {

        subscribers = new EnumMap<>(Genre.class);

        for (Genre genre : Genre.values()) {
            subscribers.put(genre, new HashSet<>());
        }
    }

    public void subscribe(Genre genre, Observer observer) {

        subscribers.get(genre).add(observer);
    }

    public void unsubscribe(Genre genre, Observer observer) {

        subscribers.get(genre).remove(observer);
    }

    public void notifyObservers(Movie movie) {

        Set<Observer> observers =
                subscribers.get(movie.getGenre());

        for (Observer observer : observers) {
            observer.update(movie);
        }
    }
}