# Dependency Injection Pattern

## Overview
Dependency Injection (DI) is a design pattern that implements Inversion of Control (IoC) for dependency management. Instead of objects creating their own dependencies, dependencies are provided to them from the outside.

## Problem (Without DI)
- **Tight Coupling**: Classes directly instantiate their dependencies
- **Hard to Test**: Difficult to mock dependencies for unit testing
- **Hard to Change**: Switching implementations requires modifying multiple classes
- **Violates SOLID Principles**: Particularly Dependency Inversion Principle

## Solution (With DI)
- **Loose Coupling**: Classes depend on abstractions (interfaces)
- **Easy to Test**: Can inject mock objects for testing
- **Easy to Change**: Switch implementations by changing one line
- **Follows SOLID Principles**: Proper separation of concerns

## Example: Database Operations

### Without Dependency Injection
```
UserService → MySQLDatabase (direct instantiation)
OrderService → MySQLDatabase (direct instantiation)
```

**Problems:**
- Both services are tightly coupled to MySQL
- To switch to PostgreSQL, you must modify both service classes
- Hard to unit test (can't mock database)
- Violates Open/Closed Principle

### With Dependency Injection
```
UserService → Database (interface)
OrderService → Database (interface)
    ↓
MySQLDatabase implements Database
PostgreSQLDatabase implements Database
```

**Benefits:**
- Services depend on Database interface, not concrete classes
- Easy to switch databases by changing one line in main method
- Easy to unit test with mock databases
- Follows SOLID principles

## Implementation Details

### 1. Define Interface
```java
public interface Database {
    void connect();
    void disconnect();
    String select(String query);
    // ... other methods
}
```

### 2. Create Implementations
```java
public class MySQLDatabase implements Database { ... }
public class PostgreSQLDatabase implements Database { ... }
```

### 3. Inject Dependencies
```java
// Constructor injection
public class UserService {
    private final Database database;
    
    public UserService(Database database) {
        this.database = database;
    }
}
```

### 4. Use in Main
```java
// Easy to switch implementations
Database db = new MySQLDatabase();        // or
Database db = new PostgreSQLDatabase();   // or any other implementation

UserService userService = new UserService(db);
```

## Types of Dependency Injection

1. **Constructor Injection** (used in this example)
   - Dependencies are provided through constructor
   - Ensures required dependencies are available
   - Makes dependencies explicit

2. **Setter Injection**
   - Dependencies are provided through setter methods
   - Allows optional dependencies
   - Can change dependencies at runtime

3. **Field Injection**
   - Dependencies are injected directly into fields
   - Less explicit, harder to test
   - Generally not recommended

## When to Use

- **Use DI when:**
  - You want to reduce coupling between classes
  - You need to easily switch implementations
  - You want to improve testability
  - You're building a framework or library

- **Don't use DI when:**
  - The dependency is truly internal to the class
  - The dependency is simple and unlikely to change
  - You're building a simple script or utility

## Related Patterns

- **Factory Pattern**: Can be used to create and inject dependencies
- **Service Locator**: Alternative to DI (though generally less preferred)
- **IoC Container**: Framework that manages dependency injection automatically

## Running the Examples

1. **Without DI**: Run `without_di.Main` to see tight coupling problems
2. **With DI**: Run `with_di.Main` to see loose coupling benefits

The examples demonstrate how easy it is to switch between MySQL and PostgreSQL without modifying any service classes when using dependency injection.
