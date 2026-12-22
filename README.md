# HospitalManagementSystem

Console Java application that models a hospital: patients, doctors, departments and appointments.
The project demonstrates encapsulation, inheritance, polymorphism, an interface, and the three
object relationships (association, aggregation, composition).

## Structure

| Class | Role |
|---|---|
| `Person` | Superclass: id, name, age (validated) |
| `Patient` | Extends `Person`, implements `Billable`: diagnosis, outstanding balance |
| `Doctor` | Extends `Person`: specialization, salary |
| `Billable` | Interface: `addCharge`, `payBill` |
| `Department` | Aggregation: name and an array of existing `Doctor` objects |
| `Appointment` | Association with `Patient` and `Doctor`; owns its `AppointmentDetails` |
| `AppointmentDetails` | Composition: date, time, room |
| `Main` | Demo objects and console menu |

`Person` is the direct superclass of `Patient` and `Doctor`; `Object` is their indirect superclass.
UML diagram: `docs/uml.png`

## How to run

1. Open the project in IntelliJ IDEA.
2. Run `Main`.
3. Use the menu: 1 patients, 2 doctors, 3 departments, 4 appointments, 5 find person,
   6 add charge, 7 pay bill, 8 update specialization, 0 exit.

Object IDs: patients 1-3, doctors 4-6.

## Tests

Run the tests in this order, because some depend on the previous result.

| # | Scenario | Input | Expected result | Actual result |
|---|---|---|---|---|
| 1 | Create patient and doctor objects | Start the program, menu 1 and 2 | Unique IDs across both subclasses | Patients 1-3, doctors 4-6, no repeats |
| 2 | Invalid name, age or salary (constructor) | `new Doctor(" ", 200, "", -1)` | Safe defaults | Unknown, 0, Not assigned, 0.0 |
| 3 | Invalid specialization (setter) | Menu 8, ID 4, blank line | Rejected, old value kept | Error: cannot be blank, value unchanged |
| 4 | Charge 2000 to balance 5000 | Menu 6, ID 1, amount 2000 | Balance becomes 7000 | Success. Balance: 7000.0 |
| 5 | Pay 3000 from balance 7000 | Menu 7, ID 1, amount 3000 | Balance becomes 4000 | Success. Balance: 4000.0 |
| 6 | Pay 5000 from balance 4000 | Menu 7, ID 1, amount 5000 | Rejected, balance unchanged | Error: operation rejected, balance 4000.0 |
| 7 | Zero amount | Menu 6, ID 1, amount 0 | Rejected, balance unchanged | Error: operation rejected |
| 8 | Negative amount | Menu 6, ID 1, amount -5 | Rejected, balance unchanged | Error: operation rejected |
| 9 | Non-numeric amount | Menu 6, ID 1, amount abc | Rejected, balance unchanged | Error: operation rejected |
| 10 | Update a doctor specialization | Menu 8, ID 5, "Cardiologist", then menu 4 | Appointment displays updated value | Success, appointment shows Cardiologist |
| 11 | Display departments | Menu 3 | Correct linked doctors | Each department lists its doctors |
| 12 | Display appointments | Menu 4 | Correct linked objects and owned details | Patient, doctor and date/time/room shown |
| 13 | Unknown ID | Menu 5, ID 99 | Error message, menu continues | Error: person not found, menu shown again |
| 14 | Invalid menu input | `abc` | Error message, menu continues | Error: invalid input, menu shown again |
| 15 | Select Exit | Menu 0 | Application terminates normally | Goodbye!, program ended |