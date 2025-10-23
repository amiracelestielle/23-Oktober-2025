public class ElectricCar extends Car1 {
    int batteryCapacity;
    double chargingTime;

    public ElectricCar(String string, int i, String string2, String string3, int j){
        super();
        batteryCapacity = 100;
        chargingTime = 1.5;
    }

    public ElectricCar(String m , String ft , int bc , double ct){
        super();
        batteryCapacity = bc;
        chargingTime = ct;
    }

    public int getbatteryCapacity() {
        return batteryCapacity;
    }

    public void setbatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }
    public double getchargingTime() {
        return chargingTime;
    }

    public void setchargingTime(double chargingTime) {
        this.chargingTime = chargingTime;
    }


    void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hours");
    }
}
class GacolineCar extends Car1 {
    int tankCapacity;
    double fuelEfficiency;

    public GacolineCar(){
        super();
        tankCapacity = 200;
        fuelEfficiency = 1;
    }

    public GacolineCar(int tc , double fe){
        super();
        tankCapacity = tc;
        fuelEfficiency = fe;
    }

    public int gettankCapacity() {
        return tankCapacity;
    }

    public void settankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }
    public double getfuelEfficiency() {
        return fuelEfficiency;
    }

    public void setfuelEfficiency(double fuelEfficiency) {
        this.fuelEfficiency = fuelEfficiency;
    }


    void displayInfo() {
        super.displayInfo();
        System.out.println("Tank Capacity: " + tankCapacity + " L");
        System.out.println("Fuel Efficiency: " + fuelEfficiency + " km/L");
        }
    }


