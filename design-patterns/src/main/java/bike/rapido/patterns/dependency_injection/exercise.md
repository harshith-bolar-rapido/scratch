# Dependency Injection Exercise

## Exercise 1: Add a New Database Implementation

**Task**: Create a new `SQLiteDatabase` class that implements the `Database` interface.

**Requirements**:
- Implement all methods from the `Database` interface
- Add SQLite-specific logging messages
- Test it in the main method alongside MySQL and PostgreSQL

**Hint**: Look at how `MySQLDatabase` and `PostgreSQLDatabase` are implemented.

## Exercise 2: Create a New Service

**Task**: Create a `ProductService` class that follows the same dependency injection pattern.

**Requirements**:
- Depend on the `Database` interface (not concrete classes)
- Implement basic CRUD operations for products
- Use constructor injection
- Test it with different database implementations

## Exercise 3: Implement Setter Injection

**Task**: Modify the `UserService` to support setter injection as an alternative to constructor injection.

**Requirements**:
- Keep the existing constructor injection
- Add a setter method for the database dependency
- Show how to use both approaches in the main method

## Exercise 4: Create a Database Factory

**Task**: Create a `DatabaseFactory` class that creates database instances based on configuration.

**Requirements**:
- Support creating MySQL, PostgreSQL, and SQLite databases
- Use a simple string parameter to specify database type
- Return the appropriate `Database` implementation
- Use this factory in the main method

## Exercise 5: Mock Database for Testing

**Task**: Create a `MockDatabase` class for unit testing.

**Requirements**:
- Implement the `Database` interface
- Store operations in memory (don't actually connect to database)
- Add methods to verify what operations were called
- Show how this makes testing easier

## Bonus Challenge: Configuration-Based DI

**Task**: Create a configuration file approach to dependency injection.

**Requirements**:
- Read database type from a properties file or environment variable
- Automatically create the right database implementation
- Inject it into services without hardcoding in main method

## Learning Objectives

After completing these exercises, you should understand:

1. **How to implement dependency injection** in different ways
2. **Why loose coupling** makes code more maintainable
3. **How easy it is to add new implementations** without changing existing code
4. **The benefits of interfaces** over concrete classes
5. **How dependency injection improves testability**

## Tips

- Start with Exercise 1 to get familiar with the pattern
- Each exercise builds on the previous ones
- Try to think about how you would test each service
- Consider what would happen if you needed to add a new database type
- Think about the SOLID principles and how DI helps follow them
