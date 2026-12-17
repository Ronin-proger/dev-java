public class ProgressiveTaxType extends TaxType {

    private static final double LOW_RATE = 0.10;
    private static final double HIGH_RATE = 0.15;
    private static final double LIMIT = 100000;

    public double calculateTaxFor(double amount) {
        if (amount <= LIMIT) {
            return amount * LOW_RATE;
        }
        return amount * HIGH_RATE;
    }
}
