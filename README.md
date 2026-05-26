# Bank Account System — Java

A console-based Bank Account System built in Java demonstrating core OOP concepts.

## Features
- Create Savings and Current accounts
- Deposit, Withdraw, Transfer between accounts
- Interest calculation for Savings accounts
- Overdraft support for Current accounts
- Exception handling for invalid transactions
- Account statement generation

## Concepts Used
- Object-Oriented Programming (Classes, Inheritance, Polymorphism)
- Exception Handling (try-catch, custom messages)
- Collections (HashMap for account storage)
- Method Overriding

## Project Structure
```
BankAccountSystem/
├── src/
│   ├── Account.java          # Base account class
│   ├── SavingsAccount.java   # Extends Account, adds interest
│   ├── CurrentAccount.java   # Extends Account, adds overdraft
│   ├── Bank.java             # Manages all accounts
│   └── Main.java             # Entry point / demo
└── README.md
```

## How to Run
```bash
cd src
javac *.java
java Main
```

## Sample Output
```
✓ Savings account created for Alice | Acc No: SAV1001
✓ Deposited ₹10000.0 | New Balance: ₹60000.0
✓ Withdrawn ₹5000.0  | New Balance: ₹25000.0
✓ Transferred ₹8000  to Bob
✓ Interest applied at 4%
```

## Tech Stack
- Java (Core)
- No external libraries
