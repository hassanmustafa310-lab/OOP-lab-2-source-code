import java.util.Scanner;

class Car {
    String brand;
    String model;
    int year;
    double mileage;

    void showCarDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Mileage: " + mileage);
    }

    int calculateCarAge() {
        return 2026 - year;
    }

    boolean isVintageCar() {
        return calculateCarAge() > 25;
    }

    void updateMileage(double newMileage) {
        if (newMileage >= mileage) {
            mileage = newMileage;
        } else {
            System.out.println("Error: New mileage cannot be less than current mileage.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.model = "Grande";
        car1.year = 2015;
        car1.mileage = 50000.0;

        Car car2 = new Car();
        car2.brand = "Chevrolet";
        car2.model = "Camaro";
        car2.year = 1967;
        car2.mileage = 120000.0;

        System.out.println("--- Car 1 Info ---");
        car1.showCarDetails();
        System.out.println("Age: " + car1.calculateCarAge());
        System.out.println("Vintage: " + car1.isVintageCar());
        car1.updateMileage(55000.5);
        System.out.println("Updated Mileage: " + car1.mileage);

        System.out.println("\n--- Car 2 Info ---");
        car2.showCarDetails();
        System.out.println("Age: " + car2.calculateCarAge());
        System.out.println("Vintage: " + car2.isVintageCar());
    }
}