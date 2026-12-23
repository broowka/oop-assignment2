# Assignment 2: Vehicle Management System

## A. Project Overview

This console application models a small vehicle fleet. It stores different types of vehicles, assigns drivers to them, and processes all vehicles through one array.

| Concept | Where it is used |
|---|---|
| Abstraction | `Vehicle` is an abstract class. It declares `startEngine()` and `stopEngine()` without a body. |
| Inheritance | `Car`, `Motorcycle` and `Truck` extend `Vehicle`. `ElectricCar` extends `Car`. |
| Composition | Each `Vehicle` has a `Driver` object as one of its fields. |
| Aggregation | One `Driver` can be shared by several vehicles and exists independently of them. |

In strict UML terms, a part in a composition belongs to only one owner. Here a driver can be shared, so the class diagram shows the relationship as aggregation (an empty diamond). The word "composition" is used in the sense of the assignment: a vehicle *has a* driver.

## B. Class Hierarchy

```text
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck

Driver (associated with Vehicle)
```

![UML class diagram](docs/uml-diagram.png)

### Superclass and subclasses

- **`Vehicle`** stores `brand`, `year` and the assigned `Driver`. It contains the code common to all vehicles.
- **`Car`** adds `doors` and `fuelType`.
- **`Motorcycle`** adds `hasSidecar`.
- **`Truck`** adds `capacity` (in tons) and `numAxles`.
- **`ElectricCar`** adds `batteryKwh`. It is a bonus class that shows multi-level inheritance: `Car` is its direct superclass and `Vehicle` is its indirect superclass.

Every subclass constructor calls `super(...)` first. For `ElectricCar` the chain is `ElectricCar` → `Car` → `Vehicle`.

### Overridden methods

| Method | In `Vehicle` | In the subclasses |
|---|---|---|
| `startEngine()` | abstract | Each class prints its own way of starting |
| `stopEngine()` | abstract | Each class prints its own way of stopping |
| `displayInfo()` | prints brand and year | Calls `super.displayInfo()`, then prints the additional fields |

### Access modifiers

| Modifier | Used for | Reason |
|---|---|---|
| `private` | Subclass fields, all `Driver` fields, `driver` in `Vehicle` | Data is changed only by its own class |
| `protected` | `brand` and `year` in `Vehicle` | Subclasses use them directly in their messages |
| default | `addVehicle()` and `removeVehicle()` in `Driver` | Only `Vehicle.setDriver()` should call them, from the same package |
| `public` | Constructors, getters and display methods | They form the interface used by `Main` |

### Null handling

- A missing brand, fuel type, driver name or license number is replaced with `Unknown`.
- A vehicle without a driver prints `No driver assigned`.
- `setDriver(null)` removes the current driver.
- The loops in `Main` skip empty array elements.

## C. Instructions to Compile and Run

JDK 11 or newer is required.

```bash
cd src
javac *.java
java Main
```

To run the program and the tests from the project root and keep the compiled files in a separate folder:

```bash
javac -d out src/*.java test/*.java
java -cp out Main
java -cp out VehicleSystemTest
```

## D. Screenshots

### Program output

![Program output](docs/screenshots/program-output.png)

### Test output

The tests check each subclass separately, constructor chaining, driver assignment, null handling and array processing.

![Test output](docs/screenshots/test-output.png)

## E. Reflection

Inheritance simplified the design because the brand, the year and the driver logic are written only once, in `Vehicle`. Each subclass contains only what makes it different, and adding `ElectricCar` did not require any changes to the existing classes. Method overriding made it possible to customize behavior without checking the vehicle type. The loop in `Main` calls `startEngine()` on a `Vehicle` reference, and Java selects the correct version at run time. Overriding `displayInfo()` together with `super.displayInfo()` was also useful, since the common part of the output did not have to be repeated.

The main challenge was choosing between `private`, `protected` and default access. Making `brand` and `year` protected keeps the subclass code short, but it also means that any subclass, and any class in the same package, can change them. For this reason the `driver` field stayed private and can only be changed through `setDriver()`, which updates both the vehicle and the driver. The methods `addVehicle()` and `removeVehicle()` have default access because `Vehicle` needs them. However, all classes in this project are in one package, so `Main` could technically call them too. Placing the classes in separate packages would give stricter protection.
