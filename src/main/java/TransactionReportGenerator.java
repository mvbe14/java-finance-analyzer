import java.util.*;

public class TransactionReportGenerator {
    public void printBalanceReport(double total) {
        System.out.println("Загальний баланс: " + total);
    }

    public void printTransactionsCountByMonth(String month, int count) {
        System.out.println(month + ": " + count);
    }

    public void printTopExpensesReport(List<Transaction> expenses) {
        System.out.println("10 найбільших витрат:");
        expenses.forEach(System.out::println);
    }

    public void printExpenseReport(String title, Map<String, Double> data) {
        System.out.println(title + " (* = 1000 грн)");
        data.forEach((k, v) -> System.out.printf("%s: %.2f %s%n", k, v, "*".repeat((int) Math.min(1000, v / 1000))));
    }
}

