package nl.saxion.sdp.advanced_streams.src.nl.saxion.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

@JsonIdentityInfo(generator= ObjectIdGenerators.PropertyGenerator.class, property="name")
public class Movie {
    private String name;
    private int duration;

    @JsonCreator
    public Movie(@JsonProperty("name") String name, @JsonProperty("duration") int duration){
        this.name = name;
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "name='" + name +
                '}';
    }
}
