# Builder Pattern

Builder is a creational design pattern that lets you construct complex objects step by step. The pattern allows you to produce different types and representations of an object using the same construction code.

![builder-en](https://github.com/snathrapido/clone-and-play/assets/117074080/b76d13ee-2f44-4532-bc0c-11388100477e)

## Intent

1. **Simplifies Step-by-Step Construction** - The Builder pattern is used to construct complex objects in a step-by-step manner. It provides a clear and fluent interface to set various attributes or parameters of the object during construction, making the process more manageable and readable.
2. **Avoids Large Constructors and Overloading** - When a class has many instance variables, initializing the object with a traditional constructor would require large and cumbersome constructors. In many cases, we might not need to pass in all variables to create an object, this requires us to create telescopic constructors which is messy and hard to maintain.
3. **Ensures Immutability** - Using setters to construct an object might lead to mutable objects, where attributes can be changed after construction. This mutability can lead to unexpected side effects and bugs. The Builder pattern can be designed to create immutable objects, ensuring that once the object is constructed, its state remains consistent and unchanged, which can be advantageous for thread safety and data integrity.

## Implementation steps

1. **Target class** - Create a target class. This is the class whose object you're trying to build.
2. **Builder class** - Create a static class and then copy all the parameters from the target class to the builder class.
3. **Builder methods** - Builder class should have builder methods to set attributes and return the same builder object after setting the attribute.
4. **Build** - The final step is to provide a build() method in the builder class that will return the object of the target class. For this we need to have a private constructor in the target class with builder class as argument.

