# 🧮 Java Calculator Application

This is a simple console-based calculator application written in **Java**.  
It allows a user to perform **Addition, Subtraction, Multiplication, and Division** on two integers.

---

## 📌 Features
- Interactive console input using `Scanner`
- Four basic arithmetic operations:
  - Addition  
  - Subtraction  
  - Multiplication  
  - Division (with exception handling for divide-by-zero)  
- User-friendly prompts and error handling
---

## ⚙️ How It Works
1. When the program runs, the user is greeted and asked to select an operation:
For Addition enter '1'
For Subtraction enter '2'
For Multiplication enter '3'
For Division enter '4'

2. Based on the choice, the program asks for **two integers**.  
3. It performs the selected operation and displays the result.  
4. If division by zero is attempted, the program handles it gracefully by displaying an error message.

---

## 🚀 How to Run
1. Make sure you have **Java JDK (8 or later)** installed.  
Check with:
java -version
2. Save both files `starting.java` and `Operations.java` in the same folder.
3. Compile both files:
javac starting.java Operations.java
4. Run the program:
java starting

---

## 📝 Example Run
Hello User, Welcome to the calculation application
Select one of the following:
For Addition enter '1'
For Subtraction enter '2'
For Multiplication enter '3'
For Division enter '4'
Please enter what kind of calculation you need to perform
1
You have selected '1' for addition
Enter an integer 1: 10
Enter an integer 2: 20
30

---

## ⚠️ Notes
- Only integer calculations are currently supported.  
- Division results in integer division (`10 / 3 → 3` instead of `3.33`).  
- If division by **zero** is attempted, an error is caught and displayed.

---

## 🔮 Possible Improvements
- Add support for **floating-point numbers (`double`)**.  
- Allow **continuous operations** instead of terminating after one operation.  
- Implement the `ask()` method to let the user continue without restarting the program.  
- Better exception handling and input validation.  

