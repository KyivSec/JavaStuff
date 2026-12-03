package finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class TransactionCSVReaderTest {
    @Test
    void testReadTransactions() {
        String filePath = getClass().getResource("/transactions.csv").toString();

        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        Assertions.assertEquals(3, transactions.size());
        Assertions.assertEquals(new Transaction("15-02-2023", -20.0, "Витрата"), transactions.get(1));
    }
}
