public class EquipmentData {

    public static Equipment[] loadSampleData() {
        Equipment[] items = new Equipment[6];

        items[0] = new Motorcycle("E01", "Honda Click", 800, 2000);
        items[1] = new PowerTool("E02", "Bosch Drill", 250, 100);
        items[2] = new Motorcycle("E03", "Yamaha Mio", 700, 1500);
        items[3] = new PowerTool("E04", "Circular Saw", 300, 150);
        items[4] = new Motorcycle("E05", "Suzuki Raider", 900, 2500);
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
