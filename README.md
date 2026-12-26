![Composite Design Pattern](images/UML-diagram.png)

# Composite Design Pattern



## Overview

The Composite Design Pattern is a structural design pattern that allows us to treat individual objects and groups of objects uniformly.

It organizes objects into a tree-like structure to represent part-whole hierarchies.

## Real-World Example

Consider an organization:

```text
CEO
├── Engineering Manager
│   ├── Developer 1
│   └── Developer 2
└── HR Manager
    └── HR Executive
```

A Manager can contain individual Developers as well as other Managers.

## UML Components

| Component | Class | Responsibility |
|---|---|---|
| Component | Employee | Common interface |
| Leaf | Developer | Represents an individual employee |
| Composite | Manager | Contains and manages employees |
| Client | Test | Creates and uses the hierarchy |

## Project Structure

```text
src/main/java/com/patterns/composite/
├── Employee.java
├── Developer.java
├── Manager.java
└── Test.java
```

## Key Concepts

- **Common Interface:** Both Leaf and Composite implement `Employee`.
- **Leaf:** `Developer` represents an individual object.
- **Composite:** `Manager` maintains a collection of `Employee` objects.
- **Recursion:** A Manager can contain other Managers, creating nested hierarchies.
- **Polymorphism:** The client can work with Developers and Managers through the same interface.

## Advantages

- Treats individual objects and groups uniformly.
- Supports hierarchical structures.
- Makes it easy to add new component types.
- Reduces conditional logic in client code.

## Disadvantages

- Managing complex hierarchies can become difficult.
- Requires care to prevent invalid relationships or circular references.
- Some operations may not make sense for every component.

## Common Use Cases

- File and directory systems
- Organization hierarchies
- UI component trees
- Menus and submenus
- Product category structures

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/prathibala2006/java-design-patterns.git
   ```

2. Open the project in IntelliJ IDEA.
3. Navigate to `Test.java`.
4. Run the `main()` method.

## Key Takeaway

The Composite Pattern allows individual objects and groups of objects to be treated through a common interface, making hierarchical structures easier to manage.