public class EquipmentData {

    public static Equipment[] loadSampleData() {
        Equipment[] items = new Equipment[6];

        items[0] = new Camera("E01", "Canon DSLR", 500, 1000);
        items[1] = new PowerTool("E02", "Bosch Drill", 250, 100);
        items[2] = new Camera("E03", "GoPro Hero", 300, 800);
        items[3] = new PowerTool("E04", "Circular Saw", 300, 150);
        items[4] = new Camera("E05", "DJI Drone", 800, 2000);
        items[5] = new PowerTool("E06", "Angle Grinder", 200, 100);

        items[1].markRented();
        return items;
    }

    public static void displayAll(Equipment[] items) {
        for (int i = 0; i < items.length; i++) {
            items[i].displayInfo();
        }
    }
}