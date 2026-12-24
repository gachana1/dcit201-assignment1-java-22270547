# DCIT 201 Assignment 1

Name: Achana Godfred
Student ID: 22270547
Repository: https://github.com/gachana1/dcit201-assignment1-java-22270547

## Question 1: Encapsulation

How to run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 10000: true
Deposit -50 (should fail): false
Wrong PIN (should fail): false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self (should fail): false
More than balance (should fail): false
Over daily limit (should fail): false
Change PIN: true
Old PIN (should fail): false
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (055****543): GHS 300.00
```

Answer:

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret. If balance were public, any code could change it without a PIN, ignore the daily limit or even make it negative.

## Use of AI

I used Claude (an AI tool) to guide me through this assignment.

## Question 2: Inheritance

How to run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 35 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

Class hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error when overriding getRegistrationNumber() in Taxi:

```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

Explanation:

The compiler refused because getRegistrationNumber() is declared final in Vehicle. A final method cannot be overridden, so no subclass can change how a registration number is reported.

## Question 3: Polymorphism

How to run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
E001 | Akosua Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 3500.00
E003 | Efua Sam | Commission | GHS 2500.00
E004 | Kwame Asare | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Sam sold GHS 20000.00
Kwame Asare is on a fixed amount
```

Answer:

Compile-time polymorphism is shown by the two overloaded calculateBonus methods in Payroll. The compiler picks one based on the arguments.

Run-time polymorphism is shown by the subclasses overriding calculatePay() and getRole().

Each employee prints the correct role, although the array is Employee[], because Java looks at the actual object at run time to decide which method to run.