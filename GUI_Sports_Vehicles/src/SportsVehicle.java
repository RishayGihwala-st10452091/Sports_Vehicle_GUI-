
public class SportsVehicle {
    
    private String vehicleName;
    private String vehiclePrice;
    private double speed;
    private String engineSize; 

    public SportsVehicle(String vehicleName, String vehiclePrice, double speed, String engineSize) {
        this.vehicleName = vehicleName;
        this.vehiclePrice = vehiclePrice;
        this.speed = speed;
        this.engineSize = engineSize;
    }    
    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getVehiclePrice() {
        return vehiclePrice;
    }

    public void setVehiclePrice(String vehiclePrice) {
        this.vehiclePrice = vehiclePrice;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public String getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(String engineSize) {
        this.engineSize = engineSize;
    }

}
