package FalconBank;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionRecord {
    public String username;
    public String transactionType;
    public BigDecimal amount;
    public LocalDateTime timestamp;

    public TransactionRecord(String username, String transactionType, BigDecimal amount) {
        this.username = username;
        this.transactionType = transactionType;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }
}
