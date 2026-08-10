## Compile and Run

Make sure you are in the project root directory.

### Windows Command Prompt

```bat
javac -d bin src\*.java
java -cp bin Main
```

The project expects the flight log file at:

```text
data/flight_log.csv
```

### Project Structure

```text
java-flight-log-analyzer/
├── bin/
├── data/
│   └── flight_log.csv
├── src/
│   ├── Main.java
│   ├── FlightRecord.java
│   ├── FlightLogReader.java
│   └── FlightAnalyzer.java
├── .gitignore
└── README.md
```

Run the commands from the `java-flight-log-analyzer/` directory, not from `src/`.