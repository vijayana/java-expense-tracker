# MOP + Learning Document: Java Step By Step
Project: Expense Tracker - 1 Program, 10 Steps
Student: Vijayan
Java Version: 17.0.21.1
OS: macOS - MacBook Air
Folder: ~/java-learn

## 1. Objective
Install Java and build 1 program from Hello World to OOP + File Saving, adding 1 feature at a time.

## 2. Prerequisites
- MacBook Air with Terminal
- Homebrew installed
- Internet
- No prior Java needed
- GitHub account: vijayana
- Editor: VS Code or IntelliJ

## 3. Installation Steps - MOP
Step A - Check existing Java:
java -version
javac -version

Step B - Install if missing:
brew update
brew install openjdk@21

Step C - Set JAVA_HOME:
echo 'export JAVA_HOME=$(/usr/libexec/java_home)' >> ~/.zshrc
source ~/.zshrc
echo $JAVA_HOME

Step D - Create project folder:
mkdir -p ~/java-learn
cd ~/java-learn

## 4. Verification - Must Pass
java -version
javac -version
echo $JAVA_HOME
Expected: openjdk 17.0.21.1 or 21, javac same, JAVA_HOME shows path
Your Actual Result: PASSED - Java 17.0.21.1

## 5. How To Compile and Run
javac ExpenseTracker.java Expense.java
java ExpenseTracker

## 6. The 10 Steps
Step 1 - Hello World: class, main, System.out.println
Step 2 - Variables: String, double, int, boolean
Step 3 - User Input: Scanner, nextLine, nextDouble
Step 4 - If-Else: if, else if, else
Step 5 - Loops + Total: while(true), break, total accumulation
Step 6 - Methods: askName, askAmount, addExpense, showSummary
Step 7 - ArrayList: ArrayList, for loop, add, get, size
Step 8 - OOP: Expense.java, new Expense(), constructor, this, toString
Step 9 - File Saving: FileWriter, File, try-catch, expenses.txt
Step 10 - Final Polish: Menu 1-4, Double.parseDouble, String.format("%.2f")

## 7. Final Files
- ExpenseTracker.java
- Expense.java
- expenses.txt (personal data, not pushed)
- README.md
- JAVA-MOP.md (this file)

## 8. Status: COMPLETED
