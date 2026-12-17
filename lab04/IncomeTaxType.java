public class IncomeTaxType extends TaxType {

    private static final double TAX_RATE = 0.13;

    public double calculateTaxFor(double amount) {
        return amount * TAX_RATE;
    }
}
