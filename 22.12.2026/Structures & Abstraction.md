# Structures and Abstraction

## 1. Structures – Date Representation

Consider creating a structure to represent a date.

Normally, the user enters a date in the format:

`DD/MM/YYYY`

However, this format may not be convenient for the computer or system to perform operations such as:

- Calculating the difference between two dates.
- Comparing two dates.
- Performing date-related calculations.

To overcome this issue, we convert the date provided by the user into a format that is easier for the computer to process.

The converted date is represented as an integer, calculated with reference to a particular base date.

This makes date calculations and comparisons easier for the system.

## 2. What is Abstraction?

Basically, **abstraction is the process of showing only the essential information to the user while hiding the unnecessary implementation details.**

### Common Example

Most people explain abstraction using the example of a car.

When we drive a car, we don't need to know how the car works internally. Knowing how to operate it is enough.

### Practical Real-World Example – Date Formatting

However, there is another practical example of abstraction that can be understood through date formatting.

As discussed earlier, the user enters a date in a familiar format such as `DD/MM/YYYY`.

The system internally converts this date into a machine-computable and comparable format.

The user does not need to know how this conversion happens internally. The conversion process is hidden from the user.

Thus, the system exposes only the necessary interface to the user while hiding the internal implementation.

**This is how date formatting can be connected to the concept of abstraction.**

This is how I like to learn concepts: by connecting theoretical concepts with practical, real-world examples.
