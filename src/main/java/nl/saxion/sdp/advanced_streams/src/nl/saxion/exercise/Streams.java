package nl.saxion.sdp.advanced_streams.src.nl.saxion.exercise;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {

    private DB db;

    public static void main(String[] args) {
        Streams s = new Streams();
        s.loadDatabase();
        s.query();
    }

    private void query() {
        //TODO write your queries here
        // You can make use of the db.movies, db.rentals and db.persons lists.
        try {
            getMoviesRentedAfterDate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void showMinDurationMovie(){
        System.out.println(db.movies.stream().min(Comparator.comparing(Movie::getDuration)));
    }
    public void showLongMovies(){
        List<Movie> movieList = db.movies.stream().filter(a -> a.getDuration()>120).toList();
        for (Movie movie : movieList) {
            System.out.println(movie);
        }
    }
    public void showTwoLongestMovies(){
        db.movies.stream().filter(a -> a.getDuration()>120).limit(2).forEach(System.out::println);
    }
    public void showAllDurationsInHours(){
        db.movies.stream().filter(a -> a.getDuration()>120).mapToDouble(movie -> movie.getDuration() / 60.0).forEach(System.out::println);
    }

    public void sumAllDurations(){
        System.out.println(db.movies.stream().mapToInt(movie -> movie.getDuration()).sum());
    }
    public void mapToMap(){
        db.movies.stream().collect(Collectors.toMap(Movie::getName, Movie::getDuration));
    }
    public void showAllRentalMoviesWhereDurationGreaterThan120(){
        db.rentals.stream().filter(rental -> rental.getMovies().stream().mapToInt(Movie::getDuration).sum() > 120).forEach(System.out::println);
    }
    public void getMoviesRentedAfterDate() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date targetDate = sdf.parse("2020-11-30");

        List<Rental> rentals = db.rentals.stream()
                .filter(rental -> rental.getDate().after(targetDate))
                .toList();

        rentals.forEach(System.out::println);
    }
    private void loadDatabase() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

        try {
            db = mapper.readValue(new File("/Users/edgaario/Desktop/UnikasQ4/sdp2026/src/main/java/nl/saxion/sdp/advanced_streams/db.json"),
                    DB.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
