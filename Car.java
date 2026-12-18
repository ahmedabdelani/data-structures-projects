public class Car {
    private String brand;
    private String model;
    private double price;

    private static int totalCarsProduced = 0;

    public Car() {
        totalCarsProduced++; 
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalCars() {
        return totalCarsProduced;
    }

    // --- 6. دالة العرض (Display) ---
    public void displayCarInfo() {
        System.out.println("    [Car Details]:");
        System.out.println("   - Brand: " + brand);
        System.out.println("   - Model: " + model);
        System.out.println("   - Price: $" + price);
        System.out.println("---------------------------");
    }

    // --- تشغيل البرنامج (Main) ---
    public static void main(String[] args) {
        // إنشاء السيارة الأولى
        Car car1 = new Car();
        car1.setBrand("Tesla");
        car1.setModel("Model S");
        car1.setPrice(80000.0);

        // إنشاء السيارة الثانية
        Car car2 = new Car();
        car2.setBrand("Mercedes");
        car2.setModel("C-Class");
        car2.setPrice(45000.0);

        // إنشاء السيارة الثالثة
        Car car3 = new Car();
        car3.setBrand("BMW");
        car3.setModel("X5");
        car3.setPrice(65000.0);

        // عرض بيانات كل سيارة
        car1.displayCarInfo();
        car2.displayCarInfo();
        car3.displayCarInfo();

        // عرض الإجمالي النهائي من الكلاس نفسه
        System.out.println("🏭 Total Cars in Factory: " + Car.getTotalCars());
    }
}