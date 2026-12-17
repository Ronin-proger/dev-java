public class VATaxType extends TaxType {

    private static final double TAX_RATE = 0.18;

    public double calculateTaxFor(double amount) {
        return amount * TAX_RATE;
    }
}
