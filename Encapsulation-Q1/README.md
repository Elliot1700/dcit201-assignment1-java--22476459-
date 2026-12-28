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
[=== STAFF PAYROLL ===
ID: EMP001 | Name: Kwame Mensah | Role: Salaried | Pay: GHS 5000.00
ID: EMP002 | Name: Ama Serwaa | Role: Hourly | Pay: GHS 4750.00
ID: EMP003 | Name: Kofi Boateng | Role: Commission | Pay: GHS 6000.00
ID: EMP004 | Name: Esi Nyarko | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 16950.00
Bonus (10%) for Kwame Mensah: GHS 500.00
Bonus (15%) for Kwame Mensah: GHS 750.00

=== DESCRIPTIONS ===
Kwame Mensah is on a fixed amount.
Ama Serwaa worked 180.0 hours.
Kofi Boateng sold GHS 50000.0.
Esi Nyarko is on a fixed amount.]
```

### Explanation

**Which parts show compile-time polymorphism, and which show run-time polymorphism?**

[Compile-time polymorphism is seen Payroll.java and calculate bonus. On the other hand, Run-time polymorphism is seen in calculatePay(), getRole(), and toString() on elements of the employee arry.]

**Why does each employee print the correct role in an Employee[] array?**

[The array holds super class references but each element points to a specific subclass object.]

## Question 4: Abstraction (Student Notification Service)

### How to run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
[FAILED [Email]: Invalid recipient 'invalid-email.com'
Sent via SMS to 0555987654 | Message: "Dear Student, please note that..." | Cost: GHS 0.10

Total Cost of Valid Notifications: GHS 0.15

=== SCHEDULING ALL SCHEDULABLE VALID NOTIFICATIONS ===
SMS to 0244123456 scheduled for 2025-05-10 09:00
Email to student@university.edu.gh scheduled for 2025-05-10 09:00
SMS to 0555987654 scheduled for 2025-05-10 09:00
PS C:\Users\user\OneDrive\Desktop\Pace\dcit201-assignment1-java--22476459-> ]
```

### Trying new Notification(...)

Compiler error:

[error: Notification is absent; cannot be intantiated]

[Notification is declared abstract, meaning it is an incomplete blueprint designed only to be subclassed. It contains abstract methods (getChannel(), isValidRecipient(), getCost()) with no bodies, so Java forbids creating direct instances of it.]

**Why is Notification an abstract class while Schedulable is an interface?**

[Notification is declared abstract, meaning it is an incomplete blueprint designed only to be subclassed. It contains abstract methods (getChannel(), isValidRecipient(), getCost()) with no bodies, so Java forbids creating direct instances of it.]

## AI Usage Statement

[I used ChatGPT to explain the assignment and used it to rectifer mistakes in my code.]