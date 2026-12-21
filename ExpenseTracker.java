import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class ExpenseTracker {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Expense> expenses = new ArrayList<>();
    static String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        loadFromFile();
        System.out.println("Welcome! Loaded " + expenses.size() + " expenses.");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Expense");
            System.out.println("2. Show All");
            System.out.println("3. Show Summary");
            System.out.println("4. Exit");
            System.out.print("Choose (1-4): ");
            String choice = input.nextLine();

            if (choice.equals("1")) {
                addExpenseFlow();
            } else if (choice.equals("2")) {
                showAll();
            } else if (choice.equals("3")) {
                showSummary();
            } else if (choice.equals("4")) {
                System.out.println("Bye! Data saved.");
                break;
            } else {
                System.out.println("Invalid choice, try 1-4.");
            }
        }
        input.close();
    }

    static void addExpenseFlow() {
        System.out.print("Enter expense name: ");
        String name = input.nextLine();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        System.out.print("Enter amount: RM ");
        try {
            double amount = Double.parseDouble(input.nextLine());
            expenses.add(new Expense(name, amount));
            saveToFile();
            System.out.println("Added: " + name + " - RM " + String.format("%.2f", amount));
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Please type numbers only, like 14.50");
        }
    }

    static void showAll() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            System.out.println((i + 1) + ". " + e.name + " - RM " + String.format("%.2f", e.amount));
        }
    }

    static void showSummary() {
        double total = 0;
        for (Expense e : expenses) total += e.amount;
        System.out.println("\n--- Summary ---");
        System.out.println("Count: " + expenses.size());
        System.out.println("Total: RM " + String.format("%.2f", total));
        if (!expenses.isEmpty()) {
            System.out.println("Average: RM " + String.format("%.2f", total / expenses.size()));
        }
    }

    static void saveToFile() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            for (Expense e : expenses) writer.write(e.name + "," + e.amount + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;
            Scanner fs = new Scanner(file);
            while (fs.hasNextLine()) {
                String[] parts = fs.nextLine().split(",");
                expenses.add(new Expense(parts[0], Double.parseDouble(parts[1])));
            }
            fs.close();
        } catch (Exception e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }
}