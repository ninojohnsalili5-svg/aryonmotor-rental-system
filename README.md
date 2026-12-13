# Equipment Rental System

IT-OOPROG21 final semester project: a Java console application.

- **Members:** Nino John Salili, Arion Maglasang
- **Section:** 2E
- **Repository:** https://github.com/ninojohnsalili5-svg/aryonmotor-rental-system

## About

A menu-driven console program for a small shop that rents motorcycles and power tools by the day. Users can view available equipment, rent an item for a specified number of days, return rented equipment, and view a rental summary with the total fee.

All equipment records are sample data stored in an array when the program starts. There is no database or file saving.

## Features

- View all equipment with its ID, name, daily rate, and rental status.
- Rent equipment using its ID.
- Equipment ID input is case-insensitive.
- Enter the number of rental days.
- Prevent renting equipment that is already rented.
- Return rented equipment using its ID.
- Automatically update equipment status to Available after returning it.
- Cancel a rental by entering `0` before selecting equipment.
- Calculate rental fees based on daily rate and equipment type.
- Motorcycles include a deposit in the total fee.
- Power tools include a service fee in the total fee.
- Display a rental summary with equipment name, rental days, and total fee.
- Validate unknown equipment IDs.
- Validate already rented and already available equipment.
- Validate invalid menu choices.
- Validate non-numeric rental days and days less than 1.
- Repeat the menu until the user chooses Exit.

## Class Diagram

The following UML class diagram shows the structure of the Equipment Rental System, including its classes, interface, inheritance, and relationships.

![UML Class Diagram](ClassDiagram.png)

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/ninojohnsalili5-svg/aryonmotor-rental-system.git
```

2. Open the project folder:

```bash
cd aryonmotor-rental-system
```

3. Compile the Java files:

```bash
javac *.java
```

4. Run the program:

```bash
java RentalApp
```

## Main Menu

```text
=== Equipment Rental System ===

[1] View equipment
[2] Rent
[3] Return equipment
[0] Exit

Choose an option:
```

## Sample Equipment

| ID | Equipment | Daily Rate | Status |
|---|---|---:|---|
| E01 | Honda Click | 800.00 | Available |
| E02 | Bosch Drill | 250.00 | Rented |
| E03 | Yamaha Mio | 700.00 | Available |
| E04 | Circular Saw | 300.00 | Available |
| E05 | Suzuki Raider | 900.00 | Available |
| E06 | Angle Grinder | 200.00 | Available |

## Sample Rental Calculation

For example, renting a Suzuki Raider for 6 days:

```text
Daily Rate: 900.00
Number of Days: 6
Deposit: 2500.00

Total = (900.00 x 6) + 2500.00
Total = 7900.00
```

## OOP Concepts Used

| Concept | Where It Is Used |
|---|---|
| Classes and Constructors | Equipment, Motorcycle, and PowerTool create objects through constructors. |
| Encapsulation | Private fields in Equipment control access to equipment information and status. |
| Inheritance | Motorcycle and PowerTool extend the abstract Equipment class. |
| Abstraction | Equipment is an abstract class with an abstract calculateFee() method. |
| Polymorphism | Equipment objects use overridden methods such as calculateFee() and displayInfo(). |
| Interfaces | Rentable defines rent() and returnItem(), which are implemented by Equipment. |
| Arrays | Equipment objects are stored and managed using an array. |
| Methods and Control Structures | Methods, loops, switch statements, and conditions manage the rental process and input validation. |

## Testing

The following input validation tests were performed:

| Test Case | Expected Result | Status |
|---|---|---|
| Enter unknown Equipment ID | Display an error and ask again. | Passed |
| Rent an already rented item | Prevent the rental and ask again. | Passed |
| Enter an invalid menu choice | Display an invalid option message. | Passed |
| Enter letters for rental days | Display a whole-number validation message. | Passed |
| Enter zero or negative rental days | Require at least 1 day. | Passed |
| Return an already available item | Display that the item is already available. | Passed |

Other tested functions include viewing equipment, renting equipment, returning equipment, updating rental status, cancelling a rental, and exiting the program.

## Contributions

- **Nino John Salili** Equipment, Motorcycle, PowerTool, and EquipmentData.
- **Arion Maglasang** Rentable and RentalApp, including the menu, rental workflow, return workflow, and rental summary.
- Each member committed their own changes using their respective GitHub accounts.

## Known Limitations

- Equipment records are stored in an array and reset to their initial status whenever the program restarts.
- There is no database or file saving.
- The application uses a console interface and has no graphical user interface (GUI).
- There is no login or account management.
- The system processes one equipment rental at a time.

## AI Assistance and Reused Code

- **Nino John Salili** Used Claude for explanations, sample code, testing, reviewing RentalApp for bugs, and assistance in drafting the README and class diagram.
- **Arion Maglasang** Used AI assistance for explanations, code suggestions, debugging, testing, and reviewing the RentalApp implementation.
- **Reused code from class lab activities:** [none]
