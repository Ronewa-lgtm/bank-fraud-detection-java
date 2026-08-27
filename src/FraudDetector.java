import java.time.LocalDateTime;
import java.util.ArrayList;

public class FraudDetector {

    public static void analyse(Transaction transaction,
                               Account account) {

        int riskScore = 0;
        ArrayList<String> reasons = new ArrayList<>();

 
        if (transaction.getAmount() >= 10000) {

            riskScore += 30;

            reasons.add(
                    "Unusually large transaction"
            );
        }



        if (transaction.getAmount() >= 25000) {

            riskScore += 20;

            reasons.add(
                    "Transaction exceeds high-value threshold"
            );
        }


        if (!transaction.getLocation()
                .equalsIgnoreCase(account.getUsualLocation())) {

            riskScore += 25;

            reasons.add(
                    "Transaction occurred in unusual location"
            );
        }


        LocalDateTime time =
                transaction.getDateTime();

        int hour = time.getHour();

        if (hour >= 0 && hour <= 4) {

            riskScore += 20;

            reasons.add(
                    "Transaction occurred during unusual hours"
            );
        }


        int recentTransactions = 0;

        for (Transaction t : account.getTransactions()) {

            if (t == transaction) {
                continue;
            }

            long minutes =
                    java.time.Duration.between(
                            t.getDateTime(),
                            transaction.getDateTime()
                    ).toMinutes();

            if (minutes <= 10) {
                recentTransactions++;
            }
        }

        if (recentTransactions >= 3) {

            riskScore += 20;

            reasons.add(
                    "Multiple transactions detected within 10 minutes"
            );
        }

        if (riskScore > 100) {
            riskScore = 100;
        }


        transaction.setRiskScore(riskScore);

        if (riskScore >= 50) {

            transaction.setFlagged(true);

            transaction.setFraudReason(
                    String.join(", ", reasons)
            );

        } else {

            transaction.setFlagged(false);

            transaction.setFraudReason(
                    "No major fraud indicators detected"
            );
        }
    }
}
