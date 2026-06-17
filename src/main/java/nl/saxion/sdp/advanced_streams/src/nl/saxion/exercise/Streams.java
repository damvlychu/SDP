package nl.saxion.exercise;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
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

    }

    private void loadDatabase() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

        try {
            db = mapper.readValue(new File("db.json"), DB.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
