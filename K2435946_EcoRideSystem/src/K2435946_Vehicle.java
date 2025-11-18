// K2435946_Vehicle


public class K2435946_Vehicle {
    private String id;
    private String model;
    private VehicleCategory category;
    private double dailyRate;
    private AvailabilityStatus availability;

    public K2435946_Vehicle(String id, String model, VehicleCategory category, double dailyRate, AvailabilityStatus availability) {
        this.id = id;
        this.model = model;
        this.category = category;
        this.dailyRate = dailyRate;
        this.availability = availability;
    }

    public String getId() { return id; }
    public String getModel() { return model; }
    public VehicleCategory getCategory() { return category; }
    public double getDailyRate() { return dailyRate; }
    public AvailabilityStatus getAvailability() { return availability; }

    public void setModel(String model) { this.model = model; }
    public void setCategory(VehicleCategory category) { this.category = category; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }
    public void setAvailability(AvailabilityStatus availability) { this.availability = availability; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) Rate: LKR %.2f Status: %s",
                id, model, category.name(), dailyRate, availability.name());
    }
}
