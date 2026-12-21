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

## Question 2: Inheritance(Transport Fares)

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 18.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: GR-9012-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 50.00

Reg: GR-3456-24 | Capacity: 40 | Company: STC | Wi-Fi: Available
Fare for 20 km: GHS 75.00
```



### Answer
                  Vehicle
                     |
          +----------+----------+
          |          |          |
        Trotro      Taxi    IntercityBus
                                |
                              VipBus

Compiler Error:
'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final.
Explanation: The error occurs because getRegistrationNumber() is declared with the final keyword in the parent class Vehicle, which prevents child classes such as Taxi from overriding it. This is a **compile-time error**, meaning the program will not build or run. The Vehicle class makes the method final because the registration number uniquely identifies a vehicle, and subclasses should not be allowed to change or misrepresent that identity. If Taxi could override the method, a vehicle could report a false registration number or create confusion by reporting another vehicle's identity.


## *Question 3: Polymorphism (Employee Payroll)*

### *How to run*
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### *Output*
```text
E001 | Ama Mensah | Salaried | GHS 3000.00
H001 | Kofi Boateng | Hourly | GHS 1900.00
C001 | Kwame Asante | Commission | GHS 2500.00
I001 | Akosua Owusu | Intern | GHS 1200.00
Total payroll: GHS 8600.0
Default bonus: GHS 300.0
Custom bonus (15%): GHS 450.0
Ama Mensah is on a fixed amount.
Kofi Boateng works 180.0 hours.
Kwame Asante has made sales of GHS 10000.0.
Akosua Owusu is on a fixed amount.
```

### *Answer*

Compile-time polymorphism is demonstrated by the two calculateBonus() methods in the Payroll class. They have the same name but different parameters. The compiler decides which method to call based on the number and types of arguments supplied.

Run-time polymorphism is demonstrated through method overriding in calculatePay() and getRole(). Java decides which version of an overridden method to execute at run time based on the actual object.

Even though the array is declared as Employee[], it can store objects of subclasses such as HourlyEmployee, CommissionEmployee and Intern. When an overridden method is called, Java uses the actual object's class rather than just the variable's declared type. This allows each employee to display the correct role and calculate the correct pay.