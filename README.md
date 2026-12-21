# Assignment 2 - Vehicle Management System

**Student:** Arsen Atoshev  
**Group:** BDA_2606  
**Course:** Object-Oriented Programming

## 1. Project Overview

This project is a simple Vehicle Management System developed in Java.
The main purpose is to demonstrate the principles of object-oriented
programming, including inheritance, abstraction, encapsulation,
aggregation and polymorphism.

The program creates different types of vehicles, assigns a driver
to them and displays information using an array and a loop.

## 2. Class Hierarchy

### Vehicle
An abstract superclass that contains common fields and methods
for all vehicles.

Fields:
- brand (String)
- year (int)
- driver (Driver)

Methods:
- StartEngine()
- StopEngine()
- displayInfo()
- SetDriver()
- ShowDriver()

### car
Inherits from Vehicle and contains additional fields:
- doors (int)
- fuelType (String)

### motorcycle
Inherits from Vehicle and contains:
- hasSidecar (boolean)

### Truck
Inherits from Vehicle and contains:
- capacity (double)
- numAxles (int)

### Driver
Stores information about a driver:
- Name (String)
- LicenseNumber (String)

### Main
Creates objects, assigns drivers and processes vehicles
using an array and a for-each loop.

## 3. OOP Principles

### Inheritance
The car, motorcycle and Truck classes inherit common
functionality from the Vehicle superclass.

### Abstraction
Vehicle is an abstract class that defines abstract methods
for starting and stopping engines.

### Method Overriding
Each subclass provides its own implementation of
StartEngine() and StopEngine() using @Override.

### Encapsulation
Private fields protect data from direct external access.
Public methods provide controlled access to object behaviour.

### Aggregation
A Driver object can be assigned to multiple vehicles.
The driver exists independently of the vehicles.

### Composition
Composition implies strong ownership between objects.
The current implementation uses aggregation because
the same driver can be shared between multiple vehicles.

### Polymorphism
A Vehicle array stores different types of vehicles.
The correct overridden methods are called depending on
the actual object type.

## 4. Access Modifiers

- public - allows access from other classes.
- private - restricts access to the declaring class.
- protected - allows access within the same package
  and through inheritance under Java access rules.
- default - allows access within the same package.

The project mainly uses public and private modifiers.

## 5. How to Compile and Run

Open the terminal in the project directory.

```bash
cd src
javac *.java
java Main
```

## 6. Program Output

![Program Output](docs/screenshots/output.png)


![Program Output](docs/screenshots/output1.png)

## 7. Reflection

Inheritance helped me reduce repeated code by placing
common fields and methods inside the Vehicle class.
I also learned how to use the super keyword to call
the constructor of the parent class.

Method overriding allowed me to implement different
engine behaviours for each vehicle. One of the challenges
was understanding access modifiers, especially the difference
between private, protected and default access.
This project helped me understand how different classes
can work together in one program.