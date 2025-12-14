package software.ulpgc.kata4.application;

import software.ulpgc.kata4.architecture.Model.Movie;

public interface MovieParser {
    Movie from(String movieString);
}
