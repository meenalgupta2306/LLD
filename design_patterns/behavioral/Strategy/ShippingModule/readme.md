# Shipping Module - Strategy Design Pattern

## 1. The Problem Statement
In an e-commerce application, we need to calculate shipping costs for orders based on the selected carrier. Each carrier (UPS, FedEx, DHL, etc.) has its own unique pricing algorithm and business rules.

Currently, the system needs to support:
- **UPS**: Base rate of $1.5 per kg.
- **FedEx**: Premium rate of $2.0 per kg.
- **DHL**: International rate of $2.5 per kg.

## 2. What are we trying to achieve?
The goal is to build a system that is **Flexible** and **Maintainable**. Specifically, we want to solve these critical points:

- **Open-Closed Principle (OCP)**: We should be able to add a new carrier (e.g., BlueDart) without modifying the existing calculation logic.
- **Single Responsibility Principle (SRP)**: The logic for UPS shouldn't live in the same place as the logic for FedEx.
- **Interchangeability**: The system should be able to switch shipping methods at runtime without crashing or requiring a restart.
- **Eliminate "Code Smells"**: We want to remove massive `if-else` or `switch` blocks that make code hard to read and test.

## 3. The Naive Approach (The Problem)
A beginner would typically use a single method with a growing list of conditionals:
```java
public double calculate(String carrier, double weight) {
    if (carrier.equals("UPS")) { 
        return weight * 1.5; 
    } else if (carrier.equals("FedEx")) { 
        return weight * 2.0; 
    }
    // Every new carrier requires us to modify THIS file.
}
```

![Strategy Pattern](../images/strategy.png)


