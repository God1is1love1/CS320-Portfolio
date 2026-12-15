# CS320-Portfolio
In this course I developed and unit-tested the Contact, Task, and Appointment services for a mobile
application. The work focused on writing validation logic, building in-memory services, and creating
JUnit tests that verified the requirements.

## How can I ensure that my code, program, or software is functional and secure?
I can ensure functionality by writing unit tests that check both expected behavior and invalid inputs. In
Project One I created tests that confirmed valid data was accepted and that null values, overly long
strings, and incorrect formats threw the expected exceptions. Running these tests with high code
coverage (over 80% overall) gave me confidence that the main requirements were working. For
security, the same validation approach helps reduce risk by rejecting bad data early. I also learned that
testing is not a one-time activity-tests should be re-run after any change so new defects are caught
quickly. While the projects in this course were not internet-facing, the same mindset of validating
inputs and testing edge cases applies to more secure systems.

## How do I interpret user needs and incorporate them into a program?
I start by carefully reviewing the stated requirements and turning them into concrete rules the code
must follow. For the Contact Service, the requirements specified limits on ID length, name length,
phone format, and address length. I translated those into constructor and setter checks that throw
exceptions when the rules are broken. The service class then implemented the required operations
(add, update, delete) using those validated objects. By mapping each requirement to a specific test
case, I made sure the program actually matched what the user (or customer) asked for rather than
what I assumed they wanted.

## How do I approach designing software?
I prefer to keep the design simple and focused on the requirements. For these projects I used a clear
separation: a domain class (such as Contact) that enforces its own rules, and a service class that
manages a collection of those objects in memory. This made the code easier to understand and test. I
also wrote the tests alongside the code so the design stayed aligned with the requirements. Looking
ahead, I plan to continue using this approach-start with the requirements, keep the structure
straightforward, and use automated tests to verify that the design continues to work as the software
grows.
