# Vehicle Management System

## Project Description
The Vehicle Management System is a simple Java-based project that demonstrates Object-Oriented Programming (OOP) concepts such as Inheritance, Polymorphism, Constructors, Method Overriding, and Encapsulation basics.

The system manages different types of vehicles, including Cars, Bikes, and Trucks. It displays vehicle information and calculates the estimated fuel required for a given travel distance.

## Features
- Manage different vehicle types (Car, Bike, Truck).
- Store common vehicle details such as brand, model, speed, and mileage.
- Display vehicle-specific information.
- Calculate estimated fuel consumption based on distance and mileage.
- Use inheritance to reuse common vehicle properties and methods.
- Use method overriding to display details specific to each vehicle.
- Use a Vehicle array to manage multiple vehicle objects.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Eclipse IDE

## OOP Concepts Used
1. **Inheritance:** Car, Bike, and Truck inherit properties and methods from the Vehicle parent class.
2. **Polymorphism:** The overridden displayDetails() method behaves differently for each vehicle.
3. **Method Overriding:** Child classes provide their own implementation of displayDetails().
4. **Constructors:** Used to initialize vehicle details.
5. **Arrays:** A Vehicle array stores different vehicle objects.
6. **super Keyword:** Used to call the parent class constructor and method.

## Vehicle Details

| Vehicle | Brand | Model | Mileage |
|---|---|---|---|
| Car | Hyundai | i20 | 15 km/l |
| Bike | Yamaha | FZ | 45 km/l |
| Truck | Tata | 407 | 8 km/l |

## Fuel Calculation

The system calculates fuel required using:

**Fuel Required = Distance / Mileage**

Example:

For a distance of 100 km and mileage of 15 km/l:

Fuel Required = 100 / 15 = 6.67 litres

## How to Run
1. Clone or download this repository.
2. Open Eclipse IDE.
3. Create or import a Java project.
4. Add the `Vehicle_managementSystem.java` file.
5. Run the `Vehicle_managementSystem` class.
6. View the vehicle details and estimated fuel consumption in the console.

## Sample Output

```text
VEHICLE FLEET MANAGEMENT
Trip Distance: 100.0 km

--- CAR ---
Brand: Hyundai
Model: i20
Speed: 180.0 km/h
Mileage: 15.0 km/l
Seats: 5
Estimated Fuel: 6.67 litres

--- BIKE ---
Brand: Yamaha
Model: FZ
Speed: 120.0 km/h
Mileage: 45.0 km/l
Engine: 150 CC
Estimated Fuel: 2.22 litres

--- TRUCK ---
Brand: Tata
Model: 407
Speed: 100.0 km/h
Mileage: 8.0 km/l
Load Capacity: 4.5 tons
Estimated Fuel: 12.50 litres
```

## Author
Pranav Deo

## License
This project is created for educational and learning purposes.
