# Library Management System (LMS)-Week 04

A console-based **Library Management System** developed in **Java** for the SENG 12233 laboratory assignment.

This README describes the functionality introduced in **Labs 1–3**. The remaining labs will extend the same project.



## Implemented features

### Library items

- `LibraryItem` is an **abstract class** that stores an item's ID, title, and borrowing status.
- `LibraryItem` implements the `Loanable` interface and provides shared lending and returning behaviour.
- `LibraryItem` declares `calculateLateFee(int daysLate)` as an abstract method, so each concrete item type provides its own calculation.
- `Book` extends `LibraryItem`, stores an author, and implements the `Reservable` interface.
- `DVD` extends `LibraryItem` and stores its duration in minutes. It is not reservable.
- `Magazine` extends `LibraryItem` and stores an issue number.

### Late-fee rules

| Item type | Late fee per day | Example fee for 3 days |
|---|---:|---:|
| Book | 10.0 | 30.0 |
| DVD | 25.0 | 75.0 |
| Magazine | 5.0 | 15.0 |

The library calculates fees through `LibraryItem` references. Runtime polymorphism calls the correct implementation for each actual item type.

### Lending and reservations

- `Loanable` defines `loan(Member member)` and `returnItem()`.
- `LibraryItem` implements the shared lending rules: an item cannot be loaned if it is already borrowed or if the member has reached their borrowing limit.
- A successful loan marks the item as borrowed and increments the member's borrowed count.
- `Reservable` defines `reserve(Member member)`, `cancelReservation()`, and `isReserved()`.
- `Book` implements `Reservable` and records the member who reserved it.
- `Library.reserveIfPossible(...)` checks whether an item implements `Reservable` before attempting a reservation.

### Members

- `Member` stores a member ID, name, borrowed-item count, and maximum borrowing limit.
- `Student` extends `Member` and has a borrowing limit of 3.
- `Staff` extends `Member` and has a borrowing limit of 10.
- `Member` implements `Comparable<Member>` and ranks members by borrowed count, with the most active member first.

### Library operations

- Store different item types in a `List<LibraryItem>` and members in a `List<Member>`.
- Add items using overloaded `addItem(...)` methods.
- Add and list library items and members.
- Calculate late fees for all items using one loop and polymorphism.
- Check whether an item is a DVD before displaying its streaming information.
- Lend items through the `Loanable` interface.
- Reserve items that implement `Reservable`.
- Display members by activity using `Collections.sort()` on a copy of the member list, preserving the original registration order.


## OOP concepts demonstrated

| Concept | Where it is used |
|---|---|
| Classes and objects | `LibraryItem`, `Book`, `DVD`, `Magazine`, `Member`, `Student`, `Staff`, and `Library` |
| Encapsulation | Private fields, getters, setters, and validation |
| Inheritance | `Book`, `DVD`, and `Magazine` extend `LibraryItem`; `Student` and `Staff` extend `Member` |
| Constructor chaining | Subclass constructors call `super(...)` |
| Abstract classes and methods | `LibraryItem` is abstract and declares `calculateLateFee(...)` |
| Interfaces | `Loanable` and `Reservable` define supported capabilities |
| Method overriding | Each item type implements its own late-fee calculation |
| Runtime polymorphism | The library calculates fees through `LibraryItem` references and lends through `Loanable` references |
| Method overloading | `Library` defines `addItem(LibraryItem)`, `addItem(Book)`, and `addItem(DVD)` |
| Pattern matching with `instanceof` | `streamIfPossible()` checks for `DVD`; `reserveIfPossible()` checks for `Reservable` |
| Comparable and sorting | `Member` implements `Comparable<Member>`; `Collections.sort()` ranks members |
| Static constants | `Student` and `Staff` define their borrowing limits using `static final` constants |

## Project structure

```text
LMS/
├── src/
│   └── lms/
│       ├── Main.java
│       ├── model/
│       │   ├── LibraryItem.java
│       │   ├── Loanable.java
│       │   ├── Reservable.java
│       │   ├── Book.java
│       │   ├── DVD.java
│       │   ├── Magazine.java
│       │   ├── Member.java
│       │   ├── Student.java
│       │   └── Staff.java
│       └── service/
│           └── Library.java
├── docs/
│   └── uml-week4.png
├── .gitignore
└── README.md
```
