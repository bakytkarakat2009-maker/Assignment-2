# Vehicle Management System

## A. Project Overview

The **Vehicle Management System** is a Java console application created for Assignment 2: Object-Oriented Programming — Inheritance and Abstraction. It represents three vehicle types (cars, motorcycles, and trucks), starts and stops their engines, displays their details, and shows the information of each assigned driver.

The project demonstrates:
- **Abstraction** through the abstract `Vehicle` superclass and its abstract engine methods.
- **Inheritance** through `Car`, `Motorcycle`, and `Truck`, which extend `Vehicle`.
- **Method overriding** because each subclass implements its own `startEngine()` and `stopEngine()` methods and overrides `displayInfo()`.
- **Polymorphism** because a `Vehicle[]` array stores objects of different subclasses and the loop calls their overridden methods.
- **Driver–Vehicle association** through the `Driver` reference stored in each vehicle.
- **Encapsulation** through private fields and public methods that provide controlled access.

## B. Class Hierarchy

```text
                 Vehicle (abstract)
                /       |        \
              Car   Motorcycle   Truck
```

### Vehicle
`Vehicle` is the abstract superclass. It stores the common `brand` and `year` fields and a reference to the assigned `Driver`. Its constructor initializes the brand and year. It declares `startEngine()` and `stopEngine()` as abstract methods, so every concrete vehicle subclass must implement them. The concrete `displayInfo()` method prints shared vehicle information.

### Car
`Car` extends `Vehicle` and adds `doors` and `fuelType`. Its constructor calls `super(brand, year)` to initialize inherited fields. It overrides the engine methods and `displayInfo()` with car-specific behavior.

### Motorcycle
`Motorcycle` extends `Vehicle` and adds the boolean field `hasSidecar`. It calls the superclass constructor with `super(brand, year)` and overrides the engine methods and `displayInfo()`.

### Truck
`Truck` extends `Vehicle` and adds `capacity` and `numAxles`. It also uses `super(brand, year)` and overrides the engine methods and `displayInfo()`.

### Driver
`Driver` stores a driver's `name` and `licenseNumber`. Its `displayDriverInfo()` method prints these details. The same Driver object is assigned to the Toyota car and Volvo truck.

### Overridden methods
`startEngine()` and `stopEngine()` are abstract in `Vehicle` and implemented in each subclass. `displayInfo()` is a concrete method in `Vehicle`; each subclass overrides it, calls `super.displayInfo()`, and then prints its own additional fields. The `@Override` annotation helps the compiler verify that a method correctly overrides a parent-class method.

### Access modifiers
- `private` protects fields such as `brand`, `doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`, `name`, and `licenseNumber` from direct access outside their classes.
- `protected` is used for `year`, making it accessible to subclasses and classes in the same package.
- `public` is used for constructors and methods that need to be called from other classes, including getters, setters, and the engine methods.
- **Default (package-private)** access is demonstrated by `getVehicleCategory()` in `Vehicle`. It has no explicit access modifier, so it can be accessed by classes in the same package but not by classes in other packages.

### Composition and aggregation
The assignment describes both composition and aggregation. These relationships are related but have different ownership meanings:

- **Composition** is a strong whole–part relationship: the owner controls the lifetime of the contained object. In a strict composition design, a vehicle would create and own its Driver object, and that Driver would not be shared with another vehicle.
- **Aggregation** is a weaker association: an existing Driver object can be shared by multiple vehicles.

This implementation uses a `Driver` reference in `Vehicle` and assigns the same `driver1` object to both the Toyota car and Volvo truck. Therefore, the working code demonstrates **aggregation**. It does not claim that the same shared reference is composition. This distinction is important because the two ownership rules cannot both describe the same shared Driver reference at the same time. Driver information is checked for `null` before it is displayed.

## C. Instructions to Compile and Run

Requirements: Java JDK installed and available in the terminal as `javac` and `java`.

From the project root directory, run:

```bash
javac src/*.java
java -cp src Main
```

The first command compiles all Java source files. The second command runs the `Main` class. Compiled `.class` files are ignored by `.gitignore`.

## D. Screenshots / Program Output

The console output demonstrates all three vehicle types, their engine start/stop messages, vehicle details, and assigned driver information. The raw output is also saved in [`program-output.txt`](docs/screenshots/program-output.txt).

![Program console output](docs/screenshots/program-output.svg)

![Vehicle Management System class diagram](docs/uml-diagram.svg)

## E. Reflection

Inheritance simplified the design because the common information and behavior of all vehicles are defined once in the abstract `Vehicle` class. The `Car`, `Motorcycle`, and `Truck` classes reuse this shared structure and only add their own specific fields and behavior. This avoids repeating common code in every class. The `Vehicle[]` array also makes it possible to process different vehicle types with one loop.

Method overriding helped customize engine behavior for each vehicle type while keeping a consistent method structure. The `super` keyword was useful for calling the parent constructor and reusing the parent version of `displayInfo()`. One challenge was choosing access modifiers. Private fields protect data, protected members allow access from subclasses, and a default-access method is available only inside the same package. Another important design consideration was the difference between composition and aggregation: because the same Driver object is assigned to more than one vehicle, this implementation demonstrates aggregation rather than exclusive ownership (composition).

## Testing

The following checks were performed:

1. Compiled all source files with `javac src/*.java`.
2. Ran `Main` and verified that Car, Motorcycle, and Truck objects were processed.
3. Verified that each subclass uses its own `startEngine()` and `stopEngine()` implementation.
4. Verified that the `Vehicle[]` array stores all three vehicle types and that the loop calls the overridden methods.
5. Verified that the same Driver object can be displayed for more than one vehicle.
6. Verified that driver information is displayed only when a driver is assigned.
7. Added a package-private method to demonstrate the default access modifier.

## GitHub Workflow

The `main` branch contains the working release. The following feature branches are used to organize the project work:

- `feature/vehicle` — Vehicle superclass and vehicle subclasses.
- `feature/driver` — Driver class and driver–vehicle association.
- `feature/main` — main program and vehicle array processing.
- `feature/docs` — README, screenshots, and UML documentation.

## Repository Structure

```text
Assignment-2/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   ├── program-output.svg
│   │   └── program-output.txt
│   └── uml-diagram.svg
├── README.md
└── .gitignore
```
