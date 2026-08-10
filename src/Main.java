import java.io.IOException;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) throws IOException {
        FlightLogReader logReader = new FlightLogReader("data/flight_log.csv");
        ArrayList<FlightRecord> records = logReader.readRecords();
        FlightAnalyzer analyzer = new FlightAnalyzer(records);
        analyzer.displayFlightLogs();
    }
}
