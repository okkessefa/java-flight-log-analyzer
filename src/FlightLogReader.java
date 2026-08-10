import java.io.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class FlightLogReader {
    private ArrayList<FlightRecord> flightRecords;
    private String PathName;

    public FlightLogReader(String PathName){
        this.PathName = PathName;
        this.flightRecords = new ArrayList<>();
    }

    //#################################################
    //  METHODS
    //#################################################
    

    public ArrayList<FlightRecord> readRecords() throws IOException {
        File file = new File(this.PathName);

        // Relative paths resolve against the JVM working directory, not this file's
        // location, so report both when the lookup fails.
        if (!file.exists()) {
            throw new FileNotFoundException(
                "Flight log not found: " + file.getAbsolutePath()
                + System.lineSeparator() + "Working directory: " + System.getProperty("user.dir")
                + System.lineSeparator() + "Run from the project root, not from src/.");
        }

        Scanner scan = new Scanner(file);
        if (scan.hasNextLine()) {
            scan.nextLine(); // skip CSV header
        }
        while (scan.hasNextLine()){
            String line = scan.nextLine();
            String[] record = line.split(",");
            
            LocalTime time = LocalTime.parse(record[0]);
            double altitude = Double.parseDouble(record[1]);
            double speed = Double.parseDouble(record[2]);
            int batteryPercentage = Integer.parseInt(record[3]);

            FlightRecord flightRecord = new FlightRecord(
                time,
                altitude,
                speed,
                batteryPercentage
            );
            this.flightRecords.add(flightRecord);
        }
        scan.close();
        return flightRecords;
    } 

    //
}
