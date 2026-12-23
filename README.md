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