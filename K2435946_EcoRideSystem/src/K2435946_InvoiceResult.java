// K2435946_InvoiceResult

public class K2435946_InvoiceResult {
    public double basePrice;
    public double extraKmCharge;
    public double discount;
    public double tax;
    public double deposit;
    public double finalPayable;

    @Override
    public String toString() {
        return String.format(
                "Base Price: LKR %.2f%nExtra KM Charge: LKR %.2f%nDiscount: LKR %.2f% nTax: LKR %.2f%nDeposit: LKR %.2f%nFinal Payable: LKR %.2f",
                basePrice, extraKmCharge, discount, tax, deposit, finalPayable
        );
    }
}
