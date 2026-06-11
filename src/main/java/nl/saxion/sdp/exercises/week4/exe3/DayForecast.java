package nl.saxion.sdp.exercises.week4.exe3;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class DayForecast implements Serializable {
    private String location;
    private String day;
    private double temperature;
    private String condition;

    public DayForecast() {}

    public String getDay() {
        return day;
    }

    public String getLocation() {
        return location;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getCondition() {
        return condition;
    }


    @JsonCreator
    public DayForecast(
        @JsonProperty("day") String day,
        @JsonProperty("temperature") double temperature,
        @JsonProperty("condition") String condition
    ) {
        this.day = day;
        this.temperature = temperature;
        this.condition = condition;
    }
}
