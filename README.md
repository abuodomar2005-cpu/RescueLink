# RescueLink

A command-line disaster relief management system, written in Java for a Data Structures course.

**Author:** Abdullah Omar Abu Warda

## Features

- Register and search beneficiaries
- Create aid requests and process them by priority
- Manage warehouse supplies and aid categories
- Distribute supplies to relief centers (by turn or by name)
- Manage volunteers, loading packages, history and reports

## Data Structures

| Structure | Used for |
|---|---|
| Binary Search Tree | Beneficiaries |
| Queue / Priority Queue | Normal / urgent requests |
| Singly Linked List | Request archive |
| Circular Linked List | Volunteer rotation |
| Circular Queue | Relief center turns |
| Deque | Loading packages |
| Stack | Operation history |
| Array Bag | Aid categories |
| 1D / 2D Arrays | Warehouse and center stock |

## How to Run

Open the project in IntelliJ IDEA and run `model.Main`, or from a terminal in the project root:

```bash
javac -d out $(find src -name "*.java")
java -cp out model.Main
```

In fish, use `(find src -name "*.java")` without the `$`.
