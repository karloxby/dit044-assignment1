# DIT044 Assignment 1

## Task 1

Familiarise yourself with the code in the repository. There are two
Java-files, `Volvo240.java` and `Saab95.java`. The classes seem to have
a lot in common, since both represent cars.

- Create an inheritance hierarchy where Volvo240 and Saab95 are both
included, which eliminates all code duplication and follows the Open-Closed
Principle. This should not change the functionality of the classes, only
their structure

    - Should you use *implementation inheritance* (subclassing) or 
    *specification inheritance* (interfaces)? Why? Can both be used?
    What advantages and disadvantages do you see?

    - How does your solution follow the Open-Closed Principle better
    than the original code? Think of an extension that is now possible
    without modifying existing code. Can you think of any extensions that
    would require changing existing code?

- In the original files, all methods and variables are declared *public*,
which exposes everything to other parts of the system. Think about which
methods and variables users would need to see or know about, and change
visibility of other methods and variables accordingly.

    - Which visibility should you use for the different methods and variables
    the class contains? What interface should you expose?

## Task 2

In this task, we keep building on the previous task by also implementing an
interface called Movable
