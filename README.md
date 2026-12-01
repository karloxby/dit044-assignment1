# DIT044 Assignment 1

## UML Class Diagram

![UML Class Diagram](docs/assignment1.drawio.svg)

## Task 1: Basic inheritance

Familiarise yourself with the code in the repository. There are two
Java-files, `Volvo240.java` and `Saab95.java`. The classes seem to have
a lot in common, since both represent cars.

- Create an inheritance hierarchy where Volvo240 and Saab95 are both
included, which eliminates all code duplication and follows the Open-Closed
Principle. This should not change the functionality of the classes, only
their structure.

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

## Task 2: Action interfaces

In this task, we keep building on the previous task by also implementing an
interface called *Movable*.

- Create a file called `Movable.java`, which declares an interface with the
following methods:
```java
`void move();
void turnLeft();
void turnRight();
```

- Make your cars implement the *Movable* interface, with some appropriate internal
representation of their direction and position. The `move` method should increase
or decrease the car's x- or y-coordinate by its *currentSpeed*. You don't have to
implement movement at angles; it's enough to support only cardinal directions
(up/down/left/right).

## Task 3: Testing

Tests are always important in software development. Testing that a single component
of a system works in isolation if called *unit testing*. Write a small suite of tests
for your code from Tasks 1-2, that perform some actions, compares the result against
your expectations, and reports success or failure depending on whether your expectations
were met.

- Is the test based on your understanding of what the code *should* do, rather than
what it happens to do? Think about why this distinction is important. Are your tests
falsifiable, in the sense that it's possible to introduce a bug in the program to
make them fail?

- **If you want an extra challenge:** use JUnit, a popular Java framework for unit tests,
instead of the above home-made setup. This may be fiddlier to set up and therefore not
mandatory, but has the advantage that you'll learn a real-world unit testing framework.

## Task 4: Sanity checks

The methods do not currently have any limits on how much speed can be increased or
decreased. Write methods such that:

- `gas()` and `brake()` only accepts values in ther interval [0,1],
- `currentSpeed` is always in the interval [0, `enginePower`],
- Calls to `gas()` cannot decrease speed, and
- calls to `brake()` cannot increase speed.

**Hint:** For each of these, best practise is to follow this process, called
*test-driven development*:

1. Write a test (extending your previous test suite) that passes if the method
satisfies the new requirement, and otherwise fails.

2. Run the tests, and see them fail.

3. Modify the code.

4. Run the tests, and verify that the new test passes (and that all previous tests still do)


