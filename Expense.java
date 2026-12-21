public class Expense {
    String name;
    double amount;

    public Expense(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    public String toString() {
        return name + " - RM " + amount;
    }
}