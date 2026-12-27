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
[Paste your actual output here]
```

### Class hierarchy

```
[Your text diagram]
```

### Overriding getRegistrationNumber() in Taxi

Compiler error:

```
[Paste the error here]
```

[Your explanation]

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