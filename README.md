# Data Structures & OOP Projects — Ahmed Abdelghani

Coursework and self-built projects in C++ and Java, written by hand rather than with library containers.

## Student Management System (C++) — `prject.cpp`
A console application that manages school student records using a singly linked list. Add, delete, update, search and display are implemented directly on the list's pointers. Records persist to `students.csv` and are reloaded at startup, and the destructor frees every node.

## Linked list implementations (C++) — `LinkedList.cpp`, `linked_list_basics.cpp`
`LinkedList.cpp` is a full class with a node struct and a head pointer: insert first, insert last, insert at position, insert before, delete first, delete by value, search, display and count.
`linked_list_basics.cpp` implements the same operations as standalone functions over a global head.

## Object-oriented programming in Java — `BankSystem.java` and the practice files
`BankSystem.java` is a banking system with a linked list of accounts, a main menu, account creation, search, and per-account deposit and withdrawal. `SimplifiedBankingSystem.java` is a smaller version.
`Person.java` and `Car.java` are class-design practice. `ShapeAreas.java` uses an abstract `Shape` with `Circle` and `Rectangle` subclasses overriding `getArea()`, iterated with a lambda. `ahmed.java` holds conditionals, loops and array exercises.

## Build

```
g++ prject.cpp -o student-management
./student-management
```

```
javac BankSystem.java
java BankSystem
```

## Skills
C++, Java, data structures, singly linked lists, pointer manipulation, dynamic memory, OOP, inheritance, polymorphism, file I/O
