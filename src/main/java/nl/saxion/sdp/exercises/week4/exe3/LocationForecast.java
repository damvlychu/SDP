package nl.saxion.sdp.exercises.week4.exe3;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;

public class LocationForecast implements Serializable {
    private String location;
    private List<DayForecast> forecast;

    public LocationForecast() {}

    @JsonCreator
    public LocationForecast(
        @JsonProperty("location") String location,
        @JsonProperty("forecast") List<DayForecast> forecast
    ) {
        this.location = location;
        this.forecast = forecast;
    }

    public String getLocation() { return location; }
    public List<DayForecast> getForecast() { return forecast; }
}
