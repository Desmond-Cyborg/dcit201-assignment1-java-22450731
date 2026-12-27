# DCIT 201 Assignment 1: Java

**Name:** Afful Desmond Baidoo  
**Student ID:** 22450731  
**GitHub repository:** https://github.com/Desmond-Cyborg/dcit201-assignment1-java-22450731
## Project structure

- `q1-encapsulation` — Mobile money wallet
- `q2-inheritance` — Vehicle fare system
- `q3-polymorphism` — Employee payroll
- `q4-abstraction` — Notification system
## How to compile and run

Open PowerShell at the repository’s top-level folder. Run one question’s commands at a time.

### Question 1

```powershell
cd .\q1-encapsulation
javac *.java
java WalletTest
```
### Question 2
```powershell
cd .\q2-inheritance
javac *.java
java VehicleTest
```
### Question 3
```powershell
cd .\q3-polymorphism
javac *.java
java PayrollTest
```
### Question 4
```powershell
cd .\q4-abstraction
javac *.java
java NotificationTest
```
## Sample results

- **Q1:** Wallet operations completed. Ama's final balance was GHS 5,500.00 and Kofi's was GHS 500.00.
- **Q2:** For a 20 km trip, fares were GHS 18.00 for the Trotro, GHS 42.00 for the Taxi, GHS 50.00 for the IntercityBus, and GHS 90.00 for the VipBus.
- **Q3:** Total payroll was GHS 10,700.00. The default bonus was GHS 300.00 and the custom bonus was GHS 600.00.
- **Q4:** Valid notifications were sent, the invalid email was rejected, SMS cost was GHS 0.05, and SMS and email scheduling messages were displayed.
## OOP concepts demonstrated

### Question 1: Encapsulation

The `MoMoWallet` class keeps wallet data private and uses methods to control operations such as deposits, withdrawals, and transfers. This prevents other code from changing the balance directly.

MoMoWallet has no setBalance() because balance changes should go through methods that check the transaction rules. It has no getPin() because exposing the PIN would reveal private security information. If balance were public, other code could change it directly, bypassing those checks and causing incorrect or unauthorized balances.
### Question 2: Inheritance

`Vehicle` holds the data and behavior shared by the vehicle types. `Trotro`, `Taxi`, and `IntercityBus` extend `Vehicle`, while `VipBus` extends `IntercityBus`. The subclasses can override fare calculation for their own rules. 
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
  └── VipBus
  ````
  Compiler error:

```text
Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
           ^
  overridden method is final
1 error
```

This happens because `Vehicle` marks `getRegistrationNumber()` as `final`. Java therefore prevents subclasses such as `Taxi` from replacing that method.

### Question 3: Polymorphism

`PayrollTest` stores different employee types in an `Employee` array. When `calculatePay()` is called, Java uses each object’s overridden method, so each employee type calculates pay using its own rules.

Compile-time polymorphism is shown by the overloaded Payroll.calculateBonus methods: one call passes an employee, while the other passes an employee and a rate. Run-time polymorphism is shown by the Employee[] loop. Although each item is referenced as an Employee, Java uses the actual object’s overridden methods to print the correct role and calculate its pay.
### Question 4: Abstraction

`Notification` is an abstract class that provides shared notification data and a common `send()` method. The SMS, email, and push classes provide channel-specific recipient checks. `Schedulable` is an interface implemented by notification types that support scheduling.

Attempting to create a Notification directly produced this compiler error: `NotificationTest.java:38: error: Notification is abstract; cannot be instantiated`. This shows that Java does not allow creating an object directly from an abstract class. Concrete notification classes provide the specific behavior. `Schedulable` is an interface because it describes a capability that different notification classes can implement.
## AI assistance

I used an AI to explain to how to do the assignmemt and I worked on the assignment myself. .
