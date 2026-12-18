
public class Vehicle_managementSystem {

    // Parent class
    static class Vehicle {
        String brand;
        String model;
        double speed;
        double mileage;

        // Constructor
        Vehicle(String brand, String model,
                double speed, double mileage) {

            this.brand = brand;
            this.model = model;
            this.speed = speed;
            this.mileage = mileage;
        }

        // Calculate fuel required for a trip
        double calculateFuel(double distance) {
            return distance / mileage;
        }

        // Display common vehicle details
        void displayDetails() {
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Speed: " + speed + " km/h");
            System.out.println("Mileage: " + mileage + " km/l");
        }
    }

    // Child class Car
    static class Car extends Vehicle {
        int seats;

        Car(String brand, String model, double speed,
            double mileage, int seats) {

            super(brand, model, speed, mileage);
            this.seats = seats;
        }

        @Override
        void displayDetails() {
            System.out.println("\n--- CAR ---");
            super.displayDetails();
            System.out.println("Seats: " + seats);
        }
    }

    // Child class Bike
    static class Bike extends Vehicle {
        int engineCC;

        Bike(String brand, String model, double speed,
             double mileage, int engineCC) {

            super(brand, model, speed, mileage);
            this.engineCC = engineCC;
        }

        @Override
        void displayDetails() {
            System.out.println("\n--- BIKE ---");
            super.displayDetails();
            System.out.println("Engine: " + engineCC + " CC");
        }
    }

    // Child class Truck
    static class Truck extends Vehicle {
        double loadCapacity;

        Truck(String brand, String model, double speed,
              double mileage, double loadCapacity) {

            super(brand, model, speed, mileage);
            this.loadCapacity = loadCapacity;
        }

        @Override
        void displayDetails() {
            System.out.println("\n--- TRUCK ---");
            super.displayDetails();
            System.out.println("Load Capacity: "
                    + loadCapacity + " tons");
        }
    }

    // Main method
    public static void main(String[] args) {

        Car car = new Car(
                "Hyundai", "i20", 180, 15, 5);

        Bike bike = new Bike(
                "Yamaha", "FZ", 120, 45, 150);

        Truck truck = new Truck(
                "Tata", "407", 100, 8, 4.5);

        // Store all vehicles in one array
        Vehicle[] fleet = {car, bike, truck};

        double distance = 100;

        System.out.println("VEHICLE FLEET MANAGEMENT");
        System.out.println("Trip Distance: "
                + distance + " km");

        // Display details and fuel for each vehicle
        for (Vehicle v : fleet) {

            v.displayDetails();

            double fuel = v.calculateFuel(distance);

            System.out.printf(
                    "Estimated Fuel: %.2f litres%n", fuel);
        }
    }
}
