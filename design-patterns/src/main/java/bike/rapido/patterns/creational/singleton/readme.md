# Singleton Pattern

![singleton](https://github.com/snathrapido/clone-and-play/assets/117074080/16e2bba2-ad5b-4ac1-ba72-fb86d71ac143)


## Intent

Singleton pattern provides the following two guarantees.

1. Ensure that a class always has a single instance.
2. Provide a global access point to that instance.

## Implementation steps

All implementations of the singleton pattern follow two common steps.

1. Make the default constructor private - This is to ensure that no other class creates an instance of our singleton class using the new operator.
2. Create static creation method - This acts as the constructor. Under the hood, this calls the private constructor to create the instance. All further calls will return the cached instance.

## Applicability

Use the Singleton pattern when a class in your program should have just a single instance available to all clients; for example, a single database object shared by different parts of the program.

