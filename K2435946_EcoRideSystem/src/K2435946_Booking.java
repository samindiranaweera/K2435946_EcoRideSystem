// K2435946_Booking


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class K2435946_Booking {
    private String bookingId;
    private K2435946_Customer customer;
    private K2435946_Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalKm;
    private double depositPaid;
    private LocalDate bookingDate;

    public K2435946_Booking(String bookingId, K2435946_Customer customer, K2435946_Vehicle vehicle,
                            LocalDate startDate, LocalDate endDate, int totalKm, double depositPaid, LocalDate bookingDate) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalKm = totalKm;
        this.depositPaid = depositPaid;
        this.bookingDate = bookingDate;
    }

    public String getBookingId() { return bookingId; }
    public K2435946_Customer getCustomer() { return customer; }
    public K2435946_Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getTotalKm() { return totalKm; }
    public double getDepositPaid() { return depositPaid; }
    public LocalDate getBookingDate() { return bookingDate; }

    public void setStartDate(LocalDate d) { this.startDate = d; }
    public void setEndDate(LocalDate d) { this.endDate = d; }
    public void setTotalKm(int km) { if (km >= 0) this.totalKm = km; }


    public int getDays() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return (int)Math.max(1, days);
    }


    public K2435946_InvoiceResult calculateInvoice() {
        K2435946_InvoiceResult r = new K2435946_InvoiceResult();
        int days = getDays();
        double dailyRate = vehicle.getDailyRate();
        r.basePrice = dailyRate * days;


        int freeKmPerDay = 100;
        double extraKmRate = 50.0;

        int freeAllowance = freeKmPerDay * days;
        int extraKm = Math.max(0, totalKm - freeAllowance);
        r.extraKmCharge = extraKm * extraKmRate;

        // discount
        r.discount = 0;
        if (days >= 7) {
            r.discount = 0.10 * r.basePrice;
        }

       // tax
        double taxRate = 0.12;
        switch (vehicle.getCategory()) {
            case COMPACT_PETROL: taxRate = 0.12; break;
            case HYBRID: taxRate = 0.10; break;
            case ELECTRIC: taxRate = 0.08; break;
            case LUXURY_SUV: taxRate = 0.15; break;
        }

        double taxable = r.basePrice - r.discount + r.extraKmCharge;
        r.tax = taxable * taxRate;
        r.deposit = depositPaid;
        r.finalPayable = taxable + r.tax - r.deposit;


        if (r.finalPayable < 0) r.finalPayable = 0;

        return r;
    }

    @Override
    public String toString() {
        return String.format("Booking %s | Customer: %s | Vehicle: %s | %s -> %s | Days: %d | Deposit: LKR %.2f",
                bookingId, customer.getId(), vehicle.getId(), startDate, endDate, getDays(), depositPaid);
    }
}
