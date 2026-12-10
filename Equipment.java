public abstract class Equipment implements Rentable {
    private String id;
    private String name;
    private double dailyRate;
    private String status;

    public Equipment(String id, String name, double dailyRate) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getDailyRate() { return dailyRate; }
    public String getStatus() { return status; }

    public void markRented() { status = "Rented"; }
    public void markAvailable() { status = "Available"; }

    @Override
    public void rent(int days) { markRented(); }

    @Override
    public void returnItem() { markAvailable(); }

    public abstract double calculateFee(int days);

    public void displayInfo() {
        System.out.println(id + "  " + name + "  " + dailyRate + "/day  " + status);
    }
}