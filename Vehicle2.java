public class Vehicle2 {
    private String brand;
    private int year;

    public Vehicle2() {
        brand = "audi";
        year = 2024;
    }

    public Vehicle2(String b, int y) {
        brand = b;
        year = y;
    }

    public String getMake() {
        return brand;
    }

    public void setMake(String brand) {
        this.brand = brand;
    }

    public int year() {
        return year;
    }

    public void setyear(int year) {
        this.year = year;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}