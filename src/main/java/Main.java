import java.time.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String source = args.length > 0 ? args[0] : "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = new TransactionCSVReader().readTransactions(source);
        transactions.forEach(System.out::println);
        TransactionAnalyzer a = new TransactionAnalyzer(transactions);
        TransactionReportGenerator r = new TransactionReportGenerator();
        String month = args.length > 1 ? args[1] : "01-2024";
        r.printBalanceReport(a.calculateTotalBalance());
        r.printTransactionsCountByMonth(month, a.countTransactionsByMonth(month));
        r.printTopExpensesReport(a.findTopExpenses());
        YearMonth period = YearMonth.parse(month, java.time.format.DateTimeFormatter.ofPattern("MM-uuuu"));
        System.out.println("Максимальна витрата: " + a.largestExpense(period.atDay(1), period.atEndOfMonth()));
        System.out.println("Мінімальна витрата: " + a.smallestExpense(period.atDay(1), period.atEndOfMonth()));
        r.printExpenseReport("Категорії", a.expensesByCategory());
        r.printExpenseReport("Місяці", a.expensesByMonth());
    }
}
