package nl.saxion.sdp.week1.carTest;

import java.sql.SQLOutput;

public class Car {
    private String brand;
    private String licensePlate;
    private int tankSize;
    private int currentTankCapacity;
    private int consumption;
    private int mileage;


    public Car(String brand, String licensePlate, int tankSize, int consumption) {
        this.brand = brand;
        this.licensePlate = licensePlate;
        this.tankSize = tankSize;
        this.consumption = consumption;
        this.mileage = 0;
        this.currentTankCapacity = tankSize;
    }

    public String getBrand() {
        return brand;
    }


    public String getLicensePlate() {
        return licensePlate;
    }


    public int getTankSize() {
        return tankSize;
    }

    public int getCurrentTankCapacity() {
        return currentTankCapacity;
    }

    public void setCurrentTankCapacity(int currentTankCapacity) {
        this.currentTankCapacity = currentTankCapacity;
    }

    public int getConsumption() {
        return consumption;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
    public void drive (int km) {
        int maxKm = (currentTankCapacity *100) / consumption ;
        if (km > maxKm) {
            System.out.println("Cannot drive " + km + " km");
        }else {
            this.mileage += km;
            currentTankCapacity -= ((consumption * km) / 100);
            System.out.println("Driving " + km + " km, brmbrmbrmbrmbrm");
        }

    }
    public void fuel (int liters){
        if (liters + currentTankCapacity > tankSize) {
            int maxLiters = tankSize - currentTankCapacity;
            System.out.println("Cant overfill the tank! Max liters: " + maxLiters);
        } else {
          currentTankCapacity += liters;
            System.out.println("Succesfully refiled the car new capacity is: " + currentTankCapacity);
        }
    }

    @Override
    public String toString() {
        return brand + " (" + licensePlate + ") " + " Capacity: " + currentTankCapacity + " liters " + mileage + "km";
    }
}
