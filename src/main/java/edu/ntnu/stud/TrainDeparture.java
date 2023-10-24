package edu.ntnu.stud;
import java.time.LocalTime;

public class TrainDeparture {
    private final LocalTime departureTime;
    private final String line;
    private final int trainNumber;
    private final String destination;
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

    public void setTrack(int track) {
        this.track = track;
    }

    public void setDelay(int delayHour, int delayMinute) {
        delay = LocalTime.of(delayHour, delayMinute);
    }

    @Override
    public String toString() {
        return "Departure Time: " + departureTime + "\nLine: " + line + "\nTrain Number: " + trainNumber + "\nDestination: " + destination + "\nDelay: " + delay + "\nTrack: " + track + "\n";
    }
}
