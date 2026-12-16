# DCIT 201 Assignment 1: OOP Principles in Java

Name: Sachey Valikem Selorm  
Student ID: 22474073  
Repository: https://github.com/coderzrobotics2-spec/dcit201-assignment1-java-22474073

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit 9000: true
Invalid deposit -50: false
Withdraw 100, wrong PIN: false
Withdraw 1000, right PIN: true
Transfer 2000 from Ama to Kofi: true
Kofi withdraws 5000 (more than balance): false
Ama withdraws 2500 (breaks daily limit): false
Change PIN: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Ama transactions: 4
Kofi transactions: 1
Ama Mensah (024****567): GHS 5900.00
Kofi Boateng (055****567): GHS 2000.00
```



### Answer
The class does not have a setBalance method because the balance should only be modified through controlled operations such as deposits, withdrawals and transfers. It also does not have a getPin method because the PIN is sensitive information and should never be exposed to other classes. If the balance were public, other classes could change it directly, allowing unauthorized deposits, negative balances and bypassing transaction limits. Keeping these fields private protects the wallet's data and ensures that all transactions follow the validation rules defined in the class. This demonstrates the principle of encapsulation in Java.