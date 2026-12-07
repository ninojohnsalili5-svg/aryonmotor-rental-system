public class Motorcycle extends Equipment {
    private double deposit;

    public Motorcycle(String id, String name, double dailyRate, double deposit) {
        super(id, name, dailyRate);
        this.deposit = deposit;
    }

    @Override
    public double calculateFee(int days) {
        return getDailyRate() * days + deposit;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Deposit: " + deposit);
    }
}
