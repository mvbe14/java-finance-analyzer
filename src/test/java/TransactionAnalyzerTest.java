import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.io.*;
import java.time.*;

class TransactionAnalyzerTest {
    @Test
    void balance() {
        assertEquals(200, new TransactionAnalyzer(List.of(new Transaction("01-01-2024", 100, "Income"), new Transaction("02-01-2024", -50, "Food"), new Transaction("03-01-2024", 150, "Income"))).calculateTotalBalance(), 0.001);
    }

    @Test
    void month() {
        assertEquals(1, new TransactionAnalyzer(List.of(new Transaction("01-01-2024", 100, "Income"), new Transaction("02-02-2024", -50, "Food"))).countTransactionsByMonth("01-2024"));
    }

    @Test
    void csv() throws Exception {
        var rows = new TransactionCSVReader().parse(new StringReader("Дата,Сума,Категорія\n01-01-2024,-50,Food"));
        assertEquals(1, rows.size());
        assertEquals(-50, rows.getFirst().getAmount(), 0.001);
    }

    @Test
    void top() {
        var rows = new ArrayList<Transaction>();
        for (int i = 1; i <= 12; i++) rows.add(new Transaction("01-01-2024", -i, "Food"));
        rows.add(new Transaction("01-01-2024", 100, "Income"));
        var top = new TransactionAnalyzer(rows).findTopExpenses();
        assertEquals(10, top.size());
        assertEquals(-12, top.getFirst().getAmount(), 0.001);
        assertEquals(-3, top.getLast().getAmount(), 0.001);
    }
}
