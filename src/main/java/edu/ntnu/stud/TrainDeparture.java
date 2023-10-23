package edu.ntnu.stud;
import java.time.LocalTime;

public class TrainDeparture {
    private LocalTime departureTime;
    private String line;
    private int trainNumber;
    private String destination;
    private int track;
    private LocalTime delay;

    public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber, String destination, int track, int delayHour, int delayMinute) {
        departureTime = LocalTime.of(departureHour, departureMinute);
        this.line = line;
        this.trainNumber = trainNumber;
        this.destination = destination;
        this.track = track;
        delay = LocalTime.of(delayHour, delayMinute);
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public String getLine() {
        return line;
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public String getDestination() {
        return destination;
    }

    public int getTrack() {
        return track;
    }

    public LocalTime getDelay() {
        return delay;
    }
}
