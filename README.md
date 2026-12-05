# ☕ Brewbucks – Coffeehouse Management System

## Overview

Brewbucks is a Java project that models the employee and coffeehouse management system of a fictional international coffeehouse chain.

The project focuses on object-oriented programming (OOP), arrays of objects, data validation, employee management, and the implementation of sorting algorithms from scratch.

## Core Features

- Create and manage employee objects.
- Manage coffeehouses and assign shop heads.
- Store employees in fixed-size, gap-free arrays.
- Validate employment dates and salary information.
- Track employee counts and display salary statistics.
- Sort employees using Bubble Sort.
- Generate formatted employee and coffeehouse reports.
- Test object initialization and sorting behavior.

## Class Architecture

| Class | Responsibility |
| --- | --- |
| `Employee` | Stores employee information, validates properties, and provides employee-related logic. |
| `CoffeeShop` | Manages employees, shop information, salary reporting, and sorting. |
| `TestEmployee` | Tests employee initialization and property validation. |
| `TestCoffeeHouse` | Tests coffeehouse management and sorting operations. |

## Coffeehouse Management

Each `CoffeeShop` has an ID, an address, an optional shop head, and an employee array with a capacity of 1–10 employees (default: 10).

The `empFreePos` variable tracks the next available position in the array, allowing occupied positions to remain contiguous without gaps.

The coffeehouse report includes the shop ID, address, shop head, employee names, employee count, average monthly salary, total monthly salary, and individual employee details.

## Sorting Algorithms

The project uses **Bubble Sort** to practice comparing and swapping objects in an array.

| Method | Sorting order | Requirement |
| --- | --- | --- |
| `sortEmpSalaryAsc()` | Salary, lowest to highest | Core |
| `sortEmpSalaryDesc()` | Salary, highest to lowest | Core |
| `sortEmpUnionIndexAsc()` | Fictional index, ascending | Core |
| `sortEmpByNames()` | Name, alphabetical | Bonus |
| `sortEmpSalaryAndUnionIndexAsc()` | Salary ascending, then fictional index ascending for equal salaries | Bonus |

Bubble Sort has a worst-case time complexity of **O(n²)** and uses **O(1)** auxiliary space when implemented in place.

## Getting Started

### Prerequisites

- Java Development Kit (JDK); Java 8 or later is recommended.
- A terminal or a Java IDE such as IntelliJ IDEA, Eclipse, or VS Code.


### Compile and Run

The project can be compiled and executed directly in **IntelliJ IDEA**.

1. Open IntelliJ IDEA and select **File > Open**.
2. Select the cloned or downloaded Brewbucks project directory.
3. Go to **File > Project Structure > Project** and select an installed JDK (Java 8 or later).
4. If necessary, right-click the folder containing the Java source files and select **Mark Directory as > Sources Root**.
5. Open `TestEmployee.java` or `TestCoffeeHouse.java`.
6. Click the green **Run** triangle next to the `main()` method and select **Run**.
7. View the program output in the **Run** tool window.

IntelliJ IDEA automatically compiles the Java source files before execution. If a test class does not contain a `main()` method, call its test methods from an executable entry point instead. Class names should match the actual source files in the repository.

## Testing

| Test method | Purpose |
| --- | --- |
| `TestEmployee.test1()` | Create six employee objects and verify their initial properties using conditional checks. |
| `TestCoffeeHouse.testSorting()` | Create a coffeehouse with ten employees, including one who is also the shop head, and verify management operations and sorting results. |

The assignment uses formatted console output from `toString()` to inspect sorting results.