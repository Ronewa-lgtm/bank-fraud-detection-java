import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private static int transactionCounter = 1000;

    private int id;
    private String type;
    private double amount;
    private String location;
    private LocalDateTime dateTime;
    private boolean flagged;
    private int riskScore;
    private String fraudReason;

    public Transaction(String type, double amount, String location) {
        this.id = ++transactionCounter;
        this.type = type;
        this.amount = amount;
        this.location = location;
        this.dateTime = LocalDateTime.now();
        this.flagged = false;
        this.riskScore = 0;
        this.fraudReason = "";
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public String getFraudReason() {
        return fraudReason;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public void setFraudReason(String fraudReason) {
        this.fraudReason = fraudReason;
    }

    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println("--------------------------------");
        System.out.println("Transaction ID: " + id);
        System.out.println("Type: " + type);
        System.out.printf("Amount: R%.2f%n", amount);
        System.out.println("Location: " + location);
        System.out.println("Date: " + dateTime.format(formatter));

        if (flagged) {
            System.out.println("Status: ⚠ FLAGGED");
            System.out.println("Risk Score: " + riskScore + "/100");
            System.out.println("Reason: " + fraudReason);
        } else {
            System.out.println("Status: ✓ SAFE");
            System.out.println("Risk Score: " + riskScore + "/100");
        }

        System.out.println("--------------------------------");
    }
}