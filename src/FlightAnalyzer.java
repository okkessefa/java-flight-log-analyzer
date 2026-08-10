import java.util.ArrayList;

public class FlightAnalyzer {
    private ArrayList<FlightRecord> records;

    private int recordLoadCount;
    private double maximumAltitude;
    private double sumAltitude;
    private double averageAltitude;
    private double maximumSpeed;
    private double sumSpeed;
    private double averageSpeed;
    private int startingBattery;
    private int endingBattery;
    private int consumedBattery;
    
    public FlightAnalyzer(ArrayList<FlightRecord> records){
        this.records = records;
    }
    private void processFlightData() {
        if (records == null || records.isEmpty()) {
            throw new IllegalArgumentException("No flight records to analyze.");
        }

        this.recordLoadCount = 0;
        this.maximumAltitude = -Double.MAX_VALUE;
        this.sumAltitude = 0;
        this.averageAltitude = 0;
        this.maximumSpeed = -Double.MAX_VALUE;
        this.sumSpeed = 0;
        this.averageSpeed = 0;
        this.startingBattery = records.get(0).getBatteryPercentage();
        this.endingBattery = records.get(records.size() - 1).getBatteryPercentage();
        this.consumedBattery = startingBattery - endingBattery;

        for(FlightRecord record : records){
            
            if(record.getAltitude() > maximumAltitude)
                maximumAltitude = record.getAltitude();
            sumAltitude+=record.getAltitude();
            
            if(record.getSpeed() > maximumSpeed)
                maximumSpeed = record.getSpeed();
            sumSpeed+=record.getSpeed();
            
            recordLoadCount++;
        }

        this.averageAltitude = this.sumAltitude / this.recordLoadCount;
        this.averageSpeed = this.sumSpeed / this.recordLoadCount;
    }
    public void displayFlightLogs(){
        this.processFlightData();
        System.out.println("=== Flight Log Analyzer ===");

        System.out.printf("Records loaded: %d%n", this.recordLoadCount);

        System.out.printf("Maximum altitude :  %.2f m%n",this.maximumAltitude);
        System.out.printf("Average altitude :  %.2f m%n",this.averageAltitude);

        System.out.printf("Maximum speed :  %.2f m/s%n",this.maximumSpeed);
        System.out.printf("Average speed :  %.2f m/s%n",this.averageSpeed);

        System.out.printf("Starting battery :  %d%%%n",this.startingBattery);
        System.out.printf("Ending Battery :  %d%%%n",this.endingBattery);
        System.out.printf("Battery Consumed :  %d%%%n",this.consumedBattery);

        System.out.println("===========================");
    }
}