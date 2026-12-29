/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package movieflix;

/**
 *
 * @author Administrator
 */

import java.util.EnumMap; 

import java.util.Map; 

 


public class MovieFlix extends Subject {

    public MovieFlix() {

        super();
    }

    // Upload a new movie
    public void uploadMovie(Movie movie) {

        System.out.println(
            "\nUploading: " + movie.getName()
        );

        notifyObservers(movie);
    }
}