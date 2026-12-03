package finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class TransactionAnalyzerTest {
    private final List<Transaction> transactions = Arrays.asList(
            new Transaction("01-02-2023", 50.0, "Дохід"),
            new Transaction("15-02-2023", -20.0, "Кава"),
            new Transaction("20-02-2023", -300.0, "Сільпо"),
            new Transaction("05-03-2023", 100.0, "Дохід"),
            new Transaction("10-03-2023", -1500.0, "Сільпо")
    );

    @Test
    void testCalculateTotalBalance() {
        Assertions.assertEquals(-1670.0, TransactionAnalyzer.calculateTotalBalance(transactions));
    }

    @Test
    void testCountTransactionsByMonth() {
        Assertions.assertEquals(3, TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023"));
        Assertions.assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023"));
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> many = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            many.add(new Transaction("01-01-2024", -i, "Витрата " + i));
        }
        many.add(new Transaction("01-01-2024", 500, "Дохід"));

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(many);

        Assertions.assertEquals(10, top.size());
        Assertions.assertEquals(-12.0, top.get(0).getAmount());
        Assertions.assertEquals(-3.0, top.get(9).getAmount());
    }

    @Test
    void testFindLargestAndSmallestExpense() {
        Assertions.assertEquals(-300.0, TransactionAnalyzer.findLargestExpense(transactions, "01-02-2023", "28-02-2023").getAmount());
        Assertions.assertEquals(-20.0, TransactionAnalyzer.findSmallestExpense(transactions, "01-02-2023", "28-02-2023").getAmount());
        Assertions.assertNull(TransactionAnalyzer.findLargestExpense(transactions, "01-01-2023", "31-01-2023"));
    }

    @Test
    void testExpensesByCategoryAndMonth() {
        Assertions.assertEquals(Map.of("Кава", 20.0, "Сільпо", 1800.0), TransactionAnalyzer.expensesByCategory(transactions));
        Assertions.assertEquals(Map.of("02-2023", 320.0, "03-2023", 1500.0), TransactionAnalyzer.expensesByMonth(transactions));
    }
}
