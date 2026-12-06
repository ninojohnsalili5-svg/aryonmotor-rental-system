public class PowerTool extends Equipment {
    private double serviceFee;

    public PowerTool(String id, String name, double dailyRate, double serviceFee) {
        super(id, name, dailyRate);
        this.serviceFee = serviceFee;
    }

    @Override
    public double calculateFee(int days) {
        return getDailyRate() * days + serviceFee;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Service fee: " + serviceFee);
    }
}