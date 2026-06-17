package nl.saxion.sdp.advanced_streams.src.nl.saxion.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import java.util.Date;
import java.util.List;

@JsonIdentityInfo(generator=ObjectIdGenerators.IntSequenceGenerator.class, property="@id")
public class Rental {
    private Person person;
    private List<Movie> movies;
    private Date date;

    @JsonCreator
    public Rental(@JsonProperty("person") Person person, @JsonProperty("movies")List<Movie> movies,
                  @JsonProperty("date")Date date) {
        this.person = person;
        this.movies = movies;
        this.date = date;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "person=" + person +
                ", movies=" + movies +
                ", date=" + date +
                '}';
    }

    public Date getDate() {
        return date;
    }

    public Person getPerson() {
        return person;
    }
}
