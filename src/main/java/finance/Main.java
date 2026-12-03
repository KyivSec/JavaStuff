package finance;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        TransactionReportGenerator.printBalanceReport(TransactionAnalyzer.calculateTotalBalance(transactions));

        String monthYear = "01-2024";
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear));

        TransactionReportGenerator.printTopExpensesReport(TransactionAnalyzer.findTopExpenses(transactions));

        String from = "01-12-2023";
        String to = "31-12-2023";
        TransactionReportGenerator.printExpense("Найбільша витрата за " + from + " - " + to, TransactionAnalyzer.findLargestExpense(transactions, from, to));
        TransactionReportGenerator.printExpense("Найменша витрата за " + from + " - " + to, TransactionAnalyzer.findSmallestExpense(transactions, from, to));

        TransactionReportGenerator.printExpensesChart("Витрати по категоріях", TransactionAnalyzer.expensesByCategory(transactions));
        TransactionReportGenerator.printExpensesChart("Витрати по місяцях", TransactionAnalyzer.expensesByMonth(transactions));
    }
}
