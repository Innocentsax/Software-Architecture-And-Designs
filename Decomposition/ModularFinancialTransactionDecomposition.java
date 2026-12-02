
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Exercise {

    // Part 1: Data Transfer Objects

    static class Transaction {
        private final String id;
        private final String description;
        private final double amount;
        private final String currency;

        public Transaction(String id, String description, double amount, String currency) {
            this.id = id;
            this.description = description;
            this.amount = amount;
            this.currency = currency;
        }

        public String getId() {
            return id;
        }

        public String getDescription() {
            return description;
        }

        public double getAmount() {
            return amount;
        }

        public String getCurrency() {
            return currency;
        }
    }

    static class ProcessedTransaction {
        private final String id;
        private final String description;
        private final double originalAmount;
        private final String originalCurrency;
        private final double convertedAmount;
        private final Category category;
        private final double fee;
        private final double netAmount;

        public ProcessedTransaction(
                String id,
                String description,
                double originalAmount,
                String originalCurrency,
                double convertedAmount,
                Category category,
                double fee,
                double netAmount) {

            this.id = id;
            this.description = description;
            this.originalAmount = originalAmount;
            this.originalCurrency = originalCurrency;
            this.convertedAmount = convertedAmount;
            this.category = category;
            this.fee = fee;
            this.netAmount = netAmount;
        }

        public String getId() {
            return id;
        }

        public String getDescription() {
            return description;
        }

        public double getOriginalAmount() {
            return originalAmount;
        }

        public String getOriginalCurrency() {
            return originalCurrency;
        }

        public double getConvertedAmount() {
            return convertedAmount;
        }

        public Category getCategory() {
            return category;
        }

        public double getFee() {
            return fee;
        }

        public double getNetAmount() {
            return netAmount;
        }
    }

    enum Category {
        INCOME,
        EXPENSE,
        TRANSFER
    }

    // Part 2: Transaction Parser

    static class TransactionParser {

        public List<Transaction> parse(List<String> rawRecords) {
            List<Transaction> transactions = new ArrayList<>();

            for (String record : rawRecords) {
                String[] parts = record.split(",", -1);

                if (parts.length != 4) {
                    System.err.println("Malformed record skipped: " + record);
                    continue;
                }

                try {
                    String id = parts[0].trim();
                    String description = parts[1].trim();
                    double amount = Double.parseDouble(parts[2].trim());
                    String currency = parts[3].trim();

                    transactions.add(
                            new Transaction(id, description, amount, currency)
                    );

                } catch (NumberFormatException e) {
                    System.err.println("Malformed record skipped: " + record);
                }
            }

            return transactions;
        }
    }

    // Part 3: Transaction Categorizer

    static class TransactionCategorizer {

        public Category categorize(Transaction transaction) {
            String description = transaction.getDescription().toLowerCase();

            if (description.contains("salary") ||
                    description.contains("dividend")) {
                return Category.INCOME;
            }

            if (description.contains("rent") ||
                    description.contains("groceries") ||
                    description.contains("coffee")) {
                return Category.EXPENSE;
            }

            if (description.contains("transfer") ||
                    description.contains("wire")) {
                return Category.TRANSFER;
            }

            return Category.EXPENSE;
        }
    }

    // Part 4: Currency Converter

    static class CurrencyConverter {

        public double convertToBaseCurrency(double amount, String sourceCurrency) {
            double rate;

            switch (sourceCurrency.toUpperCase()) {
                case "EUR":
                    rate = 1.0;
                    break;

                case "USD":
                    rate = 0.85;
                    break;

                case "GBP":
                    rate = 1.15;
                    break;

                default:
                    rate = 0.50;
                    break;
            }

            return Math.round(amount * rate * 100.0) / 100.0;
        }
    }

    // Part 5: Fee Calculator

    static class FeeCalculator {

        public double calculateFee(Category category, double convertedAmount) {
            double feeRate;

            switch (category) {
                case INCOME:
                    feeRate = 0.0;
                    break;

                case EXPENSE:
                    feeRate = 0.02;
                    break;

                case TRANSFER:
                    feeRate = 0.015;
                    break;

                default:
                    feeRate = 0.0;
            }

            return Math.round(convertedAmount * feeRate * 100.0) / 100.0;
        }
    }

    // Part 6: Report Formatter

    static class ReportFormatter {

        public String format(List<ProcessedTransaction> transactions) {
            StringBuilder report = new StringBuilder();

            double totalConverted = 0.0;
            double totalFee = 0.0;
            double totalNet = 0.0;

            report.append("| ID | Description | Original | Converted (EUR) | Category | Fee | Net |\n");
            report.append("|---|---|---|---|---|---|---|\n");

            for (ProcessedTransaction transaction : transactions) {

                report.append(String.format(
                        Locale.US,
                        "| %s | %s | %.2f %s | %.2f | %s | %.2f | %.2f |\n",
                        transaction.getId(),
                        transaction.getDescription(),
                        transaction.getOriginalAmount(),
                        transaction.getOriginalCurrency(),
                        transaction.getConvertedAmount(),
                        transaction.getCategory(),
                        transaction.getFee(),
                        transaction.getNetAmount()
                ));

                totalConverted += transaction.getConvertedAmount();
                totalFee += transaction.getFee();
                totalNet += transaction.getNetAmount();
            }

            report.append(String.format(
                    Locale.US,
                    "| | TOTAL | | %.2f | | %.2f | %.2f |\n",
                    totalConverted,
                    totalFee,
                    totalNet
            ));

            return report.toString();
        }
    }

    // Part 7: Orchestration

    public static void main(String[] args) {

        // Instantiate exactly one instance of each component
        TransactionParser parser = new TransactionParser();
        TransactionCategorizer categorizer = new TransactionCategorizer();
        CurrencyConverter converter = new CurrencyConverter();
        FeeCalculator feeCalculator = new FeeCalculator();
        ReportFormatter formatter = new ReportFormatter();

        // Raw transaction records
        List<String> rawRecords = List.of(
                "TX001,Monthly Salary,5000.00,USD",
                "TX002,Office Rent Payment,1200.00,EUR",
                "INVALID RECORD",
                "TX003,Investment Dividend,150.50,USD",
                "TX004,Wire to Savings Account,300.00,GBP",
                "TX005,Local Coffee Shop,NOT_A_NUMBER,EUR"
        );

        // Step 1: Parse raw records
        List<Transaction> transactions = parser.parse(rawRecords);

        // Step 2: Process transactions
        List<ProcessedTransaction> processedTransactions = new ArrayList<>();

        for (Transaction transaction : transactions) {

            Category category = categorizer.categorize(transaction);

            double convertedAmount = converter.convertToBaseCurrency(
                    transaction.getAmount(),
                    transaction.getCurrency()
            );

            double fee = feeCalculator.calculateFee(
                    category,
                    convertedAmount
            );

            double netAmount = convertedAmount - fee;

            ProcessedTransaction processed = new ProcessedTransaction(
                    transaction.getId(),
                    transaction.getDescription(),
                    transaction.getAmount(),
                    transaction.getCurrency(),
                    convertedAmount,
                    category,
                    fee,
                    netAmount
            );

            processedTransactions.add(processed);
        }

        // Step 3: Format and print the report
        String report = formatter.format(processedTransactions);

        System.out.println(report);
    }
}
