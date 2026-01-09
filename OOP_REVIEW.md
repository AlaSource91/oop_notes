# Object-Oriented Programming (OOP) - Complete Review

## Table of Contents
1. [Core Concepts](#core-concepts)
2. [The Four Pillars of OOP](#the-four-pillars-of-oop)
3. [Classes and Objects](#classes-and-objects)
4. [Encapsulation](#encapsulation)
5. [Inheritance](#inheritance)
6. [Polymorphism](#polymorphism)
7. [Abstraction](#abstraction)
8. [Design Principles](#design-principles)
9. [Design Patterns](#design-patterns)
10. [Best Practices](#best-practices)

---

## Core Concepts

### What is OOP?
Object-Oriented Programming is a programming paradigm based on the concept of "objects" and "classes". It aims to implement real-world entities like inheritance, polymorphism, encapsulation, and abstraction in programming.

### Why OOP?
- **Modularity**: Code organized into logical, self-contained objects
- **Reusability**: Classes and objects can be reused across projects
- **Maintainability**: Easier to update and debug specific classes
- **Scalability**: Can handle large, complex projects
- **Security**: Encapsulation protects data from unauthorized access

---

## The Four Pillars of OOP

### 1. **Encapsulation**
Bundling data (attributes) and methods (functions) into a single unit (class), while hiding internal implementation details.

**Key Points:**
- Data hiding: Use access modifiers (private, protected, public)
- Getters and setters: Controlled access to private data
- Reduces complexity and increases security

**Example:**
```java
public class BankAccount {
    private double balance;  // Hidden data
    
    // Getter
    public double getBalance() {
        return balance;
    }
    
    // Setter with validation
    public void setBalance(double amount) {
        if (amount >= 0) {
            this.balance = amount;
        }
    }
}
```

### 2. **Inheritance**
A mechanism where a new class (child/derived) inherits properties and methods from an existing class (parent/base).

**Key Points:**
- Promotes code reuse
- Establishes a hierarchical relationship
- Child class extends parent class using `extends` keyword
- Can override parent methods

**Example:**
```java
public class Animal {
    public void eat() {
        System.out.println("Eating...");
    }
}

public class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println("Dog is eating...");
    }
}
```

### 3. **Polymorphism**
Ability of objects to take multiple forms. Same method name, different behaviors based on context.

**Types:**
- **Compile-time Polymorphism (Static)**: Method Overloading
- **Runtime Polymorphism (Dynamic)**: Method Overriding

**Method Overloading Example:**
```java
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
}
```

**Method Overriding Example:**
```java
public class Animal {
    public void sound() {
        System.out.println("Animal makes sound");
    }
}

public class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}
```

### 4. **Abstraction**
Hiding complex implementation details and showing only the necessary features of an object.

**Key Points:**
- Abstract classes: Cannot be instantiated; contain abstract methods
- Interfaces: Contract for what methods a class must implement
- Reduces complexity for users

**Abstract Class Example:**
```java
public abstract class Shape {
    abstract void draw();
    abstract double getArea();
}

public class Circle extends Shape {
    private double radius;
    
    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
    
    @Override
    double getArea() {
        return 3.14 * radius * radius;
    }
}
```

**Interface Example:**
```java
public interface Drawable {
    void draw();
}

public class Rectangle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}
```

---

## Classes and Objects

### Classes
A blueprint or template for creating objects. Defines attributes (variables) and behaviors (methods).

### Objects
Instances of a class. Individual entities with their own state and behavior.

**Anatomy of a Class:**
```java
public class Student {
    // Attributes (state)
    private String name;
    private int age;
    private double gpa;
    
    // Constructor
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    
    // Methods (behavior)
    public void study() {
        System.out.println(name + " is studying");
    }
    
    public void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getGPA() {
        return gpa;
    }
}
```

---

## Encapsulation

### Access Modifiers
| Modifier | Same Class | Same Package | Subclass | Other |
|----------|-----------|--------------|----------|-------|
| private | ✓ | ✗ | ✗ | ✗ |
| (default) | ✓ | ✓ | ✗ | ✗ |
| protected | ✓ | ✓ | ✓ | ✗ |
| public | ✓ | ✓ | ✓ | ✓ |

### Best Practices for Encapsulation
1. **Keep fields private** - Prevent direct access
2. **Provide public getters and setters** - Control access
3. **Validate data** - Check values before setting
4. **Immutable objects** - Make final if appropriate

**Example:**
```java
public class Person {
    private String name;
    private int age;
    
    public void setAge(int age) {
        if (age > 0 && age < 150) {
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }
    
    public int getAge() {
        return age;
    }
}
```

---

## Inheritance

### Types of Inheritance

#### 1. Single Inheritance
```java
public class Vehicle {
    public void start() {
        System.out.println("Vehicle starting...");
    }
}

public class Car extends Vehicle {
    public void drive() {
        System.out.println("Car driving...");
    }
}
```

#### 2. Multi-level Inheritance
```java
public class Animal {
}

public class Mammal extends Animal {
}

public class Dog extends Mammal {
}
```

#### 3. Hierarchical Inheritance
```java
public class Animal {
}

public class Dog extends Animal {
}

public class Cat extends Animal {
}

public class Bird extends Animal {
}
```

### Important Keywords

**super:**
```java
public class Parent {
    public void display() {
        System.out.println("Parent display");
    }
}

public class Child extends Parent {
    @Override
    public void display() {
        super.display();  // Call parent method
        System.out.println("Child display");
    }
}
```

**final:**
Prevents a class from being extended or a method from being overridden.
```java
public final class ImmutableClass {
    // Cannot be extended
}

public class Parent {
    public final void criticalMethod() {
        // Cannot be overridden
    }
}
```

---

## Polymorphism

### Static Polymorphism (Compile-time)

**Method Overloading:**
- Same method name, different parameters
- Different return types (must differ in parameters)
- Can be in same class

```java
public class Printer {
    public void print(String text) {
        System.out.println(text);
    }
    
    public void print(int number) {
        System.out.println(number);
    }
    
    public void print(String text, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(text);
        }
    }
}
```

### Dynamic Polymorphism (Runtime)

**Method Overriding:**
- Same method signature in parent and child
- Resolved at runtime based on actual object type

```java
public class Employee {
    public double calculateBonus() {
        return 1000;
    }
}

public class Manager extends Employee {
    @Override
    public double calculateBonus() {
        return 5000;
    }
}

public class Intern extends Employee {
    @Override
    public double calculateBonus() {
        return 500;
    }
}

// Usage
Employee emp1 = new Manager();    // Upcasting
Employee emp2 = new Intern();
System.out.println(emp1.calculateBonus());  // Prints 5000
System.out.println(emp2.calculateBonus());  // Prints 500
```

---

## Abstraction

### Abstract Classes
- Cannot be instantiated
- Can have abstract and concrete methods
- Used to define a template for subclasses
- Can have state (fields) and constructors

```java
public abstract class PaymentMethod {
    protected String accountNumber;
    
    public abstract void processPayment(double amount);
    
    public abstract void refund(double amount);
    
    public void logTransaction() {
        System.out.println("Transaction logged");
    }
}

public class CreditCard extends PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment: " + amount);
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunding to credit card: " + amount);
    }
}
```

### Interfaces
- 100% abstraction (all methods are abstract by default in Java 8-)
- Contract that classes must follow
- No state, only behavior (methods)
- Support multiple implementation

```java
public interface PaymentProcessor {
    void processPayment(double amount);
    void refund(double amount);
}

public interface Loggable {
    void log(String message);
}

public class OnlinePayment implements PaymentProcessor, Loggable {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing: " + amount);
        log("Payment processed");
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunding: " + amount);
        log("Payment refunded");
    }
    
    @Override
    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}
```

### Difference between Abstract Class and Interface

| Feature | Abstract Class | Interface |
|---------|---|---|
| Instantiation | No | No |
| Constructor | Yes | No |
| Fields | Any access | Only constants |
| Methods | Mix of abstract & concrete | All abstract (by default) |
| Inheritance | Single | Multiple |
| `this` keyword | Allowed | Not applicable |

---

## Design Principles

### 1. SOLID Principles

#### S - Single Responsibility Principle
A class should have only one reason to change.

```java
// Bad
public class User {
    public void createUser() { }
    public void saveToDatabase() { }
    public void sendEmail() { }
}

// Good
public class User {
    public void createUser() { }
}

public class UserRepository {
    public void save(User user) { }
}

public class EmailService {
    public void sendEmail(String email) { }
}
```

#### O - Open/Closed Principle
Open for extension, closed for modification.

```java
// Bad
public class PaymentProcessor {
    public void process(String type, double amount) {
        if (type.equals("CREDIT")) {
            // Credit card logic
        } else if (type.equals("PAYPAL")) {
            // PayPal logic
        }
    }
}

// Good
public interface PaymentMethod {
    void process(double amount);
}

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void process(double amount) {
        // Credit card logic
    }
}

public class PayPalPayment implements PaymentMethod {
    @Override
    public void process(double amount) {
        // PayPal logic
    }
}
```

#### L - Liskov Substitution Principle
Derived classes must be substitutable for base classes.

```java
// Good: Child can replace parent without breaking code
public class Rectangle {
    protected int width, height;
    public void setWidth(int w) { this.width = w; }
    public void setHeight(int h) { this.height = h; }
    public int getArea() { return width * height; }
}

public class Square extends Rectangle {
    @Override
    public void setWidth(int w) {
        this.width = w;
        this.height = w;  // Square has equal sides
    }
}
```

#### I - Interface Segregation Principle
Many specific interfaces are better than one general-purpose interface.

```java
// Bad: One bloated interface
public interface Worker {
    void work();
    void eat();
    void sleep();
    void manage();
}

// Good: Segregated interfaces
public interface Workable {
    void work();
}

public interface Eatable {
    void eat();
}

public interface Sleepable {
    void sleep();
}

public interface Manageable {
    void manage();
}
```

#### D - Dependency Inversion Principle
Depend on abstractions, not on concrete classes.

```java
// Bad: High-level module depends on low-level
public class UserService {
    private MySQLDatabase database = new MySQLDatabase();
    
    public void saveUser(User user) {
        database.save(user);
    }
}

// Good: Depend on abstraction
public interface Database {
    void save(User user);
}

public class UserService {
    private Database database;
    
    public UserService(Database database) {
        this.database = database;
    }
    
    public void saveUser(User user) {
        database.save(user);
    }
}
```

### 2. DRY (Don't Repeat Yourself)
Avoid code duplication; extract common functionality into reusable components.

### 3. KISS (Keep It Simple, Stupid)
Write simple, straightforward code that's easy to understand.

### 4. YAGNI (You Aren't Gonna Need It)
Don't add functionality until it's actually needed.

---

## Design Patterns

### Creational Patterns

#### 1. Singleton Pattern
Ensures only one instance of a class exists.

```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    
    private DatabaseConnection() { }
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}

// Thread-safe version
public class DatabaseConnection {
    private static final DatabaseConnection instance = new DatabaseConnection();
    
    private DatabaseConnection() { }
    
    public static DatabaseConnection getInstance() {
        return instance;
    }
}
```

#### 2. Factory Pattern
Creates objects without specifying exact classes.

```java
public abstract class Animal {
    abstract void sound();
}

public class Dog extends Animal {
    @Override
    void sound() { System.out.println("Woof"); }
}

public class Cat extends Animal {
    @Override
    void sound() { System.out.println("Meow"); }
}

public class AnimalFactory {
    public static Animal createAnimal(String type) {
        if (type.equals("DOG")) {
            return new Dog();
        } else if (type.equals("CAT")) {
            return new Cat();
        }
        return null;
    }
}
```

#### 3. Builder Pattern
Constructs complex objects step by step.

```java
public class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    
    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
    }
    
    public static class PizzaBuilder {
        private String size;
        private boolean cheese;
        private boolean pepperoni;
        
        public PizzaBuilder(String size) {
            this.size = size;
        }
        
        public PizzaBuilder addCheese() {
            this.cheese = true;
            return this;
        }
        
        public PizzaBuilder addPepperoni() {
            this.pepperoni = true;
            return this;
        }
        
        public Pizza build() {
            return new Pizza(this);
        }
    }
}

// Usage
Pizza pizza = new Pizza.PizzaBuilder("Large")
    .addCheese()
    .addPepperoni()
    .build();
```

### Structural Patterns

#### 1. Adapter Pattern
Converts interface to another to maintain compatibility.

```java
public interface OldInterface {
    void oldMethod();
}

public interface NewInterface {
    void newMethod();
}

public class Adapter implements NewInterface {
    private OldInterface oldInterface;
    
    public Adapter(OldInterface oldInterface) {
        this.oldInterface = oldInterface;
    }
    
    @Override
    public void newMethod() {
        oldInterface.oldMethod();
    }
}
```

#### 2. Decorator Pattern
Adds new functionality to objects dynamically.

```java
public interface Coffee {
    double cost();
    String getDescription();
}

public class SimpleCoffee implements Coffee {
    @Override
    public double cost() { return 2.0; }
    
    @Override
    public String getDescription() { return "Simple Coffee"; }
}

public class MilkDecorator implements Coffee {
    private Coffee coffee;
    
    public MilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
    
    @Override
    public double cost() { return coffee.cost() + 0.5; }
    
    @Override
    public String getDescription() { return coffee.getDescription() + ", Milk"; }
}
```

#### 3. Facade Pattern
Provides simplified interface to complex subsystem.

```java
public class HotelFacade {
    private Hotel hotel;
    private Flight flight;
    private Car car;
    
    public void bookCompleteVacation(String location, int days) {
        hotel.bookHotel(location, days);
        flight.bookFlight(location);
        car.rentCar(days);
    }
}
```

### Behavioral Patterns

#### 1. Observer Pattern
Objects notify multiple observers about state changes.

```java
import java.util.*;

public interface Observer {
    void update(String message);
}

public class Subject {
    private List<Observer> observers = new ArrayList<>();
    
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    public void notify(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}

public class EmailObserver implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Email notification: " + message);
    }
}
```

#### 2. Strategy Pattern
Encapsulates interchangeable algorithms.

```java
public interface PaymentStrategy {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " by Credit Card");
    }
}

public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " by PayPal");
    }
}

public class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    
    public void checkout(double total) {
        paymentStrategy.pay(total);
    }
}
```

#### 3. Template Method Pattern
Defines algorithm skeleton, letting subclasses override specific steps.

```java
public abstract class CoffeeRecipe {
    public final void makeCoffee() {
        boilWater();
        brewCoffee();
        pourInCup();
        addCondiments();
    }
    
    private void boilWater() {
        System.out.println("Boiling water");
    }
    
    protected abstract void brewCoffee();
    
    private void pourInCup() {
        System.out.println("Pouring into cup");
    }
    
    protected abstract void addCondiments();
}

public class EspressoRecipe extends CoffeeRecipe {
    @Override
    protected void brewCoffee() {
        System.out.println("Brewing espresso");
    }
    
    @Override
    protected void addCondiments() {
        System.out.println("Adding sugar");
    }
}
```

---

## Best Practices

### 1. Naming Conventions
- **Classes**: PascalCase (e.g., `StudentRecord`)
- **Methods/Variables**: camelCase (e.g., `calculateGPA()`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_ATTEMPTS`)
- **Interfaces**: PascalCase with 'I' prefix or '-able' suffix (e.g., `Drawable`, `Serializable`)

### 2. Code Organization
```
Project/
├── src/
│   ├── models/          (Domain objects)
│   ├── services/        (Business logic)
│   ├── repositories/    (Data access)
│   ├── utils/          (Helper classes)
│   └── exceptions/     (Custom exceptions)
├── tests/
└── resources/
```

### 3. Error Handling
```java
public class BankService {
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance < amount) {
            throw new InsufficientFundsException("Not enough balance");
        }
        balance -= amount;
    }
}

try {
    bankService.withdraw(1000);
} catch (InsufficientFundsException e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    System.out.println("Transaction attempt completed");
}
```

### 4. Documentation
```java
/**
 * Calculates the final grade for a student.
 *
 * @param assignments Weighted percentage of assignments
 * @param exams Weighted percentage of exams
 * @return Final grade as a double value
 * @throws IllegalArgumentException if weights don't sum to 100
 */
public double calculateFinalGrade(double assignments, double exams) {
    if (assignments + exams != 100) {
        throw new IllegalArgumentException("Weights must sum to 100");
    }
    return (midtermScore * assignments + finalScore * exams) / 100;
}
```

### 5. Immutability
```java
public final class ImmutablePerson {
    private final String name;
    private final int age;
    
    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
}
```

### 6. Composition over Inheritance
```java
// Prefer composition
public class Engine {
    public void start() { }
}

public class Car {
    private Engine engine;  // Composition
    
    public void start() {
        engine.start();
    }
}

// Instead of inheritance
public class Car extends Engine {
    @Override
    public void start() {
        super.start();
    }
}
```

### 7. Keep Methods Small
- One responsibility per method
- Easier to test and maintain
- Generally 5-20 lines per method

### 8. Avoid Tight Coupling
```java
// Bad: Tight coupling
public class OrderService {
    private EmailService emailService = new EmailService();
}

// Good: Dependency injection
public class OrderService {
    private NotificationService notificationService;
    
    public OrderService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}
```

### 9. Use Meaningful Names
```java
// Bad
int d;
void process() { }

// Good
int daysOverdue;
void validateCustomerAge() { }
```

### 10. Avoid Magic Numbers
```java
// Bad
if (salary > 100000) { }

// Good
private static final double HIGH_SALARY_THRESHOLD = 100000;
if (salary > HIGH_SALARY_THRESHOLD) { }
```

---

## Common Mistakes to Avoid

1. **Over-engineering**: Don't add unnecessary abstraction
2. **Mixing concerns**: Keep business logic separate from UI/persistence
3. **Ignoring encapsulation**: Make fields private unless there's a reason
4. **Not using interfaces**: Use interfaces for flexibility and testing
5. **God classes**: Classes doing too much; split responsibilities
6. **Ignoring null checks**: Always validate inputs
7. **Not handling exceptions**: Use try-catch-finally appropriately
8. **Creating unnecessary objects**: Reuse when possible
9. **Violating DRY**: Extract common code into shared methods
10. **Poor naming**: Use clear, descriptive names

---

## Quick Reference Checklist

- [ ] Are all class fields private?
- [ ] Do I have getters/setters where needed?
- [ ] Does each class have a single responsibility?
- [ ] Am I using interfaces for abstraction?
- [ ] Have I avoided tight coupling?
- [ ] Are my method names descriptive?
- [ ] Have I handled exceptions?
- [ ] Is my code DRY?
- [ ] Have I added documentation?
- [ ] Are my classes properly organized?

---

## Additional Resources

### Key Concepts to Remember
- **Encapsulation**: Hide internal details
- **Inheritance**: Reuse code through parent-child relationships
- **Polymorphism**: Same interface, different implementations
- **Abstraction**: Define contracts with interfaces and abstract classes
- **SOLID Principles**: Guidelines for clean, maintainable code
- **Design Patterns**: Proven solutions to common problems

### Practice Tips
1. Build projects using OOP principles
2. Refactor existing code to use OOP
3. Study and implement design patterns
4. Code reviews with peers
5. Read other developers' code
6. Write tests (TDD approach)
7. Solve coding problems on platforms like LeetCode, HackerRank

---

**Last Updated**: January 7, 2026
**Status**: Complete OOP Review Guide

