# lms-SE_2024_010
Week3 Inheritance and Polymorphism

### Library items

- `LibraryItem` is the parent class for library items. It stores an item ID, title, and borrowing status.
- `Book` extends `LibraryItem` and adds an author.
- `DVD` extends `LibraryItem` and adds a duration in minutes.
- The default late fee is `10.0` per late day. `DVD` overrides this calculation and charges `25.0` per late day.

### Members

- `Member` stores a member ID, name, borrowed-item count, and maximum borrowing limit.
- `Student` extends `Member` and has a borrowing limit of 3.
- `Staff` extends `Member` and has a borrowing limit of 10.


 ## Project structure

```text
LMS/
├── src/
│   └── lms/
│       ├── Main.java
│       ├── model/
│       │   ├── LibraryItem.java
│       │   ├── Book.java
│       │   ├── DVD.java
│       │   ├── Member.java
│       │   ├── Student.java
│       │   └── Staff.java
│       └── service/
│           └── Library.java
├── docs/
│   └── uml-week3.png
├── .gitignore
└── README.md
```
## Output
<img width="831" height="478" alt="Screenshot 2026-12-14 011046" src="https://github.com/user-attachments/assets/aa9c57a4-011c-4bc4-bbb5-f0a7c391bbef" />


