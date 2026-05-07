package CarTest;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import nl.saxion.sdp.week1.carTest.Car;

public class MainCarTest {

    @Test
    public void testCarDrivingSim() {
        Car car = new Car("Ford","1234-AC",50,7);
        car.drive(7000);
        fail("CantDrive");
    }
}
