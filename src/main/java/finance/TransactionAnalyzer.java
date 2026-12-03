package finance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class TransactionAnalyzer {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            if (monthYear(transaction).equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparing(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    public static Transaction findLargestExpense(List<Transaction> transactions, String from, String to) {
        return expensesInPeriod(transactions, from, to)
                .min(Comparator.comparing(Transaction::getAmount))
                .orElse(null);
    }

    public static Transaction findSmallestExpense(List<Transaction> transactions, String from, String to) {
        return expensesInPeriod(transactions, from, to)
                .max(Comparator.comparing(Transaction::getAmount))
                .orElse(null);
    }

    public static Map<String, Double> expensesByCategory(List<Transaction> transactions) {
        return sumExpensesBy(transactions, Transaction::getDescription);
    }

    public static Map<String, Double> expensesByMonth(List<Transaction> transactions) {
        return sumExpensesBy(transactions, TransactionAnalyzer::monthYear);
    }

    private static Stream<Transaction> expensesInPeriod(List<Transaction> transactions, String from, String to) {
        LocalDate start = LocalDate.parse(from, DATE_FORMATTER);
        LocalDate end = LocalDate.parse(to, DATE_FORMATTER);
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = LocalDate.parse(t.getDate(), DATE_FORMATTER);
                    return !date.isBefore(start) && !date.isAfter(end);
                });
    }

    private static Map<String, Double> sumExpensesBy(List<Transaction> transactions, Function<Transaction, String> key) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(key, LinkedHashMap::new, Collectors.summingDouble(t -> -t.getAmount())));
    }

    private static String monthYear(Transaction transaction) {
        return LocalDate.parse(transaction.getDate(), DATE_FORMATTER).format(DateTimeFormatter.ofPattern("MM-yyyy"));
    }
}
