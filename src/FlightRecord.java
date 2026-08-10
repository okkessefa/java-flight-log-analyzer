import java.time.LocalTime;

public class FlightRecord {
    private LocalTime time;
    private double altitude;
    private double speed;
    private int batteryPercentage;

    public FlightRecord(LocalTime time, double altitude, double speed, int batteryPercentage){
        this.time = time;
        this.altitude = altitude;
        this.speed = speed;
        this.batteryPercentage = batteryPercentage;
    }

    //###################################################
    //  GETTERS
    //###################################################
    public LocalTime getTime(){
        return this.time;
    }
    public double getAltitude(){
        return this.altitude;
    }
    public double getSpeed(){
        return this.speed;
    }
    public int getBatteryPercentage(){
        return this.batteryPercentage;
    }

}
