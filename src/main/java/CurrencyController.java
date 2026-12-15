public class CurrencyController {

    public double convert(String input, Currency from, Currency to) {

        if (from == null || to == null) {
            throw new IllegalArgumentException("Please select currencies.");
        }

        double amount;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Please enter a valid positive amount.");
        }

        return amount / from.getRate() * to.getRate();
    }
}