public class Car1 extends Vehicle2 {
    public String model;
    public String fuelType;

    public Car1(){
        super();
        model = "Cargo";
        fuelType = "Electric";
    }

    public Car1(String b, int y, String m, String ft) {
        super(b, y);
        model  = m;
        fuelType  = ft;
    }

    public String getmodel() {
        return model;
    }

    public void setmodel(String model) {
        this.model = model;
    }
    public String getfuelType() {
        return fuelType;
    }

    public void setyear(String fuelType) {
        this.fuelType = fuelType;
    }

    void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Motorcycle extends Vehicle2{
    int engineCapacity;
    String type;

    public Motorcycle() {
        super();
        engineCapacity = 160;
        type = "Honda";
    }

    public Motorcycle(String t, int ec) {
        super(t, ec);
        engineCapacity = ec;
        type = t;
    }

    public String gettype() {
        return type;
    }

    public void settype(String type) {
        this.type = type;
    }
    public int getengineCapacity() {
        return engineCapacity;
    }

    public void setengineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
        System.out.println("Type: " + type);
    }
}