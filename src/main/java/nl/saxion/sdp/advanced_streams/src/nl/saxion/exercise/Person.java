package nl.saxion.sdp.advanced_streams.src.nl.saxion.exercise;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import java.util.UUID;

@JsonIdentityInfo(generator= ObjectIdGenerators.PropertyGenerator.class, property="id")
public class Person {
    private String firstname;
    private String lastname;
    private UUID id;

    @JsonCreator
    public Person(@JsonProperty("firstname")String firstname, @JsonProperty("lastname")String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
        this.id = UUID.randomUUID();
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", id=" + id +
                '}';
    }
}
