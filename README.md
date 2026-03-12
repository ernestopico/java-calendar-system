# Java Calendar System

A Java-based calendar application that manages meetings, detects scheduling conflicts, and filters events by day or month.

## Features
- Load meetings from a CSV file
- Detect scheduling conflicts between meetings
- Filter meetings by specific day or month
- Automatic sorting of meetings by date and time

## Classes
- **Date** – Represents a calendar date with comparison support
- **Time** – Represents a time with arithmetic operations (add, convert from seconds)
- **Meeting** – Represents a meeting with start time, duration, and conflict detection
- **Calendar** – Extends TreeSet to store and query sorted meetings

## How to Run
1. Compile all Java files:
```
   javac *.java
```
2. Run the program:
```
   java Main
```

## Technologies
- Java
- CSV file parsing
- TreeSet / SortedSet data structures

## Author
Ernesto Pico – [GitHub](https://github.com/ernestopico) | [LinkedIn](https://www.linkedin.com/in/ernesto-pico-705957377)
