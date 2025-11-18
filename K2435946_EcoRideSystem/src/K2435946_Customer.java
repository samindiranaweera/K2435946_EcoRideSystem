// K2435946_Customer

public class K2435946_Customer {
    private String id;
    private String nicOrPassport;
    private String name;
    private String contactNumber;
    private String email;

    public K2435946_Customer(String id, String nicOrPassport, String name, String contactNumber, String email) {
        this.id = id;
        this.nicOrPassport = nicOrPassport;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public String getId() { return id; }
    public String getNicOrPassport() { return nicOrPassport; }
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }

    public void setNicOrPassport(String nic) { this.nicOrPassport = nic; }
    public void setName(String name) { this.name = name; }
    public void setContactNumber(String contact) { this.contactNumber = contact; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return String.format("%s - %s (NIC/Passport: %s) Contact: %s Email: %s",
                id, name, nicOrPassport, contactNumber, email);
    }
}
