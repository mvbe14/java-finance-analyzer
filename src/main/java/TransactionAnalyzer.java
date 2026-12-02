import java.util.*;
import java.time.*;
import java.time.format.*;

public class TransactionAnalyzer {
    private final List<Transaction> transactions;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu");

    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = List.copyOf(transactions);
    }

    public double calculateTotalBalance() {
        double balance = 0;
        for (Transaction t : transactions) balance += t.getAmount();
        return balance;
    }

    public int countTransactionsByMonth(String monthYear) {
        int count = 0;
        for (Transaction t : transactions) if (month(t).equals(monthYear)) count++;
        return count;
    }

    private String month(Transaction t) {
        return LocalDate.parse(t.getDate(), formatter).format(DateTimeFormatter.ofPattern("MM-uuuu"));
    }

    public List<Transaction> findTopExpenses() {
        return transactions.stream().filter(t -> t.getAmount() < 0).sorted(Comparator.comparingDouble(Transaction::getAmount)).limit(10).toList();
    }

    public List<Transaction> expensesBetween(LocalDate from, LocalDate to) {
        return transactions.stream().filter(t -> t.getAmount() < 0).filter(t -> {
            LocalDate d = LocalDate.parse(t.getDate(), formatter);
            return !d.isBefore(from) && !d.isAfter(to);
        }).toList();
    }

    public Optional<Transaction> largestExpense(LocalDate from, LocalDate to) {
        return expensesBetween(from, to).stream().min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public Optional<Transaction> smallestExpense(LocalDate from, LocalDate to) {
        return expensesBetween(from, to).stream().max(Comparator.comparingDouble(Transaction::getAmount));
    }

    public Map<String, Double> expensesByCategory() {
        Map<String, Double> m = new TreeMap<>();
        for (Transaction t : transactions)
            if (t.getAmount() < 0) m.merge(t.getDescription(), -t.getAmount(), Double::sum);
        return m;
    }

    public Map<String, Double> expensesByMonth() {
        Map<String, Double> m = new TreeMap<>();
        for (Transaction t : transactions) if (t.getAmount() < 0) m.merge(month(t), -t.getAmount(), Double::sum);
        return m;
    }
}
