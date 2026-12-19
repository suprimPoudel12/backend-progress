// package miniProject(Vehicle Rental System);

abstract class Vehicle {
    private String brand;
    private double dailyRate;
    private boolean available;

    Vehicle(String brand, double dailyRate) {
        this.brand = brand;
        this.dailyRate = dailyRate;
        this.available = true;
        if (this.dailyRate < 0) {
            this.dailyRate = 0;
        }

    }

    public String getBrand() {
        return brand;
    }

    public double getDailyRate() {
        return dailyRate;

    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    abstract double calculateRentalCost(int days);

}

interface Insurable {
    double calculateInsurance(int days);
}

class Car extends Vehicle implements Insurable {
    private boolean hasAC;

    Car(String brand, double dailyRate, boolean hasAC) {
        super(brand, dailyRate);

        this.hasAC = hasAC;
    }

    @Override
    public double calculateRentalCost(int days) {
        double total = getDailyRate() * days;
        if (hasAC) {
            total += 500 * days;
        }
        return total;

    }

    @Override
    public double calculateInsurance(int days) {
        return 200 * days;

    }

}

class Bike extends Vehicle {
    private int engineCC;

    Bike(String brand, double dailyRate, int engineCC) {
        super(brand, dailyRate);
        this.engineCC = engineCC;

    }

    @Override
    public double calculateRentalCost(int days) {
        double total = getDailyRate() * days;
        if (days >= 5) {
            total = total * 0.9;

        }
        return total;
    }
}

public class RentalWorkshop {

    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Car("Maruti", 2000, false),
                new Car("Toyota", 5000, true),
                new Car("RangeRover", 7000, true),
                new Bike("Honda", 1000, 155)

        };
        int days = 5;
        double grandTotal = 0;
        for (Vehicle v : fleet) {
            double rent = v.calculateRentalCost(days);
            System.out.println("Brand: " + v.getBrand());
            System.out.println("Available: " + v.isAvailable());
            System.out.println("Rent: " + rent);
            grandTotal += rent;

        }
        System.out.println("Grand total: " + grandTotal);

    }

}
