# dcit201-assignment1-java--22476459-

**Name:** Dentor Elliot Teye
**Student ID:** Dentor Elliot Teye
**Repository:** https://github.com/[Elliot1700]/dcit201-assignment1-java--22476459-

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output


======== DEPOSIT TESTS ========
Deposit 100 to wallet1: true
Deposit -50 to wallet1: false
======== WITHDRAWAL TESTS ========
WITHDRAWAL SUCCESSFUL: false
Insufficient funds: false
Incorrect PIN: false
Breaks daily limit: false
======== TRANSFER TEST ========
Successful Transfer: true
======== CHANGE PIN TEST ========
Successful Change PIN: true
Withdraw with new PIN: false
======== INVALID PHONE TESTS ========
Transfer to self: false
Transfer to null: false
Withdraw Infinity: false
======== FINAL WALLET DETAILS ========
Wallet1 
Wallet2 
Wallet1 Transactions: 2
Wallet2 Transactions: 1

### Explanation

 Why is there no setBalance() or getPin().What could go wrong if balance were public.?**

[Encapsulation keeps sensitive data private so it can be accessed and modified through validated methods, preventing invalidate states, security leaks and bypassed rules.]

## Question 2: Inheritance (Transport Fares)

### How to run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
[Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina
Fare for 20 km: GH?26.0
------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: true
Fare for 20 km: GH?360.0
------------------------
Reg: GT-1111-24 | Capacity: 45 | Company: STC
Fare for 20 km: GH?60.0
------------------------
Reg: GT-2222-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GH?105.0
------------------------]
```

### Class hierarchy

```
[===========Vehicle==========]
[==Trotro==Taxi==IntercityBus==]
[==================VipBus=====]
```

### Overriding getRegistrationNumber() in Taxi

Compiler error:

```
[]PS C: \Users\user\OneDrive\Desktop\Pace\dcit201-assignment1-java--22476459-> & 'C: \Users\u serl.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe
•*-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\user\OneDrive\Desktop\Pace\dci
t201-assignment1-java--22476459-\bin' 'VehicleTest' Error: Could not find or load main class VehicleTest
Caused by: java. lang.ClassNotFoundException: VehicleTest
4 PS C: \Users\user|OneDrive\Desktop\Pace\dcit201-assignment1-java--22476459->
```

[This means java is trying to run Vehicle Test, but it cannot find the compiled the file in the specified location]

## Question 3: Polymorphism (Staff Payroll)

### How to run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
[Paste your actual output here]
```

### Explanation

**Which parts show compile-time polymorphism, and which show run-time polymorphism?**

[Your answer]

**Why does each employee print the correct role in an Employee[] array?**

[Your answer]

## Question 4: Abstraction (Student Notification Service)

### How to run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
[Paste your actual output here]
```

### Trying new Notification(...)

Compiler error:

[Paste the error here]

[Your explanation]

**Why is Notification an abstract class while Schedulable is an interface?**

[Your answer]

## AI Usage Statement

[State which AI tool you used and how.]