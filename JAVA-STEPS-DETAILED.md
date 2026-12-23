# Java - Detailed Step By Step Progress
Project: Expense Tracker
From Step 1 to Step 10 - What we did in each step

## Step 1 - Hello World
Goal: Verify Java works.
Learned: class, public static void main, System.out.println
Test: Printed My Expense Tracker - PASS

## Step 2 - Variables
Goal: Store data.
Learned: String, double, int, boolean
Test: Hardcoded Food RM 12.50 - PASS

## Step 3 - User Input
Goal: Let user type.
Learned: Scanner, nextLine(), nextDouble()
Bug: After nextDouble(), nextLine() skips - fixed with extra scanner.nextLine()
Test: Typed Mamak + 15 - PASS

## Step 4 - If-Else
Goal: Make decisions.
Learned: if, else if, else
Logic: >100 Expensive, >50 Medium, else OK
Test: 120, 60, 10 - PASS

## Step 5 - Loops + Total
Goal: Add many expenses.
Learned: while(true), break, total = total + amount
Logic: Type exit to stop, then show Summary
Test: 3 expenses + exit - PASS

## Step 6 - Methods
Goal: Clean code.
Learned: askName(), askAmount(), addExpense(), showSummary()
Bug Fixed: Empty name rejected
New: Average = total / count
Test: PASS

## Step 7 - ArrayList
Goal: Remember history.
Learned: ArrayList, add(), get(), size(), for loop
Why: Before we only knew total, now we keep full list
Test: History printed - PASS

## Step 8 - OOP
Goal: Use Objects.
Learned: Expense.java, constructor, this, toString()
Why: 1 list of Expense objects is safer than 2 lists
Test: History via objects - PASS

## Step 9 - File Saving
Goal: Data survives restart.
Learned: FileWriter, File, try-catch, IOException
File: expenses.txt, format name,amount
Test: Re-ran program, old expense still there - PASS

## Step 10 - Final Polish + Menu
Goal: Make it a real app.
Learned: Menu, Double.parseDouble(), NumberFormatException, String.format("%.2f")
Menu: 1 Add, 2 Show All, 3 Show Summary, 4 Exit
Bug Fixed: abc as amount no longer crashes, shows Invalid amount
Bug Fixed: 12.5 now shows as RM 12.50
Test: PASS - FINAL

Summary: Hello World to Full App with OOP + File + Menu + Validation
Status: COMPLETED
Next: Project 2 - To-Do List
