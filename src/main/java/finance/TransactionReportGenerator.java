package finance;

import java.util.List;
import java.util.Map;

public abstract class TransactionReportGenerator {
    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printExpense(String title, Transaction expense) {
        System.out.println(title + ": " + (expense == null ? "немає витрат" : expense.getDescription() + " " + expense.getAmount()));
    }

    public static void printExpensesChart(String title, Map<String, Double> expenses) {
        System.out.println(title + " (* = 1000 грн):");
        expenses.forEach((key, sum) -> System.out.println(key + ": " + "*".repeat((int) (sum / 1000)) + " " + sum));
    }
}
