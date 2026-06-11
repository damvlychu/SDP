package nl.saxion.sdp.exercises.week4.exe3;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<LocationForecast> forecasts = mapper.readValue(new FileInputStream("resources/forcast.json"), new TypeReference<List<LocationForecast>>() {});
        getForecastByDay(forecasts);

    }
    public static void getForecastByDay(List<LocationForecast> forecasts) {
        Scanner scanner = new Scanner(System.in);
        LocationForecast specforecast = new LocationForecast();
        System.out.println("Enter for what city:");
        String city = scanner.nextLine();
        for (LocationForecast location : forecasts) {
            if (location.getLocation().equalsIgnoreCase(city)) {
                specforecast = location;
            }
        }
        List<DayForecast> dayForecasts = specforecast.getForecast();
        double avg = 0.0;
        for (DayForecast dayForecast : dayForecasts) {
            avg += dayForecast.getTemperature();
        }
        avg = avg / dayForecasts.size();
        System.out.println("The average temperature is " + avg);

    }


}
